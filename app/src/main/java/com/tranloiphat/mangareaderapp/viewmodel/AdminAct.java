package com.tranloiphat.mangareaderapp.viewmodel;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tranloiphat.mangareaderapp.R;
import com.google.android.material.navigation.NavigationView;

public class AdminAct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_admin);

        NavigationView navigationView = findViewById(R.id.nav_view);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_manage_comics) {
                // Mở trang quản lý truyện
                Intent intent = new Intent(AdminAct.this, QuanLyTruyenAct.class);
                startActivity(intent);
            } else if (id == R.id.nav_logout) {
                // Xử lý đăng xuất nếu cần
                Toast.makeText(this, "Đăng xuất", Toast.LENGTH_SHORT).show();
            }


            return true;
        });
    }


}