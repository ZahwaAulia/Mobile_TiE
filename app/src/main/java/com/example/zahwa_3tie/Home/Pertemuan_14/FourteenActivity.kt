package com.example.zahwa_3tie.Home.Pertemuan_14

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.zahwa_3tie.databinding.ActivityFourteenBinding
import com.google.android.material.tabs.TabLayoutMediator

class FourteenActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFourteenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFourteenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengatur judul Toolbar
        binding.toolbar.title = "Pertemuan 14"
        binding.toolbar.setTitleTextColor(
            android.graphics.Color.WHITE
        )

        // Tombol kembali pada Toolbar
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Membuat adapter untuk ketiga Fragment
        val adapter = FourteenTabsAdapter(this)
        binding.viewPager.adapter = adapter

        // Menghubungkan TabLayout dengan ViewPager2
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Capture"
                1 -> "Scan"
                2 -> "QR Code"
                else -> ""
            }
        }.attach()
    }
}
