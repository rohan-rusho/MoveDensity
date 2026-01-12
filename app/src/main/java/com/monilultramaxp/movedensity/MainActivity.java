package com.monilultramaxp.movedensity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSteps, editTextAwakeHours;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textMoveDensityResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSteps = findViewById(R.id.editTextSteps);
        editTextAwakeHours = findViewById(R.id.editTextAwakeHours);
        btnCalculate = findViewById(R.id.btnCalculateMoveDensity);
        btnCopy = findViewById(R.id.btnCopyMoveDensity);
        btnShare = findViewById(R.id.btnShareMoveDensity);
        btnReset = findViewById(R.id.btnResetMoveDensity);
        resultCard = findViewById(R.id.resultCardMoveDensity);
        textMoveDensityResult = findViewById(R.id.textMoveDensityResult);

        resultCard.setVisibility(View.VISIBLE);
        textMoveDensityResult.setText("Movement density will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateMoveDensity());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateMoveDensity() {
        String stepsStr = editTextSteps.getText().toString().trim();
        String hoursStr = editTextAwakeHours.getText().toString().trim();

        if (stepsStr.isEmpty() || hoursStr.isEmpty()) {
            Toast.makeText(this, "Enter both steps and awake hours.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int steps = Integer.parseInt(stepsStr);
            float hours = Float.parseFloat(hoursStr);

            if (steps < 0 || hours <= 0) {
                resultText = "Steps ≥ 0, hours > 0.";
            } else {
                int density = Math.round(steps / hours);
                resultText = "Movement Density: " + density + " steps/hour";
            }

            textMoveDensityResult.setText(resultText);
            btnCopy.setVisibility(resultText.startsWith("Movement Density:") ? View.VISIBLE : View.GONE);
            btnShare.setVisibility(resultText.startsWith("Movement Density:") ? View.VISIBLE : View.GONE);

        } catch (NumberFormatException e) {
            resultText = "Please enter valid numbers.";
            textMoveDensityResult.setText(resultText);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty() || !resultText.startsWith("Movement Density:")) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("MoveDensity Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty() || !resultText.startsWith("Movement Density:")) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSteps.setText("");
        editTextAwakeHours.setText("");
        resultText = "";
        textMoveDensityResult.setText("Movement density will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}