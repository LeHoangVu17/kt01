package com.example.kt01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvDon: RecyclerView

    private val dsDon = mutableListOf<DonHang>()
    private lateinit var adapter: DonHangAdapter
    private var boDemMa = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMaQuay = findViewById(R.id.editMaQuay)
        edtTenKhach = findViewById(R.id.editTenKhach)
        edtSoLuong = findViewById(R.id.editSoLuong)
        btnThem = findViewById(R.id.btnThem)
        rvDon = findViewById(R.id.rvDon)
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
        if (ten.length !in 2..40) {
            edtTenKhach.error = "Tên 2-40 kí tự"
            return
        }
        val sl = edtSoLuong.text.toString().trim().toIntOrNull()
        if (sl == null || sl !in 1..9 || QuyTacDon_2250.phanLoai_2250(sl) == "Không hợp lệ") {
            edtSoLuong.error = "Số ly 1-9"
            return
        }
        boDemMa += 1
        val donMoi = DonHang(
            maDon_2250 = QuyTacDon_2250.taoMaDon_2250(boDemMa),
            tenKhachHang_2250 = ten,
            soLuong_2250 = sl,
            tenVietTat_2250 = ten.vietTatTen_2250(),
            nhomDon_2250 = QuyTacDon_2250.phanLoai_2250(sl)
        )
        dsDon.add(donMoi)
        adapter.notifyItemInserted(dsDon.lastIndex)

        edtMaQuay.text.clear()
        edtTenKhach.error = null
        edtSoLuong.text.clear()
        edtSoLuong.error = null
    }

    private fun capNhatDangChon() {
        val don = dsDon.find { it.maDon_2250 == maDangChon } ?: return
        txtDangChon.text =
            "${don.maDon_2250} - ${don.tenKhachHang_2250} - ${don.soLuong_2250} ly - ${
                formatTien_2250(don.soLuong_2250)
            } "
    }

    private fun moDialogChiTiet(maDon: String) {
        val don = dsDon.find { it.maDon_2250 == maDon } ?: return
        val msg = """
            Mã đơn: ${don.maDon_2250}
            Tên khách: ${don.tenKhachHang_2250}
            Số lượng: ${don.soLuong_2250} ly
            Tên viết tắt: ${don.tenVietTat_2250}
            Nhóm phân loại : ${don.nhomDon_2250}
            Tiền gốc : ${formatTien_2250(don.soLuong_2250)}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn hàng")
            .setMessage(msg)
            .setPositiveButton("Đóng", null)
            .show()
    }
}
