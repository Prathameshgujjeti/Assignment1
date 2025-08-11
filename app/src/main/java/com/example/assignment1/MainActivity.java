package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nameInput, dobInput, emailInput;
    Button submitBtn;

    private AdapterView.OnItemClickListener Listener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.editName);
        dobInput = findViewById(R.id.editDOB);
        emailInput = findViewById(R.id.editEmail);
        submitBtn = findViewById(R.id.submitBtn);

        submitBtn.setOnClickListener(view -> {
            String name = nameInput.getText().toString();
            String dob = dobInput.getText().toString();
            String email = emailInput.getText().toString();

            Intent intent = new Intent(MainActivity.this, DisplayActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("dob", dob);
            intent.putExtra("email", email);
            startActivity(intent);
        });
    }
}
