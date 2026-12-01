// Hands-on 2: Custom Exception & Exception Hierarchy
// Tugas: Buat exception kustom untuk kasus saldo tidak cukup pada rekening
// bank sederhana, lalu tangani exception tersebut secara spesifik.

// TODO 1: Buat class InsufficientBalanceException yang meng-extend Exception
//         dan menerima parameter message: String
// class InsufficientBalanceException(...) : ...

// TODO 1: Buat class InsufficientBalanceException yang meng-extend Exception
class InsufficientBalanceException(message: String) : Exception(message)

class BankAccount(private val owner: String, startBalance: Double) {
    var balance: Double = startBalance
        private set

    fun deposit(amount: Double) {
        require(amount > 0) { "Jumlah deposit harus lebih besar dari 0" }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) { "Jumlah penarikan harus lebih besar dari 0" }

        // TODO 2: Jika amount > balance, lempar InsufficientBalanceException
        if (amount > balance) {
            throw InsufficientBalanceException("Transaksi ditolak untuk akun $owner. Saldo saat ini: $balance, Jumlah penarikan: $amount")
        }

        // TODO 3: Jika cukup, kurangi balance dengan amount.
        balance -= amount
    }
}

fun main() {
    val account = BankAccount("Andi", 100_000.0)

    account.deposit(50_000.0)
    println("Saldo setelah deposit: ${account.balance}") // 150000.0

    // TODO 4: Tangkap InsufficientBalanceException secara spesifik
    try {
        account.withdraw(500_000.0)
    } catch (e: InsufficientBalanceException) {
        println("Terjadi Kesalahan: ${e.message}")
    }

    account.withdraw(30_000.0)
    println("Saldo akhir: ${account.balance}") // 120000.0
}
