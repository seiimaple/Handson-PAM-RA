// Hands-on 1: Try-Catch-Finally Dasar
// Tugas: Lengkapi fungsi safeDivide agar menangani pembagian dengan nol
// menggunakan try-catch-finally, tanpa membuat program crash.

fun safeDivide(a: Int, b: Int): Int {
    // Di Kotlin, try-catch dapat digunakan sebagai "expression"
    // yang langsung mengembalikan nilai (return)
    return try {
        // TODO 1: Bungkus pembagian a / b di dalam blok try
        a / b
    } catch (e: ArithmeticException) {
        // TODO 2: Tangkap ArithmeticException, cetak pesan error, lalu kembalikan 0
        println("Error: Tidak bisa membagi $a dengan $b (pembagian dengan nol)!")
        0
    } finally {
        // TODO 3: Blok finally selalu dieksekusi, baik berhasil maupun error
        println("safeDivide($a, $b) selesai diproses")
    }
}

fun main() {
    println("Hasil 1: ${safeDivide(10, 2)}")  // sukses -> 5
    println("---")
    println("Hasil 2: ${safeDivide(10, 0)}")  // b == 0 -> harus ditangani, hasil 0
    println("---")
    println("Hasil 3: ${safeDivide(9, 3)}")   // sukses -> 3
}
