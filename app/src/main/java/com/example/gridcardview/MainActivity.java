package com.example.gridcardview;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.gridcardview.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private Integer item = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.mainToolbar);
        getSupportActionBar().setTitle("МОБИЛЬНЫЙ БРАУЗЕР");

        List<WebModel> list = new ArrayList<>(List.of(
                new WebModel("Mail", R.drawable.mail, "https://mail.ru"),
                new WebModel("F1News", R.drawable.formula, "https://www.f1news.ru"),
                new WebModel("VKontakte", R.drawable.vk, "https://vk.com"),
                new WebModel("GisMeteo", R.drawable.meteo, "https://www.gismeteo.ru"),
                new WebModel("TikTok", R.drawable.tiktok, "https://www.tiktok.com")
        ));

        GridViewAdapter gridViewAdapter = new GridViewAdapter(list, this);
        binding.gridViewGV.setAdapter(gridViewAdapter);

        binding.gridViewGV.setOnItemClickListener((parent, view, position, id) -> {
            item = position;
            WebModel web = list.get(position);
            Intent intent = new Intent(MainActivity.this, WebActivity.class);
            intent.putExtra("url", web.getUrl());
            startActivity(intent);

        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.exit) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}