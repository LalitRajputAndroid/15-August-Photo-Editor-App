package com.geniusapphub.genius.independencedayphotoeditor

import android.os.Bundle
import android.os.Environment
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.geniusapphub.genius.independencedayphotoeditor.databinding.FragmentMyAlbumBinding
import java.io.File


class MyAlbumFragment : Fragment() {
    lateinit var binding: FragmentMyAlbumBinding
    private val imageList = mutableListOf<Int>()
    lateinit var adapter: SavedImageAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMyAlbumBinding.inflate(layoutInflater)


        adapter = SavedImageAdapter(requireContext().applicationContext, getAllSavedImages())
        binding.recyclerViewID.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerViewID.adapter = adapter
        binding.recyclerViewID.setHasFixedSize(true)

        refreshData()

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        refreshData()
    }

    private fun refreshData() {
        val newList = getAllSavedImages()
        adapter.updateList(newList)

        if (newList.isEmpty()) {
            binding.tvNoImages.visibility = View.VISIBLE
            binding.recyclerViewID.visibility = View.GONE
        } else {
            binding.tvNoImages.visibility = View.GONE
            binding.recyclerViewID.visibility = View.VISIBLE
        }
    }

    private fun getAllSavedImages(): List<ImageModal> {
        val folder = File(
            requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES),
            "EditedImages"
        )
        val files = folder.listFiles() ?: return emptyList()

        return files.map { file ->
            ImageModal(v_URI = file)
        }
    }
}