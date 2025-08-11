package com.geniusapphub.genius.independencedayphotoeditor

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.geniusapphub.genius.independencedayphotoeditor.databinding.FragmentSettingBinding
import androidx.core.net.toUri

class SettingFragment : Fragment() {
    private lateinit var binding: FragmentSettingBinding
    private val aboutUSLink = "https://hilarious-sable-geniusapphub.netlify.app/#about"
    private val privacyPolicy = "https://hilarious-sable-geniusapphub.netlify.app/privacy-policy"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSettingBinding.inflate(layoutInflater)


        binding.aboutUS.setOnClickListener {
            try {
                val myIntent = Intent(Intent.ACTION_VIEW, aboutUSLink.toUri())
                startActivity(myIntent)
            } catch (e: ActivityNotFoundException) {
                e.printStackTrace()
            }

        }

        binding.contactUS.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            val data = "mailto:geniusapphub.dev@gmail.com".toUri()
            intent.data = data
            startActivity(intent)
        }

        binding.privacypolicy.setOnClickListener {
            try {
                val myIntent = Intent(Intent.ACTION_VIEW, privacyPolicy.toUri())
                startActivity(myIntent)
            } catch (e: ActivityNotFoundException) {
                e.printStackTrace()
            }
        }


        binding.share.setOnClickListener {
            shareApp()
        }



        return binding.root
    }
    private fun shareApp() {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Check out this app!")
            val appPackageName = "com.geniusapphub.genius.independencedayphotoeditor"
            val shareMessage = "Hey! Check out this app:\n" +
                    "https://play.google.com/store/apps/details?id=$appPackageName"
            putExtra(Intent.EXTRA_TEXT, shareMessage)
        }
        startActivity(Intent.createChooser(shareIntent, "Share via"))
    }
}