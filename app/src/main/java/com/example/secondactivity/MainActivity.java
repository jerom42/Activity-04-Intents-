package com.example.secondactivity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    private Button btnClick;
    private EditText etData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Link button resource to button object
        btnClick = findViewById(R.id.btnClick);

        // Link EditText resource to EditText object
        etData = findViewById(R.id.etData);

        // Set button click event handler
        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get text from EditText and convert to string
                String data = etData.getText().toString();

                // Create intent to open SecondActivity
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);

                // Pass data to SecondActivity using putExtra
                intent.putExtra("user_data", data);

                // Start the second activity
                startActivity(intent);
            }
        });
    }
}