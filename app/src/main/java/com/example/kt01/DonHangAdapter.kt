package com.example.kt01

import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

    class DonHangAdapter(
    private val items: List<DonHang>,
    private val onClick: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.VH>() {

    class VH(val tv : TextView) : RecyclerView.ViewHolder(tv)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val tv = TextView(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setPadding(24,24,24,24
            )
        }
        return VH(tv)
        }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val d = items[position]
        holder.tv.text = "${d.maDon_2250} - ${d.tenKhachHang_2250} - ${d.soLuong_2250} ly - ${formatTien_2250(d.soLuong_2250)} - ${d.tenVietTat_2250} - ${d.nhomDon_2250}"
    }
        override fun getItemCount(): Int = items.size
    }

