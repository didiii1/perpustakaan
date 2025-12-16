// Kelas induk
open class Buku(
    val judul: String,
    val penulis: String
) {
    open fun info() {
        println("Judul: $judul, Penulis: $penulis")
    }
}

// Kelas turunan
class BukuDigital(
    judul: String,
    penulis: String,
    val ukuranFile: Double
) : Buku(judul, penulis) {

    override fun info() {
        println("E-Book: $judul (${ukuranFile} MB) oleh $penulis")
    }
}

// Kelas Pustakawan
class Pustakawan(
    private val nama: String
) {
    fun tambahBuku(buku: Buku) {
        println("$nama menambahkan buku '${buku.judul}'")
    }
}

// Fungsi utama
fun main() {
    val buku1 = Buku("Laskar Pelangi", "Andrea Hirata")
    val buku2 = BukuDigital("Belajar Kotlin", "Harry Saputra", 2.5)
    val admin = Pustakawan("Rani")

    buku1.info()
    buku2.info()
    admin.tambahBuku(buku2)
}
