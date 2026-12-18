package com.example.androidversions;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.androidversions.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private AndroidVersionAdapter adapter;
    private final List<AndroidVersion> versionList = new ArrayList<>();
    private boolean isAscending = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initVersions();

        adapter = new AndroidVersionAdapter(versionList);
        binding.recyclerViewVersions.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewVersions.setAdapter(adapter);

        binding.btnSort.setOnClickListener(v -> {
            Collections.sort(versionList, (a, b) -> {
                int result = a.codeName.compareToIgnoreCase(b.codeName);
                return isAscending ? result : -result;
            });
            isAscending = !isAscending;
            adapter.notifyDataSetChanged();
        });
    }

    private void initVersions() {
        versionList.clear();
        versionList.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_eclair, "Eclair", "2.0 - 2.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2 - 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_ics, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4 - 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0 - 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0 - 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0 - 8.1"));
    }
}

