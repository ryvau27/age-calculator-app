package com.example.agecalculatorapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText editTextFirstName;
    private EditText editTextLastName;
    private EditText editTextDOB;
    private Button buttonCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFirstName = findViewById(R.id.editTextFirstName);
        editTextLastName  = findViewById(R.id.editTextLastName);
        editTextDOB       = findViewById(R.id.editTextDOB);
        buttonCalculate   = findViewById(R.id.buttonCalculate);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAge();
            }
        });
    }

    private void calculateAge() {

        String firstName = editTextFirstName.getText().toString().trim();
        String lastName  = editTextLastName.getText().toString().trim();
        String dobString = editTextDOB.getText().toString().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || dobString.isEmpty()) {
            Toast.makeText(this, "Error: All fields are required.", Toast.LENGTH_LONG).show();
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        sdf.setLenient(false);

        Date dob;
        try {
            dob = sdf.parse(dobString);
        } catch (ParseException e) {
            Toast.makeText(this, "Error: Invalid date. Use MM/DD/YYYY format.", Toast.LENGTH_LONG).show();
            return;
        }

        Calendar birthCalendar = Calendar.getInstance();
        birthCalendar.setTime(dob);

        Calendar todayCalendar = Calendar.getInstance();

        int age = todayCalendar.get(Calendar.YEAR) - birthCalendar.get(Calendar.YEAR);

        if (age < 0) {
            Toast.makeText(this, "Error: Date of birth cannot be in the future.", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(
                this,
                firstName + " " + lastName + " is " + age + " years old.",
                Toast.LENGTH_LONG
        ).show();
    }
}