package com.tranloiphat.mangareaderapp.viewmodel;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tranloiphat.mangareaderapp.R;
import com.tranloiphat.mangareaderapp.adapter.MangaAdapter;
import com.tranloiphat.mangareaderapp.model.Manga;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

import dmax.dialog.SpotsDialog;

public class QuanLyTruyenAct extends AppCompatActivity implements MangaAdapter.OnItemMangaClick {

    private RecyclerView rcvManga;
    private List<Manga> Mangas;
    private DatabaseReference databaseReference;
    private MangaAdapter mangaAdapter;
    Button btnAdd, btnEdit, btnDelete,btnAddChapter;
    private int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_truyen);
        btnAdd = findViewById(R.id.btn_add);
        btnEdit = findViewById(R.id.btn_edit);
        btnDelete = findViewById(R.id.btn_delete);
        btnAddChapter = findViewById(R.id.btn_add_chapter);

        // Áp dụng padding tránh tràn status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ và setup RecyclerView
        rcvManga = findViewById(R.id.rcv_manga_list);
        rcvManga.setLayoutManager(new LinearLayoutManager(this));
        Mangas = new ArrayList<>();

        // Gọi hàm load dữ liệu
        UploadMangaItem();
        btnAddChapter.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Vui lòng chọn truyện để thêm chương", Toast.LENGTH_SHORT).show();
                return;
            }

            Manga selectedManga = Mangas.get(selectedIndex);
            Intent intent = new Intent(QuanLyTruyenAct.this, ChapterListAct.class);
            intent.putExtra("mangaId", selectedManga.getId()); // ✅ truyền id để load chương
            startActivity(intent);
        });


        btnDelete.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Vui lòng chọn truyện để xóa", Toast.LENGTH_SHORT).show();
                return;
            }

            Manga mangaToDelete = Mangas.get(selectedIndex);

            // Hiển thị xác nhận trước khi xóa
            new android.app.AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc muốn xóa truyện \"" + mangaToDelete.getName() + "\" không?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        DatabaseReference comicRef = FirebaseDatabase.getInstance()
                                .getReference("Comic")
                                .child(mangaToDelete.getId());

                        comicRef.removeValue().addOnSuccessListener(unused -> {
                            Toast.makeText(this, "Đã xóa truyện", Toast.LENGTH_SHORT).show();
                            selectedIndex = -1; // reset vị trí chọn
                        }).addOnFailureListener(e -> {
                            Toast.makeText(this, "Xóa thất bại: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(QuanLyTruyenAct.this, ThemTruyenAct.class);
            startActivity(intent);
        });
        btnEdit.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Vui lòng chọn truyện để sửa", Toast.LENGTH_SHORT).show();
                return;
            }

            Manga selectedManga = Mangas.get(selectedIndex);
            Intent intent = new Intent(QuanLyTruyenAct.this, SuaTruyenAct.class);
            intent.putExtra("manga", selectedManga); // Gửi object sang
            startActivity(intent);
        });


    }



    /**
     * Load danh sách truyện từ Firebase
     */
    private void UploadMangaItem() {
        android.app.AlertDialog alertDialog = new SpotsDialog.Builder()
                .setContext(this)
                .setCancelable(false)
                .setMessage("Đang tải truyện...")
                .build();

        alertDialog.show();

        databaseReference = FirebaseDatabase.getInstance().getReference("Comic");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Mangas.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Manga manga = data.getValue(Manga.class);
                    if (manga != null) {
                        Mangas.add(manga);
                    }
                }
                mangaAdapter = new MangaAdapter(QuanLyTruyenAct.this, Mangas, QuanLyTruyenAct.this);
                rcvManga.setAdapter(mangaAdapter);
                alertDialog.dismiss();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                alertDialog.dismiss();
                Toast.makeText(QuanLyTruyenAct.this, "Lỗi tải dữ liệu!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Xử lý khi click vào item trong danh sách truyện
     */
    @Override
    public void onMangaItemClick(int clickedItemIndex) {
        selectedIndex = clickedItemIndex;
        Manga selectedManga = Mangas.get(clickedItemIndex);
        Toast.makeText(this, "Đã chọn: " + selectedManga.getName(), Toast.LENGTH_SHORT).show();
    }

}
