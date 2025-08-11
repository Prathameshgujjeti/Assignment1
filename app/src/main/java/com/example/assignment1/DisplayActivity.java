package com.example.assignment1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {
    TextView nameView, dobView, emailView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        nameView = findViewById(R.id.nameDisplay);
        dobView = findViewById(R.id.dobDisplay);
        emailView = findViewById(R.id.emailDisplay);

        String name = getIntent().getStringExtra("name");
        String dob = getIntent().getStringExtra("dob");
        String email = getIntent().getStringExtra("email");

        nameView.setText("Name: " + name);
        dobView.setText("DOB: " + dob);
        emailView.setText("Email: " + email);

        DatabaseHelper db = new DatabaseHelper(this);
        db.insertUser(name, dob, email);
    }
}
