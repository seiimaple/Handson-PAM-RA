import kotlinx.coroutines.*

suspend fun fetchUserProfile(userId: String): String {
    delay(1000) // Simulasi network delay 1 detik
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800) // Simulasi network delay 0.8 detik
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    // Menjalankan kedua fungsi secara paralel menggunakan async
    val profileDeferred = async { fetchUserProfile("123") }
    val postsDeferred = async { fetchUserPosts("123") }

    // Menunggu hasil dari masing-masing coroutine dengan await()
    val profile = profileDeferred.await()
    val posts = postsDeferred.await()

    // Menampilkan hasil gabungan
    println("Profil: $profile")
    println("Posts: $posts")

    val endTime = System.currentTimeMillis()
    // Waktu total akan mendekati 1000ms (durasi task terlama), bukan 1800ms
    println("Waktu: ${endTime - startTime}ms")
}