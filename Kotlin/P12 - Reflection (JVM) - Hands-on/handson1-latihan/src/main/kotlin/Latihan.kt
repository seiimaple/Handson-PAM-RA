import kotlin.reflect.full.memberProperties

// Hands-on 1: Inspeksi Kelas dengan KClass

data class Product(val nama: String, val harga: Int)

fun main() {
    val product = Product("Kopi Susu", 18000)

    // TODO 1: Ambil KClass dari objek product
    val kClass = product::class

    // TODO 2: Cetak nama kelasnya dengan .simpleName
    println("Kelas: ${kClass.simpleName}")

    // TODO 3: Iterasi memberProperties, cetak .name setiap property
    println("Properties:")
    for (property in kClass.memberProperties) {
        println("- ${property.name}")
    }
}