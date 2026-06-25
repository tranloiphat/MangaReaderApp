package com.tranloiphat.mangareaderapp.viewmodel;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.tranloiphat.mangareaderapp.R;
import com.tranloiphat.mangareaderapp.model.Manga;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SuaTruyenAct extends AppCompatActivity {

    EditText edtName, edtImage, edtAuthor, edtCategory,edtDescription, edtBackdrop, edtRate;
    Button btnSave;

    String mangaId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sua_truyen);

        edtName = findViewById(R.id.edt_name);
        edtImage = findViewById(R.id.edt_image);
        edtAuthor = findViewById(R.id.edt_author);
        edtCategory = findViewById(R.id.edt_category);
        btnSave = findViewById(R.id.btn_save);
        edtDescription = findViewById(R.id.edt_description);
        edtBackdrop = findViewById(R.id.edt_backdrop);
        edtRate = findViewById(R.id.edt_rate);

        // Nhận dữ liệu
        Manga manga = (Manga) getIntent().getSerializableExtra("manga");
        if (manga != null) {
            mangaId = manga.getId();
            edtName.setText(manga.getName());
            edtImage.setText(manga.getImage());
            edtAuthor.setText(manga.getAuthor());
            edtCategory.setText(manga.getCategory());
            edtDescription.setText(manga.getDescription());
            edtBackdrop.setText(manga.getBackdrop());
            edtRate.setText(manga.getRate());

        }

        btnSave.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String image = edtImage.getText().toString().trim();
            String author = edtAuthor.getText().toString().trim();
            String category = edtCategory.getText().toString().trim();
            String description = edtDescription.getText().toString().trim();
            String backdrop = edtBackdrop.getText().toString().trim();
            String rate = edtRate.getText().toString().trim();



            if (name.isEmpty() || image.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ", Toast.LENGTH_SHORT).show();
                return;
            }

            DatabaseReference ref = FirebaseDatabase.getInstance()
                    .getReference("Comic").child(mangaId);

            ref.child("name").setValue(name);
            ref.child("image").setValue(image);
            ref.child("author").setValue(author);
            ref.child("category").setValue(category);
            ref.child("description").setValue(description);
            ref.child("backdrop").setValue(backdrop);
            ref.child("rate").setValue(rate);

            Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
