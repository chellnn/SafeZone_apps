package com.example.educare;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

public class MotivationActivity extends AppCompatActivity {

    private TextView tvQuote, tvAuthor;
    private Button btnNextQuote;
    private static final String API_URL = "https://api.kanye.rest/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_motivation);

        tvQuote = findViewById(R.id.tv_quote);
        tvAuthor = findViewById(R.id.tv_author);
        btnNextQuote = findViewById(R.id.btn_next_quote);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Daily Motivation");
        }

        fetchQuote();

        btnNextQuote.setOnClickListener(v -> fetchQuote());
    }

    private void fetchQuote() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                API_URL,
                null,
                response -> {
                    try {
                        String quote = response.getString("quote");

                        tvQuote.setText(quote);
                        tvAuthor.setText("- Kanye West");

                    } catch (Exception e) {
                        tvQuote.setText("Terjadi kesalahan saat membaca data.");
                    }
                },
                error -> tvQuote.setText("Gagal mengambil quote. Coba lagi.")
        );

        queue.add(request);
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
