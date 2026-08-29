package com.sabarigandan.humanoidai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    private EditText inputPrompt;
    private TextView tvAiOutput;
    private Button btnExecutePython;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputPrompt = findViewById(R.id.inputPrompt);
        tvAiOutput = findViewById(R.id.tvAiOutput);
        btnExecutePython = findViewById(R.id.btnExecutePython);

        TextView tvBranding = findViewById(R.id.tvBranding);
        tvBranding.setText("Developed by Sabarigandan | Humanoid AI v2.0 Enterprise");

        btnExecutePython.setOnClickListener(v -> {
            String promptText = inputPrompt.getText().toString().trim();
            if (!promptText.isEmpty()) {
                executePythonBridge(promptText);
            } else {
                Toast.makeText(this, "Please enter a prompt!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void executePythonBridge(String prompt) {
        new Thread(() -> {
            try {
                ProcessBuilder processBuilder = new ProcessBuilder("python", "core_engine.py", prompt);
                Process process = processBuilder.start();

                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                StringBuilder output = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line);
                }

                runOnUiThread(() -> tvAiOutput.setText(output.toString()));

            } catch (Exception e) {
                runOnUiThread(() -> tvAiOutput.setText("Execution Error: " + e.getMessage()));
            }
        }).start();
    }
}
