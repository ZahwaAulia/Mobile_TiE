package com.example.zahwa_3tie.Home.Pertemuan_14

import android.Manifest
import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.zahwa_3tie.databinding.FragmentTabCaptureBinding

class TabCaptureFragment : Fragment() {

    // Kode binding
    private var _binding: FragmentTabCaptureBinding? = null
    private val binding get() = _binding!!

    // Menyimpan alamat foto
    private var currentPhotoUri: Uri? = null

    // Launcher untuk membuka kamera dan menerima hasil foto
    private val cameraLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK) {
                currentPhotoUri?.let { uri ->

                    _binding?.ivCapturedImage?.setImageURI(uri)

                    // Refresh galeri
                    context?.sendBroadcast(
                        Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, uri)
                    )
                }
            }
        }

    // Launcher untuk meminta izin kamera
    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                openCamera()
            } else {
                Toast.makeText(
                    context,
                    "Izin kamera diperlukan",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentTabCaptureBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    // Mengatur tombol Capture Photo
    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCapture.setOnClickListener {

            if (hasCameraPermission()) {
                openCamera()
            } else {
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }

    // Menghapus binding saat view dihancurkan
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Mengecek izin kamera
    private fun hasCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }

    // Membuka kamera
    private fun openCamera() {

        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

        // Membuat lokasi penyimpanan foto
        currentPhotoUri = createGalleryPhotoUri()

        intent.putExtra(
            MediaStore.EXTRA_OUTPUT,
            currentPhotoUri
        )

        cameraLauncher.launch(intent)
    }

    // Membuat lokasi dan nama file foto di galeri
    private fun createGalleryPhotoUri(): Uri {

        val folderName = "TestCaptures"

        val values = ContentValues().apply {

            put(
                MediaStore.Images.Media.DISPLAY_NAME,
                "IMG_${System.currentTimeMillis()}.jpg"
            )

            put(
                MediaStore.Images.Media.MIME_TYPE,
                "image/jpeg"
            )

            put(
                MediaStore.Images.Media.RELATIVE_PATH,
                "Pictures/$folderName"
            )
        }

        return requireContext().contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            values
        ) ?: throw RuntimeException("Gagal membuat URI MediaStore")
    }
}
