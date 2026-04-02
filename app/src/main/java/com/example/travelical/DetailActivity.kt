package com.example.travelical

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.menu.MenuAdapter
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.travelical.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var rvMaskapai: RecyclerView
    private lateinit var maskapaiAdapter: MaskapaiAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        rvMaskapai = binding.rvMaskapai

        val nama = intent.getStringExtra("NAMA")
        val tahun = intent.getStringExtra("TAHUN")
        val deskripsi = intent.getStringExtra("DESKRIPSI")
        val gambar = intent.getStringExtra("GAMBAR")

        binding.tvNama.text = nama
        binding.tvTahun.text = tahun
        binding.tvDeskripsi.text = deskripsi
        Glide.with(this).load(gambar).into(binding.ivGambar)

        binding.btnBack.setOnClickListener {
            finish()
        }
        binding. btnShare.setOnClickListener {
            val intentBagikan = Intent().apply { //membuat inten baru
                //menentukan aksi yg mau dilakukan. ACTION_SEND artinya: "saya mau ngirim share sesuatu ke aplikasi lain"
                //Android bakal nyari aplikasi mana aja yg bisa nerima aksi ini misal (WA dll).
                action = Intent.ACTION_SEND
                type = "text/plain"//menentukan jenis data yg dikirim.karena yg dikirim adalah teks biasa.makatipenya teks atau type
            }
            //menentukan data (teks) yg mau dikirim
            intentBagikan.putExtra(Intent.EXTRA_TEXT, "Di aplikasi ini nih kita bisa travel dengan murah dan lengkap")
//            startActivity(intentBagikan)
            //bisa juga dengan ini
            startActivity(Intent.createChooser(intentBagikan, "Bagikan melalui"))

        }

        val dataMaskapai =listOf(
            Maskapai("Garuda Indonesia",
                "1949",
                "Because You Matter.",
                "Dikenal karena keramahan Indonesia dan kualitas layanannya yang luar biasa, dengan fasilitas kabin yang bersih dan nyaman, makanan berkualitas, serta sistem hiburan dalam pesawat yang lengkap, yang secara konsisten meningkatkan kepuasan pelanggan",
                "data:image/png;base64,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"),
            Maskapai("Singapore Airlines",
                "1947",
                "Cara Terbang yang Hebat (A Great Way to Fly).",
                "Diakui secara global atas layanan, inovasi, dan kualitasnya yang luar biasa, menetapkan standar untuk perjalanan udara kelas dunia. Maskapai ini fokus pada produk premium dan layanan pelanggan berkualitas tertinggi.",
                "https://bit.ly/48kqLay"),
            Maskapai("Lion Air",
                "1999",
                "We Make People Fly",
                " Sebagai maskapai penerbangan berbiaya rendah (Low Cost Carrier), kelebihannya terletak pada penawaran tiket dengan harga yang kompetitif, didukung oleh armada pesawat yang relatif muda dan efisien bahan bakar, serta frekuensi penerbangan yang padat, terutama di rute domestik dan regional.",
                "https://i.pinimg.com/736x/13/ea/2c/13ea2c922662844a648cfb4adc650fe1.jpg"),
            Maskapai("British Airways",
                "1974",
                "The World's Favourite Airline.",
                "Maskapai penerbangan bendera Inggris Raya ini dikenal sebagai salah satu yang terbesar di dunia berdasarkan ukuran armada di negaranya dan menawarkan jaringan rute global yang luas.",
                "https://p7.hiclipart.com/preview/535/424/1002/british-airways-boeing-747-travel-united-kingdom-logo-united-airlines-logo.jpg"),
            Maskapai("IndiGo",
                "1998",
                "On time. Every Time",
                " Fokus utama maskapai ini adalah ketepatan waktu, yang menjadi keunggulan kompetitif utamanya.",
                "https://pnghdpro.com/wp-content/themes/pnghdpro/download/social-media-and-brands/indigo-logo-hd.png"),
            Maskapai("Emirates",
                "1985",
                "Fly Emirates. Keep Discovering.",
                " Maskapai yang berbasis di Dubai ini terkenal dengan armada pesawat berbadan lebar yang modern, terutama Airbus A380 dan Boeing 777, yang menawarkan fasilitas mewah, layanan premium, dan sistem hiburan dalam pesawat yang memenangkan penghargaan.",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSZUvspGQ0_75sQCQtQnnZCkya-aiuwT_tIUQ&s"),
            Maskapai("Qatar Airways",
                "1993",
                "Going Places Together.",
                "Diakui secara konsisten sebagai salah satu maskapai terbaik di dunia, Qatar Airways menawarkan layanan pelanggan berkualitas tinggi, fasilitas kelas satu yang mewah, dan jaringan global yang luas melalui hubnya di Doha. Maskapai ini adalah anggota aliansi Oneworld.",
                "https://i.pinimg.com/474x/11/e8/34/11e8342987cc35d701f23419636b5888.jpg"),
            Maskapai("American Airlines",
                "1926",
                "Let Good Take Flight.",
                "American Airlines adalah salah satu maskapai penerbangan terbesar di dunia dengan jaringan domestik dan internasional yang luas. Maskapai ini merupakan anggota pendiri aliansi Oneworld, yang menghubungkan penumpangnya ke lebih dari 350 tujuan secara global.",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQwE4hBaq4f_wg6Pu29rSAQ666Ss-T_O-QLkA&s"),
            Maskapai("Delta Air Lines",
                "1924 ",
                "No One Better Connects the World.",
                " Delta dikenal karena jaringan domestik dan internasionalnya yang luas, serta perannya sebagai anggota pendiri aliansi global SkyTeam. Maskapai ini fokus pada efisiensi operasional dan kepuasan pelanggan.",
                "https://toppng.com/uploads/preview/delta-air-lines-vector-logo-11573922114isdww4ltim.png"),
            Maskapai("Malaysia Airlines",
                "1998",
                "On time. Every Time",
                " Fokus utama maskapai ini adalah ketepatan waktu, yang menjadi keunggulan kompetitif utamanya.",
                "https://toppng.com/uploads/preview/malaysia-airlines-logo-vector-download-11574248223xbaropwftg.png")
            )
        rvMaskapai = MaskapaiAdapter(dataMaskapai)
        binding
    }
}