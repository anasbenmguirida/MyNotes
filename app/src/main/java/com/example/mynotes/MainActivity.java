package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final int ADD_NOTE_REQUEST = 1;
    private ListView listViewNotes;
    private Button buttonAdd;
    private ArrayList<Note> notesList = new ArrayList<>();
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewNotes = findViewById(R.id.listViewNotes);
        buttonAdd = findViewById(R.id.buttonAdd);

        // Exemple de données initiales
        notesList.add(new Note("Courses", "Acheter du lait et des œufs", "2025-12-01", "Haute"));
        notesList.add(new Note("Réunion", "Préparer la présentation projet", "2025-12-05", "Moyenne"));

        adapter = new NoteAdapter(this, notesList);
        listViewNotes.setAdapter(adapter);

        // Clic sur une note → Détails
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note note = notesList.get(position);
                Intent intent = new Intent(MainActivity.this, DetailsNoteActivity.class);
                intent.putExtra("note_name", note.getName());
                intent.putExtra("note_description", note.getDescription());
                intent.putExtra("note_date", note.getDate());
                intent.putExtra("note_priority", note.getPriority());
                startActivity(intent);
            }
        });

        // Bouton Ajouter → Formulaire avec attente de résultat
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
                startActivityForResult(intent, ADD_NOTE_REQUEST);
            }
        });
    }

    // Méthode pour recevoir le résultat d'AddNoteActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_NOTE_REQUEST && resultCode == RESULT_OK && data != null) {
            // Récupérer les données de la nouvelle note
            String name = data.getStringExtra("new_note_name");
            String description = data.getStringExtra("new_note_description");
            String date = data.getStringExtra("new_note_date");
            String priority = data.getStringExtra("new_note_priority");

            // Créer et ajouter la nouvelle note
            Note newNote = new Note(name, description, date, priority);
            notesList.add(newNote);

            // Notifier l'adaptateur du changement
            adapter.notifyDataSetChanged();
        }
    }
}