// Hands-on 1: Inline Function & Reified Generics

// TODO 1: Tambahkan modifier `inline` pada fungsi ini
//         -> kata `inline` di depan `fun`.
// TODO 2: Ubah <T> menjadi <reified T> agar T bisa dipakai di `is` check
//         -> `<T>` menjadi `<reified T>`.
inline fun <reified T> isType(value: Any): Boolean {
    // TODO 3: Ganti baris TODO(...) dengan: return value is T
    //         -> baris `TODO("Lengkapi implementasi isType()")` diganti ini.
    return value is T
}

fun main() {
    println(isType<String>("Hello"))   // harus mencetak: true
    println(isType<Int>("Hello"))      // harus mencetak: false
    println(isType<String>(123))       // harus mencetak: false

    // Pertanyaan diskusi (jawab di komentar):
    // Kenapa `fun <T> isType(value: Any): Boolean = value is T` TIDAK BISA
    // dikompilasi tanpa `inline` + `reified`?
    //
    // JAWABAN:
    // JVM menerapkan type erasure: saat menjadi bytecode .class, parameter tipe T
    // dihapus dan hanya tersisa Object. Pada runtime, JVM tidak tahu T itu String,
    // Int, atau lainnya, sehingga instruksi `instanceof` (dasar dari `is`) tidak
    // punya tipe target yang bisa dicek. Kompiler menolak dengan error
    // "Cannot check for instance of erased type: T".
    //
    // Dengan `inline`, badan fungsi disalin ke tempat pemanggilan sebelum menjadi
    // bytecode. Dengan `reified`, T diganti tipe konkret di setiap salinan, misalnya
    // isType<String>("Hello") menjadi "Hello" is String. Tipenya sudah tertulis
    // jelas di bytecode, jadi tidak ada informasi yang hilang akibat type erasure.
}