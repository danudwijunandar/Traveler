package com.example.travelical

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import kotlin.jvm.java

class MaskapaiAdapter (private val listMenu : List<Maskapai>) :
    RecyclerView.Adapter<MaskapaiAdapter.MaskapaiViewHolder>() {
    class MaskapaiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val tvTitle =itemView.findViewById<TextView>(R.id.tv_title)
        val tvTahun =itemView.findViewById<TextView>(R.id.tv_tahun)
        val tvSlogan =itemView.findViewById<TextView>(R.id.tv_slogan)
        val ivGambar =itemView.findViewById<ImageView>(R.id.iv_gambar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaskapaiViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu,parent,false)
        return MaskapaiViewHolder(view)
    }

    override fun onBindViewHolder(holder: MaskapaiViewHolder, position: Int) {
        val data = listMenu[position]
        holder.tvTitle.text = data.nama
        holder.tvTahun.text = data.tahun
        holder.tvSlogan.text = data.slogan

        //Implementasi Glide utk gambar dari URL/ internet kedalam ImageView
        Glide.with(holder.itemView.context)//menghubungkan glide dengan RecyclerView
            .load(data.gambar)//memuat gamabr dari URL/internet
            .into(holder.ivGambar)//menamoilkan hasil gambarnya ke ImageView

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("NAMA",data.nama)
            intent.putExtra("TAHUN",data.tahun)
            intent.putExtra("GAMBAR",data.gambar)
            intent.putExtra("DESKRIPSI",data.deskripsi)

            holder.itemView.context.startActivity(intent)

        }
    }
    override fun getItemCount(): Int = listMenu.size
    }