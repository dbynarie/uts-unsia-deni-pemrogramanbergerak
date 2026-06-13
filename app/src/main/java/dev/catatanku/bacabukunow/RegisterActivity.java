package dev.catatanku.bacabukunow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    // TextView untuk kembali ke login
    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Java dengan XML register
        setContentView(R.layout.activity_register);

        // Mengambil komponen dari XML
        tvLogin = findViewById(R.id.tvLogin);

        // Aksi ketika tulisan Login diklik
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Kembali ke halaman Login
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}