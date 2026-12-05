package com.example.website;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class Dress extends AppCompatActivity {

    AppCompatButton buyDress1, buyDress2, buyDress3, buyDress4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_dress);

        // Find buttons
        buyDress1 = findViewById(R.id.buyDress1);
        buyDress2 = findViewById(R.id.buyDress2);
        buyDress3 = findViewById(R.id.buyDress3);
        buyDress4 = findViewById(R.id.buyDress4);

        // Dress 1
        buyDress1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dress.this,
                        Order.class
                );

                startActivity(intent);
            }
        });
        buyDress2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dress.this,
                        Order.class
                );

                startActivity(intent);
            }
        });

        buyDress3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dress.this,
                        Order.class
                );

                startActivity(intent);
            }
        });

        buyDress4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dress.this,
                        Order.class
                );

                startActivity(intent);
            }
        });
    }
}