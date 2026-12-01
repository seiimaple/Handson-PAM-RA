import java.util.Properties

// Hands-on 1: Resource & Packaging
// Membaca file app.properties dari classpath (bukan lewat File API biasa).
// File ini ada di src/main/resources dan ikut dikemas build system
// bersama hasil kompilasi .class.

fun main() {
    // TODO 1: Minta "sopir truk" (classloader) mengambilkan app.properties.
    // - object {}.javaClass.classLoader : trik mendapat classloader di fungsi top-level
    //   (tidak ada `this` di sini).
    // - getResourceAsStream(...) mengembalikan InputStream? (null jika file tidak ada).
    // - "?: error(...)" (Elvis operator): jika null, hentikan program dengan pesan jelas.
    //   Setelah baris ini, inputStream bertipe non-null.
    val inputStream = object {}.javaClass.classLoader.getResourceAsStream("app.properties")
        ?: error("File app.properties tidak ditemukan di classpath")

    // TODO 2: Siapkan wadah Properties, lalu isi dengan data dari stream.
    // - inputStream.use { ... } menutup stream otomatis setelah selesai
    //   (seperti menutup keran setelah dipakai), bahkan jika terjadi error.
    // - properties.load(it) membaca pasangan key=value dari file.
    //   `it` adalah nama otomatis parameter lambda, yaitu inputStream itu sendiri.
    val properties = Properties()
    inputStream.use { properties.load(it) }

    // TODO 3: Ambil nilai berdasarkan key-nya, lalu tampilkan.
    // - getProperty("app.name") mengembalikan String? (null jika key tidak ada).
    // - ${...} adalah string template untuk menyisipkan nilai ke dalam teks.
    println("Nama aplikasi: ${properties.getProperty("app.name")}")
    println("Versi: ${properties.getProperty("app.version")}")
}