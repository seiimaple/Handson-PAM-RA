import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.findAnnotation

// Hands-on 3: Custom Annotation + Reflection Validator

// TODO 1: Buat annotation class Required
@Target(AnnotationTarget.PROPERTY)
@Retention(AnnotationRetention.RUNTIME)
annotation class Required

data class RegistrasiForm(
    @Required val nama: String,
    @Required val email: String,
    val alamat: String? // opsional, tidak wajib diisi
)

fun validate(obj: Any): List<String> {
    val gagal = mutableListOf<String>()

    // TODO 2: Iterasi memberProperties dari obj::class
    for (property in obj::class.memberProperties) {

        // TODO 3: Cek apakah property punya annotation @Required
        val wajib = property.findAnnotation<Required>() != null
        if (!wajib) continue

        // TODO 4: Ambil nilai property
        val value = property.getter.call(obj)

        // TODO 5: Jika null ATAU String blank, catat nama property
        if (value == null || (value is String && value.isBlank())) {
            gagal.add(property.name)
        }
    }

    return gagal
}

fun main() {
    val formValid = RegistrasiForm("Siti", "siti@mail.com", null)
    println("Form valid -> gagal: ${validate(formValid)}") // gagal: []

    val formInvalid = RegistrasiForm("", "budi@mail.com", "Jl. Merdeka")
    println("Form invalid -> gagal: ${validate(formInvalid)}") // gagal: [nama]
}