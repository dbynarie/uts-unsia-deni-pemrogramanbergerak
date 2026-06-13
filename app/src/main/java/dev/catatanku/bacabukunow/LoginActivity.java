package dev.catatanku.bacabukunow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    // Deklarasi komponen dari XML
    EditText etUsername, etPassword;
    Spinner spStatus;
    Button btnLogin;
    TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Java dengan XML login
        setContentView(R.layout.activity_login);

        // Mengambil komponen berdasarkan id di XML
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spStatus = findViewById(R.id.spStatus);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        // Data status untuk spinner
        String[] dataStatus = {"Admin", "User"};

        // Adapter untuk menampilkan data ke spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                dataStatus
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        // Aksi tombol login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Mengambil input dari user
                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();
                String status = spStatus.getSelectedItem().toString();

                // Validasi username dan password
                if (username.equals("deni") && password.equals("12345")) {

                    // Pindah ke DashboardActivity
                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);

                    // Mengirim data username dan status ke dashboard
                    intent.putExtra("username", username);
                    intent.putExtra("status", status);

                    startActivity(intent);
                    finish();

                } else {

                    // Pesan jika login gagal
                    Toast.makeText(
                            LoginActivity.this,
                            "Username atau Password salah",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        // Aksi teks register
        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Pindah ke halaman Register
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}