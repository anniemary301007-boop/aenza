package com.example.website;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Place extends AppCompatActivity {

    EditText editName, editPhone, editAddress, editQuantity;

    RadioGroup sizeGroup, paymentGroup;

    Button confirmOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_place);

        editName = findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);
        editAddress = findViewById(R.id.editAddress);
        editQuantity = findViewById(R.id.editQuantity);

        sizeGroup = findViewById(R.id.sizeGroup);
        paymentGroup = findViewById(R.id.paymentGroup);

        confirmOrder = findViewById(R.id.confirmOrder);

        confirmOrder.setOnClickListener(v -> {

            if (editName.getText().toString().isEmpty()) {
                Toast.makeText(Place.this,
                        "Please enter your name",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (editPhone.getText().toString().isEmpty()) {
                Toast.makeText(Place.this,
                        "Please enter your phone number",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (editAddress.getText().toString().isEmpty()) {
                Toast.makeText(Place.this,
                        "Please enter your address",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (editQuantity.getText().toString().isEmpty()) {
                Toast.makeText(Place.this,
                        "Please enter your quantity",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (sizeGroup.getCheckedRadioButtonId() == -1) {
                Toast.makeText(Place.this,
                        "Please select a size",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (paymentGroup.getCheckedRadioButtonId() == -1) {
                Toast.makeText(Place.this,
                        "Please select payment method",
                        Toast.LENGTH_LONG).show();
                return;
            }

            Toast.makeText(
                    Place.this,
                    "Order placed successfully!",
                    Toast.LENGTH_LONG
            ).show();

            finish();
        });
    }
}