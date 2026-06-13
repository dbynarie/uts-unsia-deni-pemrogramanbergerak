package dev.catatanku.bacabukunow;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    // Waktu splash screen tampil, 3000 ms = 3 detik
    int waktuSplash = 3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Java dengan XML splash
        setContentView(R.layout.activity_splash);

        // Menunggu 3 detik lalu pindah ke LoginActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                // Pindah halaman ke LoginActivity
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);

                // Menutup SplashActivity
                finish();
            }
        }, waktuSplash);
    }
}