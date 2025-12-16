# Smart Notes App

## Overview
The  is an Android application that allows users to create, edit, and manage study notes efficiently. 
It also ensures that user data is preserved across device rotations, configuration changes, app background/foreground transitions, and low-memory process terminations.

Key technologies used:
- **Java & XML** for Android development
- **Room Database** for data persistence
- **ViewModel + onSaveInstanceState** for state preservation
- **RecyclerView** for displaying notes in a scrollable, card-style layout

---

## Features Implemented
1. **Create Note** – Users can write and save new notes.
2. **Edit Note** – Users can edit any existing note by clicking the "Edit" button.
3. **Data Persistence** – All notes are saved permanently using Room Database.
4. **State Preservation** – Unsaved input is preserved during rotation using ViewModel and onSaveInstanceState.
5. **RecyclerView Display** – Notes are displayed in a clean, scrollable card-style list.

---

## Navigation Flow

1. Open the app → see the title and input section at the top.
2. Type a note into the input field.
3. Click **Save** to create a new note → the note appears in the RecyclerView below.
4. Click **Edit** on an existing note → the note content loads into the input field.
5. Modify the content → click **Save** to update the note.
6. Rotate the device or close the app → all notes persist and unsaved input is retained.

---

