package com.example.website;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Order extends AppCompatActivity {

    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_order);


        button = findViewById(R.id.button);


        button.setOnClickListener(v -> {

            Intent intent = new Intent(Order.this, Place.class);
            startActivity(intent);
            Toast.makeText(
                    Order.this,
                    "Give Your Details and Place Order",
                    Toast.LENGTH_LONG
            ).show();
        });
    }
}