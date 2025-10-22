package com.example.songcatalogueapp

import android.animation.Animator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.splash_screen)
//        val textView = findViewById(R.id.messageLabel) as TextView
//        textView.setText(R.string.message)
//        val lottieAnimationView = findViewById<LottieAnimationView>(R.id.lottieAnimation)
//        Handler(Looper.getMainLooper()).run {
//            postDelayed(
//                {
//                    lottieAnimationView.cancelAnimation()
//                },
//                3_000
//            )
//        }
//
//        lottieAnimationView.addAnimatorListener(object: Animator.AnimatorListener {
//            override fun onAnimationCancel(animation: Animator) {
//
//            }
//
//            override fun onAnimationEnd(animation: Animator) {
//                // no-op
//            }
//
//            override fun onAnimationRepeat(animation: Animator) {
//                // no-op
//            }
//
//            override fun onAnimationStart(animation: Animator) {
//                // no-op
//            }
//
//        })

    }
}

