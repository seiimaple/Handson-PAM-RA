import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

// Sebelum dependency ditambahkan, ketiga import di atas error.
// Setelah Gradle sync, error hilang dan file ini bisa dijalankan.

fun main() {
    // Ambil waktu saat ini dari jam sistem
    val now = Clock.System.now()

    // Ubah ke tanggal-waktu lokal sesuai zona waktu komputer, lalu ambil tanggalnya saja
    val today = now.toLocalDateTime(TimeZone.currentSystemDefault()).date

    println("Hari ini: $today")
}