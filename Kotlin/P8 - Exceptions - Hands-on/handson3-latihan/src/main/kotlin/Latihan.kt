// Hands-on 3: Kotlin Sugar - try sebagai expression, require(), error(), multi-catch
// Tugas: Buat parser tiket sederhana dari format teks "nama/umur",
// misalnya "Budi/25", menggunakan gaya penanganan error khas Kotlin.
//
// CATATAN: file ini SENGAJA belum bisa di-compile sebelum semua TODO
// dilengkapi - itu bagian dari latihan ini.

data class Tiket(val nama: String, val umur: Int)

fun parseTiket(input: String): Tiket {
    val bagian = input.split("/")

    // TODO 1: Menggunakan require() untuk validasi argumen input
    require(bagian.size == 2) { "Format harus 'nama/umur', diterima: $input" }

    val nama = bagian[0]

    // TODO 2: try-catch SEBAGAI EXPRESSION
    val umur: Int = try {
        bagian[1].toInt()
    } catch (e: NumberFormatException) {
        // error() adalah fungsi bawaan Kotlin untuk melempar IllegalStateException
        error("Umur tidak valid: ${bagian[1]}")
    }

    // TODO 3: Validasi lanjutan dengan require()
    require(nama.isNotBlank()) { "Nama tidak boleh kosong" }
    require(umur >= 0) { "Umur tidak boleh kurang dari 0" }

    return Tiket(nama, umur)
}

fun main() {
    val inputs = listOf("Budi/25", "Siti/17", "format-salah", "Andi/bukan-angka", "/30")

    for (input in inputs) {
        // TODO 4: Multi-catch untuk menangani berbagai jenis exception secara terpisah
        try {
            val tiket = parseTiket(input)
            println("Berhasil: $tiket")
        } catch (e: IllegalArgumentException) {
            println("Error Argumen ($input): ${e.message}")
        } catch (e: IllegalStateException) {
            println("Error State ($input): ${e.message}")
        }
    }
}
