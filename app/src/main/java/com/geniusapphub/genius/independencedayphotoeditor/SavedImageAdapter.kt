package com.geniusapphub.genius.independencedayphotoeditor

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class SavedImageAdapter(private val context: Context,private var list: List<ImageModal>) :
    RecyclerView.Adapter<SavedImageAdapter.ViewHolder>() {

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        var image: AppCompatImageView = itemView.findViewById(R.id.imageID)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val view = layoutInflater.inflate(R.layout.single_itemnav, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    fun updateList(newList: List<ImageModal>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val modal = list[position]

        Glide.with(context)
            .load(modal.v_URI)
            .into(holder.image)

        holder.image.setOnClickListener {
            val intent = Intent(context, ImageViewActivity::class.java)
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("start_position", position)
            context.startActivity(intent)
        }

    }
}