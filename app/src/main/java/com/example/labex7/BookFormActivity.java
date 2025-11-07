package com.example.labex7;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookFormActivity extends AppCompatActivity {
    private DBHelper db;
    private EditText etTitle, etAuthor, etGenre, etYear;
    private Button btnSave, btnDelete;
    private Integer editingId = null;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_form);

        db = new DBHelper(this);
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etGenre = findViewById(R.id.etGenre);
        etYear = findViewById(R.id.etYear);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        if (getIntent().hasExtra("BOOK_ID")) {
            editingId = getIntent().getIntExtra("BOOK_ID", -1);
            if (editingId != -1) {
                setTitle("Edit Book");
                Book b = db.getBookById(editingId);
                if (b != null) {
                    etTitle.setText(b.title);
                    etAuthor.setText(b.author);
                    etGenre.setText(b.genre);
                    etYear.setText(String.valueOf(b.year));
                }
                btnDelete.setEnabled(true);
            }
        } else {
            setTitle("Add Book");
            btnDelete.setEnabled(false);
        }

        btnSave.setOnClickListener(v -> save());
        btnDelete.setOnClickListener(v -> {
            if (editingId != null) {
                db.deleteBook(editingId);
                Toast.makeText(this,"Book deleted.",Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void save(){
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String genre = etGenre.getText().toString().trim();
        String y = etYear.getText().toString().trim();

        if (TextUtils.isEmpty(title)||TextUtils.isEmpty(author)||TextUtils.isEmpty(genre)||TextUtils.isEmpty(y)){
            Toast.makeText(this,"Please fill all fields.",Toast.LENGTH_SHORT).show(); return;
        }
        int year;
        try { year = Integer.parseInt(y); }
        catch (NumberFormatException e){ Toast.makeText(this,"Year must be a number.",Toast.LENGTH_SHORT).show(); return; }

        if (editingId == null){
            long id = db.insertBook(new Book(title,author,genre,year));
            Toast.makeText(this, id!=-1?"Book added.":"Failed to add.", Toast.LENGTH_SHORT).show();
        }else{
            int rows = db.updateBook(new Book(editingId,title,author,genre,year));
            Toast.makeText(this, rows>0?"Book updated.":"Failed to update.", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
