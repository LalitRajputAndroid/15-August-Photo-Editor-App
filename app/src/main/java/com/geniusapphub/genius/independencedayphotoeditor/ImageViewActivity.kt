package com.geniusapphub.genius.independencedayphotoeditor

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Environment
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.viewpager2.widget.ViewPager2
import com.geniusapphub.genius.independencedayphotoeditor.databinding.ActivityImageViewBinding
import java.io.File

class ImageViewActivity : AppCompatActivity() {
    lateinit var binding: ActivityImageViewBinding
    private lateinit var imageList: MutableList<ImageModal>
    private var currentPosition = 0
    private lateinit var adapter: ImagePagerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val startPosition = intent.getIntExtra("start_position", 0)

        imageList = getAllSavedImages().toMutableList()
        adapter = ImagePagerAdapter(this, imageList)
        binding.viewPager.adapter = adapter

        binding.viewPager.setCurrentItem(startPosition, false)

        // Update counter and current position
        currentPosition = startPosition
        updateCounter(currentPosition)

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                currentPosition = position
                updateCounter(position)
            }
        })

        binding.backIcon.setOnClickListener {
            finish()
        }

        binding.shareIcon.setOnClickListener {
            shareCurrentImage()
        }

        binding.deleteIcon.setOnClickListener {
            deleteCurrentImage()
        }
    }

    private fun getAllSavedImages(): List<ImageModal> {
        val folder = File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "EditedImages")
        val files = folder.listFiles() ?: return emptyList()

        return files.map { file ->
            ImageModal(v_URI = file)
        }
    }

    private fun updateCounter(position: Int) {
        val text = "${position + 1}/${imageList.size}"
        binding.imageCounter.text = text
    }

    private fun deleteCurrentImage() {
        if (imageList.isEmpty()) return

        val fileToDelete = imageList[currentPosition].v_URI
        AlertDialog.Builder(this).setTitle("Delete Image")
            .setMessage("Are you sure you want to delete this image?").setIcon(R.drawable.bin)
            .setPositiveButton("Delete") { _, _ ->
                if (fileToDelete.exists()) {
                    val deleted = fileToDelete.delete()
                    if (deleted) {
                        Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
                        imageList.removeAt(currentPosition)
                        adapter.notifyItemRemoved(currentPosition)

                        if (imageList.isEmpty()) {
//                            Toast.makeText(this, "No images left", Toast.LENGTH_SHORT).show()
                            finish()
                        } else {
                            val newPosition = currentPosition.coerceAtMost(imageList.size - 1)
                            updateCounter(newPosition)
                            binding.viewPager.setCurrentItem(newPosition, true)
                        }
                    } else {
                        Toast.makeText(this, "Delete Failed", Toast.LENGTH_SHORT).show()
                    }
                }
            }.setNegativeButton("Cancel", null).show()
    }

    private fun shareCurrentImage() {
        if (imageList.isEmpty()) return

        val imageFile = imageList[currentPosition].v_URI

        val uri = FileProvider.getUriForFile(
            this, "${packageName}.fileprovider", imageFile
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        // ✅ Har possible app ko permission dena
        val resInfoList =
            packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)
        for (resolveInfo in resInfoList) {
            val packageName = resolveInfo.activityInfo.packageName
            grantUriPermission(packageName, uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(intent, "Share Image"))
    }
}