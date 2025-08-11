package com.geniusapphub.genius.independencedayphotoeditor

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresExtension
import androidx.recyclerview.widget.GridLayoutManager
import com.geniusapphub.genius.independencedayphotoeditor.databinding.FragmentHomeBinding
import com.geniusapphub.genius.independencedayphotoeditor.photoediting.PhotoEditorActivity


class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val imageList = mutableListOf<Int>()
    lateinit var adapter: ImageAdapter
    private lateinit var galleryPhotoLauncher: ActivityResultLauncher<Intent>

    @RequiresExtension(extension = Build.VERSION_CODES.R, version = 2)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(layoutInflater)

        galleryPhotoLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                handleGalleryPhotoCapture(result.resultCode, result.data)
            }

        listData()
        adapter = ImageAdapter(requireContext().applicationContext, imageList)
        binding.recyclerViewID.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerViewID.adapter = adapter
        binding.recyclerViewID.setHasFixedSize(true)

        binding.buttonHome.setOnClickListener {
            val intent = Intent()
            intent.type = "image/*"
            intent.action = MediaStore.ACTION_PICK_IMAGES
            galleryPhotoLauncher.launch(intent)
        }

        return binding.root
    }

    private fun listData() {
        imageList.addAll(
            listOf(
                R.drawable.template18,
                R.drawable.template19,
                R.drawable.template20,
                R.drawable.template21,
                R.drawable.template1,
                R.drawable.template2,
                R.drawable.template3,
                R.drawable.template4,
                R.drawable.template5,
                R.drawable.template6,
                R.drawable.template7,
                R.drawable.template8,
                R.drawable.template9,
                R.drawable.template10,
                R.drawable.template11,
                R.drawable.template12,
                R.drawable.template13,
                R.drawable.template14,
                R.drawable.template15,
                R.drawable.template16,
                R.drawable.template17
            )
        )
    }

    private fun handleGalleryPhotoCapture(resultCode: Int, data: Intent?) {
        if (resultCode == Activity.RESULT_OK) {
            data?.let {
                val gimageUri = it.data
                val intent = Intent(requireContext(), PhotoEditorActivity::class.java)
                intent.putExtra("GalleryPhotoURI", gimageUri.toString())
                startActivity(intent)
            }
        }
    }
}