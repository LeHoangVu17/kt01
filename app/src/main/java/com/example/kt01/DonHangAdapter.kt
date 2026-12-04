package com.example.kt01

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.recyclerview.widget.RecyclerView
class DonHangAdapter (
    private val items :List<DonHang>,
    private val onClick: (DonHang) -> Unit)  : RecyclerView.Adapter<DonHangAdapter.ViewHolder>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tv : TextView =v.findViewById(R.id.txtDong)()
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_don, parent, false)
        return VH(v)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val d = items[position]
        holder.tv.text = "${d.maDon_2250} - ${d.tenKhach_2250} - ${d.soluong_2250} - ${d.formatTien_2250(d.soluong_2250)} - ${d.tenVietTat_2250} - ${d.nhomDon_2250}"
    }
    override fun getItemCount(): Int = items.size
    }



