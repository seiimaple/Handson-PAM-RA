// Hands-on 1: Higher-Order Function
// Tugas: Lengkapi fungsi `calculate` yang menerima dua angka dan sebuah
// fungsi `operation` (Int, Int) -> Int, lalu jalankan `operation` terhadap
// kedua angka tersebut. Panggil `calculate` dengan beberapa lambda berbeda
// (tambah, kurang, kali) tanpa mengubah signature-nya.

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    // TODO 1: Panggil `operation` dengan a dan b, lalu kembalikan hasilnya
    return operation(a, b)
}

fun main() {
    // TODO 2: Panggil calculate dengan lambda penjumlahan
    val tambah = calculate(10, 4) { x, y -> x + y }
    println("Tambah: \$tambah") // Output: 14

    // TODO 3: Panggil calculate dengan lambda pengurangan
    val kurang = calculate(10, 4) { x, y -> x - y }
    println("Kurang: \$kurang") // Output: 6

    // TODO 4: Panggil calculate dengan lambda perkalian
    val kali = calculate(10, 4) { x, y -> x * y }
    println("Kali: \$kali") // Output: 40
}