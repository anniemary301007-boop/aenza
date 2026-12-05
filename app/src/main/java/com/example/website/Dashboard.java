package com.example.website;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {

    Button dressbutton;
    Button shoebutton;
    Button bagbutton;
    Button watchbutton;
    Button makeupbutton;
    Button jewellerybutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Find Buttons
        dressbutton = findViewById(R.id.dressbutton);
        shoebutton = findViewById(R.id.shoebutton);
        bagbutton = findViewById(R.id.bagbutton);
        watchbutton = findViewById(R.id.watchbutton);
        makeupbutton = findViewById(R.id.makeupbutton);
        jewellerybutton = findViewById(R.id.jewellerybutton);


        // Dress Button
        dressbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dashboard.this,
                        Dress.class
                );

                startActivity(intent);
            }
        });


        // Shoe Button
        shoebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dashboard.this,
                        Dress.class
                );

                startActivity(intent);
            }
        });


        // Bag Button
        bagbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dashboard.this,
                        Dress.class
                );

                startActivity(intent);
            }
        });


        // Watch Button
        watchbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dashboard.this,
                        Dress.class
                );

                startActivity(intent);
            }
        });


        // Makeup Button
        makeupbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dashboard.this,
                        Dress.class
                );

                startActivity(intent);
            }
        });


        // Jewellery Button
        jewellerybutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        Dashboard.this,
                        Dress.class
                );

                startActivity(intent);
            }
        });

    }
}