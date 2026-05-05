package com.example.patientsymptonchecker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * MainActivity for the Patient Symptom Checker application.
 * This app allows users to enter patient details and select symptoms
 * to receive a summary of their health status.
 */
public class MainActivity extends AppCompatActivity {

    private EditText etName, etAge;
    private RadioGroup rgGender;
    private CheckBox cbFever, cbCough, cbHeadache, cbFatigue;
    private Button btnSubmit;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable Edge-to-Edge display
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        // Handle window insets for proper padding with system bars
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Initialize UI components
        initializeViews();

        // Set up click listener for the submit button
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processSymptomCheck();
            }
        });
    }

    private void initializeViews() {
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        rgGender = findViewById(R.id.rgGender);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbFatigue = findViewById(R.id.cbFatigue);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);
    }

    /**
     * Validates input fields and displays the result based on selected symptoms.
     */
    private void processSymptomCheck() {
        String name = etName.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        int selectedGenderId = rgGender.getCheckedRadioButtonId();

        // Basic validation: Ensure all primary fields are filled
        if (name.isEmpty() || ageStr.isEmpty() || selectedGenderId == -1) {
            tvResult.setText(getString(R.string.error_missing_info));
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            return;
        }

        // Reset text color for valid results
        tvResult.setTextColor(getResources().getColor(android.R.color.black));

        // Get selected gender text
        RadioButton rbSelectedGender = findViewById(selectedGenderId);
        String gender = rbSelectedGender.getText().toString();

        // Compile list of selected symptoms
        StringBuilder symptomsBuilder = new StringBuilder();
        int symptomCount = 0;

        if (cbFever.isChecked()) { 
            symptomsBuilder.append(getString(R.string.symptom_fever)).append(", "); 
            symptomCount++; 
        }
        if (cbCough.isChecked()) { 
            symptomsBuilder.append(getString(R.string.symptom_cough)).append(", "); 
            symptomCount++; 
        }
        if (cbHeadache.isChecked()) { 
            symptomsBuilder.append(getString(R.string.symptom_headache)).append(", "); 
            symptomCount++; 
        }
        if (cbFatigue.isChecked()) { 
            symptomsBuilder.append(getString(R.string.symptom_fatigue)).append(", "); 
            symptomCount++; 
        }

        String result;
        if (symptomCount == 0) {
            // No symptoms selected
            result = getString(R.string.result_no_symptoms, name, ageStr, gender);
        } else {
            // Remove trailing comma and space
            String symptomsText = symptomsBuilder.toString();
            if (symptomsText.endsWith(", ")) {
                symptomsText = symptomsText.substring(0, symptomsText.length() - 2);
            }
            // Display symptoms summary
            result = getString(R.string.result_with_symptoms, name, ageStr, gender, symptomsText);
        }

        tvResult.setText(result);
    }
}