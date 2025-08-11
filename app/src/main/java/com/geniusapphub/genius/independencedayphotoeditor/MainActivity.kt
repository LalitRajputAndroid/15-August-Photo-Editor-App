package com.geniusapphub.genius.independencedayphotoeditor

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.geniusapphub.genius.independencedayphotoeditor.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setCurrentFragment(HomeFragment())
        val tabIndex = intent.getIntExtra("tab_index", 0)
        if (tabIndex == 2){
            binding.bottomNavigationID.selectedItemId = R.id.action_album
            setCurrentFragment(MyAlbumFragment())
        }

        binding.bottomNavigationID.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.action_home -> {
                    setCurrentFragment(HomeFragment())
                    true
                }
                R.id.action_album -> {
                    setCurrentFragment(MyAlbumFragment())
                    true
                }
                R.id.action_setting -> {
                    setCurrentFragment(SettingFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun setCurrentFragment(fragment: Fragment) =
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frameLayoutID, fragment)
            commit()
        }
}