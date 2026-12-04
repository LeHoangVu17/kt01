package com.example.kt01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay : EditText
    private lateinit var edtTenKhach : EditText
    private lateinit var edtSoLuong : EditText
    private lateinit var btnThem : Button
    private lateinit var txtDangChon : TextView
    private lateinit var rvDon : RecyclerView
    private val items = mutableListOf<DonHang>()

    private val dsDon = mutableListOf<DonHang>()
    private lateinit var adapter : DonHangAdapter
    private var boDemMa = 0
    private var maDangChon : String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.editMaQuay)
        edtTenKhach = findViewById(R.id.editTenKhach)
        edtSoLuong = findViewById(R.id.editSoLuong)
        btnThem = findViewById(R.id.btnThem)
        rvDon = findViewById(R.id.rcvDon)
        txtDangChon = findViewById(R.id.txtDangChon)

        adapter = DonHangAdapter(dsDon) { don ->
            maDangChon = don.maDon_2250
            capNhatDangChon()
            moDialogChiTiet(don.maDon_2250)
    }
        rvDon.layoutManager = LinearLayoutManager(this)
        rvDon.adapter = adapter
        btnThem.setOnClickListener { themDon_2250() }
        }
    fun themDon_2250() {
    val ten = edtTenKhach.text.toString().chuanHoaTen_2250()
    if (ten.length !in 2..40)
    {
        edtTenKhach.error = "Tên 2-40 kí tự"
        return
    }
val sl = edtSoLuong.text.toString().trim().toIntOrNull()
        if (sl == null || sl !in 1..9 || QuyTacDon_2250.phanLoai_2250(sl) == "Không hợp lệ") {
            edtSoLuong.error = "Số ly 1-9"
            return
    }
        boDemMa +=1
        val donMoi = DonHang(
            maDon_2250 = QuyTacDon_2250.taoMaMon_2250(boDemMa),
            tenKhach_2250 = ten,
            soluong_2250 = sl,
            tenVietTat_2250 = ten.vietTatTen_2250(),
            nhomDon_2250 = QuyTacDon_2250.phanLoai_2250(sl)
        )
        dsDon.add(donMoi)
        adapter.notifyItemInserted(dsDon.lastIndex)

        edtTenKhach.text.clear()
        edtTenKhach.error = null
        edtSoLuong.text.clear()
        edtSoLuong.error = null

    }
    private fun capNhatDangChon() {
        val d = dsDon.find { it.maDon_2250 == maDangChon }?: return
        txtDangChon.text = "${d.maDon_2250} - ${d.tenKhach_2250} - ${d.soluong_2250} ly - ${d.formatTien_2250(d.soluong_2250)}"
    }
    private fun moDialogChiTiet(maDon: String) {
        val d = dsDon.find { it.maDon_2250 == maDon } ?: return
        val msg = """
            Mã đơn: ${d.maDon_2250}
            Tên khách: ${d.tenKhach_2250}
            Số lượng ban đầu : ${d.soluong_2250}
            Tên viết tắt: ${d.tenVietTat_2250}
            Nhóm phân loại: ${d.nhomDon_2250}
            Tiền gốc : ${d.formatTien_2250(d.soluong_2250)}""".trimIndent()
        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn hàng")
            .setMessage(msg)
            .setPositiveButton("OK", null)
            .show()


    }
}
