package com.example.fragments_denislopezsacher

import android.os.Bundle
import androidx.fragment.app.FragmentActivity

class MainActivity : FragmentActivity() {

    private var currentFragment = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Usamos un layout con dos botones y un FragmentContainerView
        setContentView(R.layout.activity_main)

        // Si es la primera creación, añadimos el ExampleFragment (Fragment 1)
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_container_view, ExampleFragment(), "FRAGMENT1")
                .commit()
        }

        // Botón para mostrar Fragment 1
        val btnFragment1 = findViewById<android.widget.Button>(R.id.btn_fragment1)
        btnFragment1.setOnClickListener {
            if (currentFragment != 1) {
                // Transacción con animación de deslizamiento hacia la izquierda
                supportFragmentManager
                    .beginTransaction()
                    .setCustomAnimations(
                        R.anim.slide_in_left,   // enter
                        R.anim.slide_out_right, // exit
                        R.anim.slide_in_right,  // popEnter
                        R.anim.slide_out_left   // popExit
                    )
                    .replace(R.id.fragment_container_view, ExampleFragment(), "FRAGMENT1")
                    .addToBackStack(null)
                    .commit()
                currentFragment = 1
            }
        }

        // Botón para mostrar Fragment 2
        val btnFragment2 = findViewById<android.widget.Button>(R.id.btn_fragment2)
        btnFragment2.setOnClickListener {
            if (currentFragment != 2) {
                // Transacción con animación de deslizamiento hacia la derecha
                supportFragmentManager
                    .beginTransaction()
                    .setCustomAnimations(
                        R.anim.slide_in_right,  // enter
                        R.anim.slide_out_left,  // exit
                        R.anim.slide_in_left,   // popEnter
                        R.anim.slide_out_right  // popExit
                    )
                    .replace(R.id.fragment_container_view, SecondFragment(), "FRAGMENT2")
                    .addToBackStack(null)
                    .commit()
                currentFragment = 2
            }
        }
    }
}