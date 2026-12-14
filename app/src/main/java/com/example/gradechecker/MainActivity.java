package com.example.gradechecker;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "GradeChecker";
    private EditText etMark;
    private TextView tvGrade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        etMark = findViewById(R.id.etMark);
        tvGrade = findViewById(R.id.tvGrade);
        Button btnCheck = findViewById(R.id.btnCheck);

        btnCheck.setOnClickListener(v -> {
            String text = etMark.getText().toString();
            if (text.isEmpty()) {
                etMark.setError("Enter a mark");
                return;
            }
            int mark = Integer.parseInt(text);

            AlertDialog wait = new MaterialAlertDialogBuilder(this)
                    .setView(R.layout.dialog_wait)
                    .setCancelable(false).show();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                wait.dismiss();   // when the work ends
                tvGrade.setText("Grade: " + toGrade(mark));
            }, 1500);            // 1.5 seconds


        });
        Button btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(v ->
                new MaterialAlertDialogBuilder(this)
                        .setTitle("Clear the mark?")
                        .setMessage("The box will be emptied.")
                        .setPositiveButton("Clear", (d, w) -> {
                            etMark.setText("");
                            tvGrade.setText("");
                        })
                        .setNegativeButton("Cancel", null)
                        .show());


        Log.d(TAG, "Main onCreate");
    }

// last line of onCreate():  Log.d(TAG, "Main onCreate");

    @Override protected void onStart() {
        super.onStart();   Log.d(TAG, "Main onStart"); }
    @Override protected void onResume() {
        super.onResume();  Log.d(TAG, "Main onResume"); }
    @Override protected void onPause() {
        super.onPause();   Log.d(TAG, "Main onPause"); }
    @Override protected void onStop() {
        super.onStop();    Log.d(TAG, "Main onStop"); }
    @Override protected void onDestroy() {
        super.onDestroy(); Log.d(TAG, "Main onDestroy"); }



    private String toGrade(int mark) {
        if (mark >= 80) return "A";
        else if (mark >= 65) return "B";
        else if (mark >= 50) return "C";
        else if (mark >= 40) return "D";
        else return "F (fail)";
    }

}