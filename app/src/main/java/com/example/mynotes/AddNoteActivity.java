package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {
    private EditText editName, editDescription, editDate;
    private Spinner spinnerPriority;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        editName = findViewById(R.id.editName);
        editDescription = findViewById(R.id.editDescription);
        editDate = findViewById(R.id.editDate);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        buttonSave = findViewById(R.id.buttonSave);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Récupérer les valeurs
                String name = editName.getText().toString().trim();
                String description = editDescription.getText().toString().trim();
                String date = editDate.getText().toString().trim();
                String priority = spinnerPriority.getSelectedItem().toString();

                // Validation des champs
                if (name.isEmpty()) {
                    editName.setError("Le nom est obligatoire");
                    return;
                }

                if (description.isEmpty()) {
                    editDescription.setError("La description est obligatoire");
                    return;
                }

                if (date.isEmpty()) {
                    editDate.setError("La date est obligatoire");
                    return;
                }

                // Préparer le résultat
                Intent resultIntent = new Intent();
                resultIntent.putExtra("new_note_name", name);
                resultIntent.putExtra("new_note_description", description);
                resultIntent.putExtra("new_note_date", date);
                resultIntent.putExtra("new_note_priority", priority);

                // Définir le résultat et terminer
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}