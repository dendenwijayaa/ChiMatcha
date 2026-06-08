package com.example.chimatcha;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View logoContainer = findViewById(R.id.splash_logo_container);
        View waveContainer = findViewById(R.id.wave_container);

        // Logo starts above screen
        logoContainer.setTranslationY(-400f);

        // Slide logo down
        ObjectAnimator slideDown = ObjectAnimator.ofFloat(logoContainer, "translationY", -400f, 0f);
        slideDown.setDuration(900);
        slideDown.setInterpolator(new DecelerateInterpolator());
        slideDown.start();

        // After logo lands, animate waves sliding up
        new Handler().postDelayed(() -> {
            ObjectAnimator wavesUp = ObjectAnimator.ofFloat(waveContainer, "translationY", 500f, 0f);
            wavesUp.setDuration(1000);
            wavesUp.setInterpolator(new DecelerateInterpolator());
            wavesUp.start();
        }, 1000);

        // Go to login
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left);
            finish();
        }, 2800);
    }
}