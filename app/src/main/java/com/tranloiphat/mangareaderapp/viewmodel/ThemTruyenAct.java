package com.tranloiphat.mangareaderapp.viewmodel;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.tranloiphat.mangareaderapp.R;
import com.tranloiphat.mangareaderapp.model.Manga;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ThemTruyenAct extends AppCompatActivity {

    EditText edtName, edtImage, edtAuthor, edtCategory, edtDescription, edtBackdrop, edtRate;
    Button btnAddManga;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_them_truyen);

        edtName = findViewById(R.id.edt_name);
        edtImage = findViewById(R.id.edt_image);
        edtAuthor = findViewById(R.id.edt_author);
        edtCategory = findViewById(R.id.edt_category);
        edtDescription = findViewById(R.id.edt_description);
        edtBackdrop = findViewById(R.id.edt_backdrop);
        edtRate = findViewById(R.id.edt_rate);
        btnAddManga = findViewById(R.id.btn_add_manga);

        btnAddManga.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String image = edtImage.getText().toString().trim();
            String author = edtAuthor.getText().toString().trim();
            String category = edtCategory.getText().toString().trim();
            String description = edtDescription.getText().toString().trim();
            String backdrop = edtBackdrop.getText().toString().trim();
            String rate = edtRate.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(image)) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            // Thêm truyện mới
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Comic");
            String id = ref.push().getKey();

            Manga manga = new Manga(id, name, image, category, description, author, backdrop, null, rate);
            ref.child(id).setValue(manga)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Thêm truyện thành công", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Thêm thất bại: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });
    }
}
