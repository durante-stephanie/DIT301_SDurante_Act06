package com.example.apiconnectapp

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var fetchButton: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var newsRecyclerView: RecyclerView
    private lateinit var newsAdapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components
        fetchButton = findViewById(R.id.fetchButton)
        progressBar = findViewById(R.id.progressBar)
        newsRecyclerView = findViewById(R.id.newsRecyclerView)

        // Set up the RecyclerView
        setupRecyclerView()

        // Set click listener for the button
        fetchButton.setOnClickListener {
            fetchNewsData()
        }
    }

    private fun setupRecyclerView() {
        newsAdapter = NewsAdapter(emptyList()) // Start with an empty list
        newsRecyclerView.layoutManager = LinearLayoutManager(this)
        newsRecyclerView.adapter = newsAdapter
    }

    private fun fetchNewsData() {
        // First, check for internet connection
        if (!isNetworkAvailable()) {
            Toast.makeText(this, "No internet connection", Toast.LENGTH_SHORT).show()
            return
        }

        // Show loading indicator
        progressBar.visibility = View.VISIBLE
        newsRecyclerView.visibility = View.GONE

        // Get the API service and make the call
        RetrofitClient.instance.getTopHeadlines().enqueue(object : Callback<NewsResponse> {

            override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                // Hide loading indicator
                progressBar.visibility = View.GONE

                if (response.isSuccessful) {
                    val newsResponse = response.body()
                    val articles = newsResponse?.articles

                    if (articles != null && articles.isNotEmpty()) {
                        // Update the adapter with the new list of articles
                        newsAdapter = NewsAdapter(articles)
                        newsRecyclerView.adapter = newsAdapter
                        newsRecyclerView.visibility = View.VISIBLE
                    } else {
                        // Handle empty or null response gracefully
                        Toast.makeText(this@MainActivity, "No articles found", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    // Handle server errors
                    Toast.makeText(this@MainActivity, "Server error: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                // Hide loading indicator
                progressBar.visibility = View.GONE

                // Handle connection failure
                Toast.makeText(this@MainActivity, "Connection failed: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    // Helper function to check for internet connectivity
    private fun isNetworkAvailable(): Boolean {
        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        // Get the active network
        val network = connectivityManager.activeNetwork ?: return false

        // Get the capabilities of that network
        val activeNetwork =
            connectivityManager.getNetworkCapabilities(network) ?: return false

        // Check if it has a valid transport (WiFi, Cellular, etc.)
        return when {
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
            else -> false
        }
    }
}