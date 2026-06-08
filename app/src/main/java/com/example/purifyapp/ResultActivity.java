package com.example.purifyapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Button buttonBack =
                findViewById(R.id.buttonBack);

        buttonBack.setOnClickListener(v -> {
            finish();
        });
    }
}