
package com.example.gradechecker;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "GradeChecker";

    // Keys for saving data
    private static final String KEY_GRADE = "grade";
    private static final String KEY_HISTORY = "history";

    // Variables
    private EditText etMark;
    private TextView tvGrade;
    private LinearLayout historyBox;

    private ArrayList<String> history = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect XML components
        etMark = findViewById(R.id.etMark);
        tvGrade = findViewById(R.id.tvGrade);
        historyBox = findViewById(R.id.historyBox);

        // Step 12: Restore Grade and History
        if (savedInstanceState != null) {

            tvGrade.setText(
                    savedInstanceState.getString(KEY_GRADE, "")
            );

            ArrayList<String> savedHistory =
                    savedInstanceState.getStringArrayList(KEY_HISTORY);

            if (savedHistory != null) {

                history = savedHistory;

                for (String line : history) {

                    addHistoryRow(line);

                }
            }
        }

        // Check Button
        Button btnCheck = findViewById(R.id.btnCheck);

        btnCheck.setOnClickListener(v -> {

            String text = etMark.getText().toString().trim();

            if (text.isEmpty()) {

                etMark.setError("Enter a mark");

                return;
            }

            int mark;

            try {

                mark = Integer.parseInt(text);

            } catch (NumberFormatException e) {

                etMark.setError("Enter a valid mark");

                return;
            }

            if (mark < 0 || mark > 100) {

                etMark.setError("Mark must be between 0 and 100");

                return;
            }

            // Loading Dialog
            AlertDialog wait =
                    new MaterialAlertDialogBuilder(this)
                            .setView(R.layout.dialog_wait)
                            .setCancelable(false)
                            .show();

            new Handler(Looper.getMainLooper()).postDelayed(() -> {

                wait.dismiss();

                String grade = toGrade(mark);

                tvGrade.setText("Grade: " + grade);

                // Intent to ResultActivity
                Intent intent = new Intent(
                        MainActivity.this,
                        ResultActivity.class
                );

                intent.putExtra(
                        ResultActivity.EXTRA_MARK,
                        mark
                );

                intent.putExtra(
                        ResultActivity.EXTRA_GRADE,
                        grade
                );

                // Step 11: Add History
                String line = mark + " -> " + grade;

                history.add(line);

                addHistoryRow(line);

                // Open ResultActivity
                startActivity(intent);

            }, 1500);

        });

        // Clear Button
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

                        .show()
        );

        Log.d(TAG, "Main onCreate");

    }

    // Convert Mark to Grade
    private String toGrade(int mark) {

        if (mark >= 80) {

            return "A";

        } else if (mark >= 65) {

            return "B";

        } else if (mark >= 50) {

            return "C";

        } else if (mark >= 40) {

            return "D";

        } else {

            return "F";
        }
    }

    // Step 11: Create History Row
    private void addHistoryRow(String line) {

        TextView tv = new TextView(this);

        tv.setText(line);

        tv.setTextSize(
                TypedValue.COMPLEX_UNIT_SP,
                16
        );

        tv.setPadding(
                0,
                dp(4),
                0,
                dp(4)
        );

        // Latest history appears at the top
        historyBox.addView(tv, 0);

    }

    // Convert dp to pixels
    private int dp(int v) {

        return Math.round(

                TypedValue.applyDimension(

                        TypedValue.COMPLEX_UNIT_DIP,

                        v,

                        getResources().getDisplayMetrics()
        );

    }

    // Step 12: Save Grade and History
    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        // Save Grade
        outState.putString(
                KEY_GRADE,
                tvGrade.getText().toString()
        );

        // Save History
        outState.putStringArrayList(
                KEY_HISTORY,
                history
        );

    }

    // Activity Lifecycle
    @Override
    protected void onStart() {

        super.onStart();

        Log.d(TAG, "Main onStart");

    }

    @Override
    protected void onResume() {

        super.onResume();

        Log.d(TAG, "Main onResume");

    }

    @Override
    protected void onPause() {

        super.onPause();

        Log.d(TAG, "Main onPause");

    }

    @Override
    protected void onStop() {

        super.onStop();

        Log.d(TAG, "Main onStop");

    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        Log.d(TAG, "Main onDestroy");

    }

}
