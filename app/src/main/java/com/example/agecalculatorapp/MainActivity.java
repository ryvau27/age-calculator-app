package com.example.agecalculatorapp;

// Android UI and activity libraries
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// Java date and time libraries
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Main activity for the Age Calculator application.
 *
 * This activity allows the user to enter a first name,
 * last name, and date of birth. When the Calculate Age
 * button is pressed, the application validates the input,
 * calculates the user's age, and displays the result
 * in a Toast message.
 */
public class MainActivity extends AppCompatActivity {

    // Input fields for user information
    private EditText editTextFirstName;
    private EditText editTextLastName;
    private EditText editTextDOB;

    // Button used to trigger age calculation
    private Button buttonCalculate;

    /**
     * Android lifecycle method that is called when the activity
     * is first created.
     *
     * Initializes the user interface, connects Java objects to
     * XML layout components using findViewById(), and assigns
     * a click listener to the Calculate button.
     *
     * @param savedInstanceState Contains previously saved activity state.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Java variables to UI controls defined in activity_main.xml
        editTextFirstName = findViewById(R.id.editTextFirstName);
        editTextLastName  = findViewById(R.id.editTextLastName);
        editTextDOB       = findViewById(R.id.editTextDOB);
        buttonCalculate   = findViewById(R.id.buttonCalculate);

        // Execute calculateAge() whenever the button is pressed
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAge();
            }
        });
    }

    /**
     * Retrieves user input, validates the entered data,
     * calculates age based on the supplied date of birth,
     * and displays the result using a Toast notification.
     *
     * Validation includes:
     * - Ensuring all fields are completed
     * - Verifying date format (MM/DD/YYYY)
     * - Preventing future dates from being accepted
     *
     * Libraries used:
     * - SimpleDateFormat for date parsing
     * - Calendar for age calculation
     * - Toast for user feedback
     */
    private void calculateAge() {

        // Retrieve and remove extra spaces from user input
        String firstName = editTextFirstName.getText().toString().trim();
        String lastName  = editTextLastName.getText().toString().trim();
        String dobString = editTextDOB.getText().toString().trim();

        // Verify all fields contain data
        if (firstName.isEmpty() || lastName.isEmpty() || dobString.isEmpty()) {
            Toast.makeText(this, "Error: All fields are required.", Toast.LENGTH_LONG).show();
            return;
        }

        // Define required date format
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        sdf.setLenient(false);

        Date dob;

        // Convert the user's text input into a Date object
        try {
            dob = sdf.parse(dobString);
        } catch (ParseException e) {
            Toast.makeText(this, "Error: Invalid date. Use MM/DD/YYYY format.", Toast.LENGTH_LONG).show();
            return;
        }

        // Create calendar representing the user's birth date
        Calendar birthCalendar = Calendar.getInstance();
        birthCalendar.setTime(dob);

        // Create calendar representing today's date
        Calendar todayCalendar = Calendar.getInstance();

        // Calculate age by comparing birth year to current year
        int age = todayCalendar.get(Calendar.YEAR) - birthCalendar.get(Calendar.YEAR);

        // Reject dates that occur in the future
        if (age < 0) {
            Toast.makeText(this, "Error: Date of birth cannot be in the future.", Toast.LENGTH_LONG).show();
            return;
        }

        // Display calculated age to the user
        Toast.makeText(
                this,
                firstName + " " + lastName + " is " + age + " years old.",
                Toast.LENGTH_LONG
        ).show();
    }
}