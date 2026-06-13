package dev.catatanku.bacabukunow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class DashboardActivity extends AppCompatActivity {

    // Deklarasi komponen dari XML
    TextView tvUser;
    Button btnHome, btnBuku, btnLaporan, btnLogout;

    // Variabel untuk menyimpan data dari LoginActivity
    String username, status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Java dengan XML dashboard
        setContentView(R.layout.activity_dashboard);

        // Mengambil komponen berdasarkan id XML
        tvUser = findViewById(R.id.tvUser);
        btnHome = findViewById(R.id.btnHome);
        btnBuku = findViewById(R.id.btnBuku);
        btnLaporan = findViewById(R.id.btnLaporan);
        btnLogout = findViewById(R.id.btnLogout);

        // Mengambil data dari LoginActivity
        username = getIntent().getStringExtra("username");
        status = getIntent().getStringExtra("status");

        // Menampilkan username dan status
        tvUser.setText("Selamat Datang, " + username + "\nStatus: " + status);

        // Fragment awal saat dashboard dibuka
        bukaFragment(new HomeFragment());

        // Tombol menu Home
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                bukaFragment(new HomeFragment());
            }
        });

        // Tombol menu Buku
        btnBuku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                bukaFragment(new BukuFragment());
            }
        });

        // Tombol menu Laporan
        btnLaporan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Admin boleh membuka laporan
                if (status.equals("Admin")) {
                    bukaFragment(new LaporanFragment());
                } else {

                    // User tidak boleh membuka laporan
                    Toast.makeText(
                            DashboardActivity.this,
                            "User tidak memiliki akses ke menu laporan",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        // Tombol logout
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Kembali ke halaman Login
                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    // Method untuk mengganti fragment di dashboard
    private void bukaFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameFragment, fragment)
                .commit();
    }
}