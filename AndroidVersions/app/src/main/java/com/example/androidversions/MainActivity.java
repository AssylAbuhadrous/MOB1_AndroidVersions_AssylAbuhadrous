package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<AndroidVersion> versions = new ArrayList<>();
    private AndroidVersionAdapter adapter;
    private boolean sortedAlphabetically = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        versions.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        versions.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0 - 2.1"));
        versions.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 - 2.2.3"));
        versions.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        versions.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        versions.add(new AndroidVersion(R.drawable.ice_cream_sandwich, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        versions.add(new AndroidVersion(R.drawable.jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        versions.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 - 4.4.4"));
        versions.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 - 5.1.1"));
        versions.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        versions.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 - 7.1.2"));
        versions.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 - 8.1"));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AndroidVersionAdapter(versions);
        recyclerView.setAdapter(adapter);

        Button sortButton = findViewById(R.id.sortButton);
        sortButton.setOnClickListener(v -> {
            if (sortedAlphabetically) {
                versions.sort(Comparator.comparingDouble(
                        version -> Double.parseDouble(version.version.split(" ")[0])));
                sortButton.setText("Sort A-Z");
            } else {
                versions.sort(Comparator.comparing(version -> version.codeName));
                sortButton.setText("Sort by Version");
            }
            sortedAlphabetically = !sortedAlphabetically;
            adapter.notifyDataSetChanged();
        });
    }
}