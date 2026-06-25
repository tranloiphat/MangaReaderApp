package com.tranloiphat.mangareaderapp.viewmodel;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tranloiphat.mangareaderapp.R;
import com.tranloiphat.mangareaderapp.adapter.ChapterAdapter;
import com.tranloiphat.mangareaderapp.model.Chapter;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ChapterListAct extends AppCompatActivity {

    private RecyclerView rcvChapters;
    private List<Chapter> chapterList = new ArrayList<>();
    private ChapterAdapter chapterAdapter;
    private DatabaseReference ref;
    private String mangaId;
    private int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter_list);

        rcvChapters = findViewById(R.id.rcv_chapter);
        rcvChapters.setLayoutManager(new LinearLayoutManager(this));

        mangaId = getIntent().getStringExtra("mangaId");

        loadChapters();

        findViewById(R.id.btn_add_chapter).setOnClickListener(v -> openAddChapterDialog());
        findViewById(R.id.btn_edit_chapter).setOnClickListener(v -> openEditChapterDialog());
        findViewById(R.id.btn_delete_chapter).setOnClickListener(v -> deleteSelectedChapter());
    }

    private void loadChapters() {
        ref = FirebaseDatabase.getInstance().getReference("Comic").child(mangaId).child("chapters");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                chapterList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Chapter c = data.getValue(Chapter.class);
                    chapterList.add(c);
                }
                chapterAdapter = new ChapterAdapter(ChapterListAct.this, chapterList, index -> {
                    selectedIndex = index;
                    Toast.makeText(ChapterListAct.this, "Đã chọn: " + chapterList.get(index).getName(), Toast.LENGTH_SHORT).show();
                });
                rcvChapters.setAdapter(chapterAdapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });
    }
    private void openAddChapterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_chapter, null);
        builder.setView(view);

        EditText edtName = view.findViewById(R.id.edt_chapter_name);
        EditText edtLinks = view.findViewById(R.id.edt_chapter_links);
        Button btnSubmit = view.findViewById(R.id.btn_submit_chapter);

        AlertDialog dialog = builder.create();
        dialog.show();

        btnSubmit.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String linksText = edtLinks.getText().toString().trim();

            if (name.isEmpty() || linksText.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            List<String> links = new ArrayList<>();
            for (String link : linksText.split(",")) {
                if (!link.trim().isEmpty()) {
                    links.add(link.trim());
                }
            }

            Chapter chapter = new Chapter(links, name);

            // Đẩy vào Firebase dưới node: Comic -> mangaId -> chapters -> index
            DatabaseReference chapRef = FirebaseDatabase.getInstance()
                    .getReference("Comic").child(mangaId).child("chapters");

            // index mới = chapterList.size()
            chapRef.child(String.valueOf(chapterList.size()))
                    .setValue(chapter)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Thêm chương thành công", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Thêm thất bại: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });
    }


    private void openEditChapterDialog() {
        if (selectedIndex == -1) {
            Toast.makeText(this, "Vui lòng chọn chương để sửa", Toast.LENGTH_SHORT).show();
            return;
        }

        Chapter chapterToEdit = chapterList.get(selectedIndex);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_chapter, null);
        builder.setView(view);

        EditText edtName = view.findViewById(R.id.edt_edit_chapter_name);
        EditText edtLinks = view.findViewById(R.id.edt_edit_chapter_links);
        Button btnUpdate = view.findViewById(R.id.btn_update_chapter);

        // Hiển thị dữ liệu cũ
        edtName.setText(chapterToEdit.getName());

        StringBuilder linkString = new StringBuilder();
        if (chapterToEdit.getLinks() != null) {
            for (int i = 0; i < chapterToEdit.getLinks().size(); i++) {
                linkString.append(chapterToEdit.getLinks().get(i));
                if (i != chapterToEdit.getLinks().size() - 1)
                    linkString.append(", ");
            }
        }
        edtLinks.setText(linkString.toString());

        AlertDialog dialog = builder.create();
        dialog.show();

        btnUpdate.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String linksRaw = edtLinks.getText().toString().trim();

            if (name.isEmpty() || linksRaw.isEmpty()) {
                Toast.makeText(this, "Không được bỏ trống!", Toast.LENGTH_SHORT).show();
                return;
            }

            List<String> links = new ArrayList<>();
            for (String link : linksRaw.split(",")) {
                if (!link.trim().isEmpty()) links.add(link.trim());
            }

            Chapter updatedChapter = new Chapter(links, name);

            DatabaseReference chapRef = FirebaseDatabase.getInstance()
                    .getReference("Comic").child(mangaId).child("chapters")
                    .child(String.valueOf(selectedIndex));

            chapRef.setValue(updatedChapter)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Đã cập nhật chương", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Cập nhật thất bại: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });
    }


    private void deleteSelectedChapter() {
        if (selectedIndex == -1) return;

        ref.child(String.valueOf(selectedIndex)).removeValue()
                .addOnSuccessListener(unused -> Toast.makeText(this, "Đã xóa chương", Toast.LENGTH_SHORT).show());
    }
}
