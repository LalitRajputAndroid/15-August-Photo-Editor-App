package com.geniusapphub.genius.independencedayphotoeditor

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.geniusapphub.genius.independencedayphotoeditor.photoediting.PhotoEditorActivity

class ImageAdapter(private val context: Context, private val list: List<Int>) :
    RecyclerView.Adapter<ImageAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val view = layoutInflater.inflate(R.layout.single_itemnav, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val modal = list[position]

        Glide.with(context)
            .load(modal)
            .into(holder.image)

        holder.image.setOnClickListener {

            println("Path----------${modal}")
            val intent = Intent(context, PhotoEditorActivity::class.java)
            intent.putExtra("TempPhotoURI", modal.toString())
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }

    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        var image: AppCompatImageView = itemView.findViewById(R.id.imageID)
    }

}