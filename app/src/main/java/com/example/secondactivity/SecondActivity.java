package com.example.secondactivity;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

import com.google.android.material.appbar.MaterialToolbar;

public class SecondActivity extends AppCompatActivity {

    private TextView tvData;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Enable the Up button (arrow) in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Second Activity");
        }

        // Link TextView resource to TextView object
        tvData = findViewById(R.id.tvData);
        btnBack = findViewById(R.id.btnBack);

        // Get the intent that started this activity
        Intent intent = getIntent();

        // Retrieve the data passed from MainActivity
        String receivedData = intent.getStringExtra("user_data");

        // Display the received data in TextView
        tvData.setText(receivedData);

        // Set up back button (optional)
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Close current activity and return to previous
            }
        });
    }
        // Handle the up button press
        @Override
        public boolean onSupportNavigateUp() {
            finish(); // Close current activity and return to parent
            return true;
        }
            @Override
            public boolean onOptionsItemSelected(android.view.MenuItem item) {
                switch (item.getItemId()) {
                    case android.R.id.home:
                        onBackPressed(); // or finish();
                        return true;
                    default:
                        return super.onOptionsItemSelected(item);
                }
            }

}
