package com.example.educare;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Button;
import java.util.ArrayList;
import java.util.List;

public class CareerActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CareerAdapter adapter;
    private List<CareerModel> allCareerList;
    private List<CareerModel> filteredList;

    Button btnMagang, btnKerja, btnWebinar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Info Karir & Magang");
        }

        recyclerView = findViewById(R.id.career_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnMagang = findViewById(R.id.btn_magang);
        btnKerja = findViewById(R.id.btn_kerja);
        btnWebinar = findViewById(R.id.btn_webinar);

        allCareerList = new ArrayList<>();
        filteredList = new ArrayList<>();

        prepareCareerData();

        adapter = new CareerAdapter(this, filteredList);
        recyclerView.setAdapter(adapter);

        showCategory("Magang");

        btnMagang.setOnClickListener(v -> showCategory("Magang"));
        btnKerja.setOnClickListener(v -> showCategory("Kerja"));
        btnWebinar.setOnClickListener(v -> showCategory("Webinar"));
    }

    private void showCategory(String category) {
        filteredList.clear();

        for (CareerModel item : allCareerList) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                filteredList.add(item);
            }
        }

        adapter.notifyDataSetChanged();
    }

    private void prepareCareerData() {
        allCareerList.add(new CareerModel(
                "Loker Magang Admin Sosial Media",
                "PT Kreatif Digital",
                "Magang - Full Time",
                "Mengelola media sosial & membuat konten.",
                R.drawable.poster1,
                "Magang"
        ));

        allCareerList.add(new CareerModel(
                "Webinar: Trik Lolos SNPMB 2024",
                "Tim Bimbel Maju",
                "Webinar - Gratis",
                "Strategi masuk PTN dan pemilihan jurusan.",
                R.drawable.poster1,
                "Webinar"
        ));

        allCareerList.add(new CareerModel(
                "Asisten Laboratorium Komputer",
                "SMK Jaya Abadi",
                "Lowongan Kerja - Part Time",
                "Membantu praktikum & menjaga laboratorium.",
                R.drawable.poster1,
                "Kerja"
        ));

        allCareerList.add(new CareerModel(
                "Bootcamp Dasar HTML/CSS",
                "Komunitas Programmer",
                "Workshop - Sekolah",
                "Belajar dasar web development.",
                R.drawable.poster1,
                "Magang"
        ));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
