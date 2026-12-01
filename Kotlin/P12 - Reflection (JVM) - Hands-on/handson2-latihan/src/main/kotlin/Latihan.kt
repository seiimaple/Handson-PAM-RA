import kotlin.reflect.full.memberProperties

// Hands-on 2: Baca Nilai Property Dinamis

data class Mahasiswa(val nim: String, val nama: String, val ipk: Double)

fun printFields(obj: Any) {
    // TODO 1: Ambil KClass dari obj
    val kClass = obj::class

    // TODO 2: Iterasi memberProperties dari KClass tersebut
    for (property in kClass.memberProperties) {
        // TODO 3: Panggil getter.call(obj) untuk mendapatkan nilai, lalu cetak
        val value = property.getter.call(obj)
        println("${property.name} = $value")
    }
}

fun main() {
    val mhs = Mahasiswa("122140000", "Budi Santoso", 3.75)
    printFields(mhs)
}