package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView textDetailName, textDetailDate, textDetailPriority, textDetailDescription;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        textDetailName = findViewById(R.id.textDetailName);
        textDetailDate = findViewById(R.id.textDetailDate);
        textDetailPriority = findViewById(R.id.textDetailPriority);
        textDetailDescription = findViewById(R.id.textDetailDescription);
        buttonBack = findViewById(R.id.buttonBack);

        Intent intent = getIntent();
        String name = intent.getStringExtra("note_name");
        String date = intent.getStringExtra("note_date");
        String priority = intent.getStringExtra("note_priority");
        String description = intent.getStringExtra("note_description");

        textDetailName.setText(name);
        textDetailDate.setText(date);
        textDetailPriority.setText("Priorité : " + priority);
        textDetailDescription.setText(description);

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Retour à MainActivity
            }
        });
    }
}