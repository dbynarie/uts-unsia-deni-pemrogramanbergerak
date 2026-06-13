package dev.catatanku.bacabukunow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

public class BukuFragment extends Fragment {

    // Constructor kosong untuk Fragment
    public BukuFragment() {

    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        // Menghubungkan fragment dengan XML
        return inflater.inflate(
                R.layout.fragment_buku,
                container,
                false
        );
    }
}