
package com.aurashair

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

//SPLASH DE ABERTURA DO APP PEGO ONLINE PRONTO.
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash_screen)

        val logo = findViewById<ImageView>(R.id.logoAura)
        val animation = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        logo.startAnimation(animation)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, Tela1::class.java))
            finish()
        }, 3000)
    }
}
