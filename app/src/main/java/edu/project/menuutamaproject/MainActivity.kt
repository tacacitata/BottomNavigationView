package edu.project.menuutamaproject

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import edu.project.menuutamaproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    //lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //binding = ActivityMainBinding.inflate(layoutInflater)
        //setContentView(binding.root)

        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        loadFragment(HomeFragment())

        bottomNav.setOnItemSelectedListener {
            when(it.itemId){
                R.id.menu_home -> loadFragment(HomeFragment())
                R.id.menu_profil -> loadFragment(ProfileFragment())
                R.id.menu_settings -> loadFragment(SettingFragment())
                R.id.menu_notification -> loadFragment(NotificationFragment())
                R.id.menu_help -> loadFragment(HelpFragment())
            }
            true
        }


    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3