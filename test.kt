import kotlin.math.abs

class PhanSo(private var tuSo: Int = 0, private var mauSo: Int = 1) {
    
    fun nhapPhanSo() {
        print("Nhap tu so: ")
        tuSo = readln().toInt()
        do {
            print("Nhap mau so: ")
            mauSo = readln().toInt()
            if (mauSo == 0) println("Mau so khong duoc bang 0!")
        } while (mauSo == 0)
    }
    
    // print phan so
    fun inPhanSo() {
        when {
            mauSo == 1 -> print("$tuSo")
            mauSo < 0 -> print("${-tuSo}/${-mauSo}")
            else -> print("$tuSo/$mauSo")
        }
    }
    
    // ucln
    private fun ucln(a: Int, b: Int): Int {
        var x = abs(a)
        var y = abs(b)
        while (y != 0) {
            val temp = y
            y = x % y
            x = temp
        }
        return x
    }
    
    // toi gian
    fun toiGian() {
        val uc = ucln(tuSo, mauSo)
        tuSo /= uc
        mauSo /= uc
        
        // always >1
        if (mauSo < 0) {
            tuSo = -tuSo
            mauSo = -mauSo
        }
    }
    
    // so sanh
    fun soSanh(other: PhanSo): Int {
        val giaTriThis = tuSo.toDouble() / mauSo
        val giaTriOther = other.tuSo.toDouble() / other.mauSo
        return when {
            giaTriThis < giaTriOther -> -1
            giaTriThis > giaTriOther -> 1
            else -> 0
        }
    }
    
    // sum
    fun cong(other: PhanSo): PhanSo {
        val tuSoMoi = this.tuSo * other.mauSo + other.tuSo * this.mauSo
        val mauSoMoi = this.mauSo * other.mauSo
        val ketQua = PhanSo(tuSoMoi, mauSoMoi)
        ketQua.toiGian()
        return ketQua
    }
    
    //getter + copy
    fun getTuSo() = tuSo
    fun getMauSo() = mauSo
    fun copy(): PhanSo = PhanSo(tuSo, mauSo)
}

fun main() {
    print("Nhap so luong phan so: ")
    val n = readln().toInt()
    val mangPhanSo = Array(n) { PhanSo() }
    
    // Nhap mang
    println("\nNHAP MANG PHAN SO")
    for (i in 0 until n) {
        println("Nhap phan so thu ${i + 1}:")
        mangPhanSo[i].nhapPhanSo()
    }
    
    // In mang vua nhap
    println("\nMANG PHAN SO VUA NHAP")
    for (i in 0 until n) {
        print("Phan so ${i + 1}: ")
        mangPhanSo[i].inPhanSo()
        println()
    }
    
    // Toi gian va in
    println("\nMANG PHAN SO SAU KHI TOI GIAN")
    for (i in 0 until n) {
        mangPhanSo[i].toiGian()
        print("Phan so ${i + 1}: ")
        mangPhanSo[i].inPhanSo()
        println()
    }
    
    // Tinh tong
    var tong = PhanSo(0, 1)
    for (phanSo in mangPhanSo) tong = tong.cong(phanSo)
    println("\nTONG CAC PHAN SO")
    print("Tong = ")
    tong.inPhanSo()
    println()
    
    // Tim max
    var phanSoMax = mangPhanSo[0].copy()
    for (i in 1 until n) {
        if (mangPhanSo[i].soSanh(phanSoMax) > 0) phanSoMax = mangPhanSo[i].copy()
    }
    print("Phan so lon nhat: ")
    phanSoMax.inPhanSo()
    println()
    
    // Sap xep giam dan
    for (i in 0 until n - 1) {
        for (j in i + 1 until n) {
            if (mangPhanSo[i].soSanh(mangPhanSo[j]) < 0) {
                val temp = mangPhanSo[i]
                mangPhanSo[i] = mangPhanSo[j]
                mangPhanSo[j] = temp
            }
        }
    }
    
    println("\nMANG PHAN SO SAU KHI SAP XEP GIAM DAN")
    for (i in 0 until n) {
        print("Phan so ${i + 1}: ")
        mangPhanSo[i].inPhanSo()
        println()
    }
}