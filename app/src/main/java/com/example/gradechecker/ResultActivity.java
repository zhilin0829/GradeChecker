package com.example.gradechecker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    public static final String EXTRA_MARK = "com.example.gradechecker.MARK";
    public static final String EXTRA_GRADE = "com.example.gradechecker.GRADE";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_result);
        TextView tvMark = findViewById(R.id.tvMark);
        TextView tvResult = findViewById(R.id.tvResult);
        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnBack = findViewById(R.id.btnBack);

        int mark = getIntent().getIntExtra(EXTRA_MARK, 0);
        String grade = getIntent().getStringExtra(EXTRA_GRADE);
        tvMark.setText("Mark: " + mark);
        tvResult.setText("Grade: " + grade);
        tvMessage.setText(mark >= 40 ? "Well done!" : "Try again next time.");

        btnBack.setOnClickListener(v -> finish());

        Button btnShare = findViewById(R.id.btnShare);
        btnShare.setOnClickListener(v -> {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT,
                    "My mark is " + mark + ", grade " + grade);
            startActivity(Intent.createChooser(send,
                    "Share result"));
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}