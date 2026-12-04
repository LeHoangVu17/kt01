package com.example.kt01

data class DonHang(
    val maDon_2250 : String,
    val tenKhachHang_2250 : String,
    val soLuong_2250 : Int,
    val tenVietTat_2250 : String,
    val nhomDon_2250 : String
)
fun String.chuanHoaTen_2250(): String =trim()

fun String.vietTatTen_2250(): String {
    val t = trim()
    if (t.isEmpty()) return ""
    return t.split(Regex("\\s+")).joinToString(" ") { it.first().uppercase() }
}
 object QuyTacDon_2250 {
     fun taoMaDon_2250(soThuTu: Int) : String ="D$soThuTu"

     fun phanLoai_2250(soLuong: Int ) : String = when (soLuong) {
         in 1..3 -> "Đơn nhỏ"
         in 4..6 -> "Đơn vừa"
         in 7..9 -> "Đơn lớn"
         else -> "Không hợp lệ"
     }
 }
fun formatTien_2250(soLuong: Int) : String {
    val tien = soLuong *10000L
    val s = tien.toString().reversed().chunked(3).joinToString(".").reversed()
    return "${s}đ"
}


