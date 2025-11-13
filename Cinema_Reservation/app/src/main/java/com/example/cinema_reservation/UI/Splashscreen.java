package com.example.cinema_reservation.UI;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SplashScreen;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.cinema_reservation.R;

import org.json.JSONObject;

public class Splashscreen extends AppCompatActivity {
    private static int SPLASH_SCREEN = 3000;
    Animation topanim, bottomanim;
    ImageView image;
    TextView logo, slogan;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.splash_screen);



        topanim = AnimationUtils.loadAnimation(this,R.anim.top_animation);
        bottomanim = AnimationUtils.loadAnimation(this,R.anim.bottom_animation);

        image = findViewById(R.id.imglogo);
        logo = findViewById(R.id.logotext);
        slogan = findViewById(R.id.slogantext);

        image.setAnimation(topanim);
        logo.setAnimation(bottomanim);
        slogan.setAnimation(bottomanim);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE);
                String token = prefs.getString("jwt_token", null);
                Intent intent = new Intent(Splashscreen.this, Login.class);

                if (token != null && !isTokenExpired(token)) {
                    intent = new Intent(Splashscreen.this, MainActivity.class);
                }
                startActivity(intent);
                finish();
            }
        },SPLASH_SCREEN);

    }

    public boolean isTokenExpired(String token) {
        try {
            String[] parts = token.split("\\.");
            String payload = new String(Base64.decode(parts[1], Base64.DEFAULT));
            JSONObject json = new JSONObject(payload);
            long exp = json.getLong("exp");
            long now = System.currentTimeMillis() / 1000;
            return now > exp;
        } catch (Exception e) {
            return true;
        }
    }

}
