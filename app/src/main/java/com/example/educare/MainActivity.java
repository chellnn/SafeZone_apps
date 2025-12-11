package com.example.educare;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private CardView cardConsultation, cardCareer, cardMotivation;

    private static final String GOOGLE_FORM_URL = "https://forms.gle/YkBgHAfUfy2bZz8f7";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardConsultation = findViewById(R.id.card_consultation);
        cardCareer = findViewById(R.id.card_career);
        cardMotivation = findViewById(R.id.card_motivation);

        cardConsultation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(GOOGLE_FORM_URL));
                try {
                    startActivity(intent);
                    Toast.makeText(MainActivity.this, "Membuka Google Form Konsultasi...", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Tidak dapat membuka link. Pastikan Anda memiliki aplikasi browser.", Toast.LENGTH_LONG).show();
                }
            }
        });

        cardCareer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CareerActivity.class);
                startActivity(intent);
            }
        });

        cardMotivation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MotivationActivity.class);
                startActivity(intent);
            }
        });
    }
}