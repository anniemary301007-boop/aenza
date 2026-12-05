package com.example.website;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class Signup extends AppCompatActivity {

    EditText name, email, signupUsername, signupPassword;

    Spinner ageSpinner;

    RadioGroup genderGroup;

    Button dobButton, signupButton;

    CheckBox termsCheckbox;

    String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);



        name = findViewById(R.id.name);
        email = findViewById(R.id.email);

        ageSpinner = findViewById(R.id.ageSpinner);

        genderGroup = findViewById(R.id.genderGroup);

        dobButton = findViewById(R.id.dobButton);

        signupUsername = findViewById(R.id.signupUsername);
        signupPassword = findViewById(R.id.signupPassword);

        termsCheckbox = findViewById(R.id.termsCheckbox);

        signupButton = findViewById(R.id.signupButton);



        String[] ages = {
                "Select Age",
                "18",
                "19",
                "20",
                "21",
                "22",
                "23",
                "24",
                "25"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                ages
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        ageSpinner.setAdapter(adapter);



        dobButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Calendar calendar = Calendar.getInstance();

                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog =
                        new DatePickerDialog(
                                Signup.this,

                                new DatePickerDialog.OnDateSetListener() {

                                    @Override
                                    public void onDateSet(
                                            DatePicker view,
                                            int year,
                                            int month,
                                            int dayOfMonth) {

                                        selectedDate =
                                                dayOfMonth + "/" +
                                                        (month + 1) + "/" +
                                                        year;

                                        dobButton.setText(selectedDate);
                                    }
                                },

                                year,
                                month,
                                day
                        );

                datePickerDialog.show();
            }
        });



        signupButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {


                String nameText =
                        name.getText().toString().trim();

                String emailText =
                        email.getText().toString().trim();

                String usernameText =
                        signupUsername.getText().toString().trim();

                String passwordText =
                        signupPassword.getText().toString().trim();



                int selectedGenderId =
                        genderGroup.getCheckedRadioButtonId();

                String genderText = "";

                if (selectedGenderId != -1) {

                    RadioButton selectedGender =
                            findViewById(selectedGenderId);

                    genderText =
                            selectedGender.getText().toString();
                }



                if (nameText.isEmpty()) {

                    name.setError("Enter your name");
                    return;
                }

                if (emailText.isEmpty()) {

                    email.setError("Enter your email");
                    return;
                }

                if (ageSpinner.getSelectedItemPosition() == 0) {

                    Toast.makeText(
                            Signup.this,
                            "Select your age",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                if (selectedGenderId == -1) {

                    Toast.makeText(
                            Signup.this,
                            "Select your gender",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                if (selectedDate.isEmpty()) {

                    Toast.makeText(
                            Signup.this,
                            "Select your date of birth",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                if (usernameText.isEmpty()) {

                    signupUsername.setError("Enter username");
                    return;
                }

                if (passwordText.isEmpty()) {

                    signupPassword.setError("Enter password");
                    return;
                }

                if (!termsCheckbox.isChecked()) {

                    Toast.makeText(
                            Signup.this,
                            "Please agree to the terms and conditions",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }



                Toast.makeText(
                        Signup.this,
                        "Sign Up Successful",
                        Toast.LENGTH_SHORT
                ).show();



                Intent intent =
                        new Intent(
                                Signup.this,
                                MainActivity.class
                        );

                startActivity(intent);

                finish();
            }
        });
    }
}

