package com.example.semester2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);

        if (tabLayout != null) {
            tabLayout.addTab(tabLayout.newTab().setText("For you"));
            tabLayout.addTab(tabLayout.newTab().setText("Top charts"));
            tabLayout.addTab(tabLayout.newTab().setText("Children"));
            tabLayout.addTab(tabLayout.newTab().setText("Premium"));
            tabLayout.addTab(tabLayout.newTab().setText("Categories"));

            if (tabLayout.getTabAt(1) != null) {
                tabLayout.getTabAt(1).select();
            }
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

            List<AppItem> apps = new ArrayList<>();

            apps.add(new AppItem(1, getString(R.string.app_1_name), getString(R.string.app_1_cat), 4.5, getString(R.string.app_1_size), R.drawable.ph_1));
            apps.add(new AppItem(2, getString(R.string.app_2_name), getString(R.string.app_2_cat), 4.6, getString(R.string.app_2_size), R.drawable.ph_2));
            apps.add(new AppItem(3, getString(R.string.app_3_name), getString(R.string.app_3_cat), 4.3, getString(R.string.app_3_size), R.drawable.ph_3));
            apps.add(new AppItem(4, getString(R.string.app_4_name), getString(R.string.app_4_cat), 4.5, getString(R.string.app_4_size), R.drawable.ph_4));
            apps.add(new AppItem(5, getString(R.string.app_5_name), getString(R.string.app_5_cat), 4.7, getString(R.string.app_5_size), R.drawable.ph_5));
            apps.add(new AppItem(6, getString(R.string.app_6_name), getString(R.string.app_6_cat), 4.4, getString(R.string.app_6_size), R.drawable.ph_6));
            apps.add(new AppItem(7, getString(R.string.app_7_name), getString(R.string.app_7_cat), 4.8, getString(R.string.app_7_size), R.drawable.ph_1));
            apps.add(new AppItem(8, getString(R.string.app_8_name), getString(R.string.app_8_cat), 4.5, getString(R.string.app_8_size), R.drawable.ph_2));
            apps.add(new AppItem(9, getString(R.string.app_9_name), getString(R.string.app_9_cat), 4.6, getString(R.string.app_9_size), R.drawable.ph_3));
            apps.add(new AppItem(10, getString(R.string.app_10_name), getString(R.string.app_10_cat), 4.2, getString(R.string.app_10_size), R.drawable.ph_4));

            AppAdapter adapter = new AppAdapter(apps);
            recyclerView.setAdapter(adapter);
        }
    }
}