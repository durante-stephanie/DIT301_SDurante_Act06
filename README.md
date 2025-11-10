
> **Which API did you choose and why?**

I chose the Saurav.tech News API for this project. [cite_start]It is a free and public API that does not require an API key, which allowed me to focus on the core requirements of the assignment—like using Retrofit and parsing JSON—without the extra step of managing secret keys. [cite: 368]

> **How did you implement data fetching and JSON parsing?**

I implemented data fetching using the Retrofit library to create an `ApiService` interface with a `@GET` annotation for the API endpoint, and I built a `RetrofitClient` singleton to configure the base URL. [cite: 351-352, 369] [cite_start]For JSON parsing, I added the Gson converter to my Retrofit instance, which automatically converted the JSON response into my `NewsResponse` and `Article` Kotlin data classes when the network call was successful.

> **What challenges did you face when handling errors or slow connections?**

I handled challenges like slow connections by showing a `ProgressBar` while the app was fetching data and hiding it in the `onResponse` and `onFailure` callbacks. [cite: 349, 370] [cite_start]For no internet, I created an `isNetworkAvailable()` function to check connectivity first and show a `Toast` if the device was offline. [cite: 357, 370] [cite_start]I handled server errors by checking if the `response.isSuccessful` and showing a `Toast` with the error code, like the 404 error I initially encountered when my API endpoint was incorrect.

> **How would you improve your app's UI or performance in future versions?**

In future versions, I would improve the app's UI by making the list items clickable to open the article URL in a WebView and by adding an `ImageView` to load article images. [cite_start]For performance, I would implement a Room database to cache data for offline use, move the networking logic into a ViewModel to survive screen rotations, and refactor the code to use Kotlin Coroutines for cleaner asynchronous calls.

