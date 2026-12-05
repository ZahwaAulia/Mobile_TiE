package com.example.zahwa_3tie.Home

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import com.example.zahwa_3tie.AuthActivity
import com.example.zahwa_3tie.Home.Pertemuan_11.EleventhActivity
import com.example.zahwa_3tie.Home.Pertemuan_14.FourteenActivity
import com.example.zahwa_3tie.Home.Pertemuan_4.FourthActivity
import com.example.zahwa_3tie.Home.Pertemuan_5.fifthActivity
import com.example.zahwa_3tie.Home.Pertemuan_7.SevenActivity
import com.example.zahwa_3tie.Home.Pertemuan_9.ninthActivity
import com.example.zahwa_3tie.R
import com.example.zahwa_3tie.databinding.FragmentHomeBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlin.jvm.java


class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Home"
        }

        val sharedPref = requireContext().getSharedPreferences("user_pref", MODE_PRIVATE)
        binding.btnToFourth.setOnClickListener {
            val intent = Intent(requireContext(), FourthActivity::class.java)

            /*tambahkan bagian berikut*/
            intent.putExtra("name", "Politeknik Caltex Riau")
            intent.putExtra("from", "Rumbai")
            intent.putExtra("age", 25)

            startActivity(intent)
        }
        binding.btntofifth.setOnClickListener {
            val intent = Intent(requireContext(), fifthActivity::class.java)
            startActivity(intent)

        }
        binding.btnToSeventh.setOnClickListener {
            val intent = Intent(requireContext(), SevenActivity::class.java)
            startActivity(intent)
        }
        binding.btnToninth.setOnClickListener {
            val intent = Intent(requireContext(), ninthActivity::class.java)
            startActivity(intent)
        }
        binding.btneleventh.setOnClickListener {
            val intent = Intent(requireContext(), EleventhActivity::class.java)
            startActivity(intent)
        }
        binding.btnTofourteen.setOnClickListener {
            val intent = Intent(requireContext(), FourteenActivity::class.java)
            startActivity(intent)
        }
        binding.btnLogout.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Konfirmasi")
                .setMessage("Apakah Anda yakin ingin logout?")
                .setPositiveButton("Ya") { dialog, _ ->
                    //clear sp
                    val editor = sharedPref.edit()
                    editor.clear()
                    editor.apply()

                    dialog.dismiss()
                    val intent = Intent(requireContext(),AuthActivity::class.java)
                    startActivity(intent)
                    requireActivity().finish()
                }
                .setNegativeButton("Batal") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }
}
