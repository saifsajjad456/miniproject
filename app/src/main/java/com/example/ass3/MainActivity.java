package com.example.ass3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText noteInput;
    Button saveBtn;
    RecyclerView notesRecycler;

    NoteDatabase database;
    NoteDao noteDao;
    NoteAdapter adapter;

    NoteViewModel viewModel;
    Note currentEditingNote = null; // To track which note is being edited

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteInput = findViewById(R.id.noteInput);
        saveBtn = findViewById(R.id.saveBtn);
        notesRecycler = findViewById(R.id.notesRecycler);

        viewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        noteInput.setText(viewModel.tempText);

        notesRecycler.setLayoutManager(new LinearLayoutManager(this));

        database = NoteDatabase.getInstance(this);
        noteDao = database.noteDao();

        saveBtn.setOnClickListener(v -> {
            String text = noteInput.getText().toString();
            if (text.isEmpty()) return;

            viewModel.tempText = text;

            if (currentEditingNote == null) {
                // Create new note
                Note note = new Note(text);
                noteDao.insert(note);
            } else {
                // Update existing note
                currentEditingNote.content = text;
                noteDao.update(currentEditingNote);
                currentEditingNote = null; // reset
            }

            noteInput.setText("");
            showNotes();
        });

        showNotes();
    }

    private void showNotes() {
        List<Note> notes = noteDao.getAllNotes();
        adapter = new NoteAdapter(notes, note -> {
            // Edit button clicked
            noteInput.setText(note.content);
            currentEditingNote = note;
        });
        notesRecycler.setAdapter(adapter);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("TEMP_NOTE", noteInput.getText().toString());
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        noteInput.setText(savedInstanceState.getString("TEMP_NOTE"));
    }
}
