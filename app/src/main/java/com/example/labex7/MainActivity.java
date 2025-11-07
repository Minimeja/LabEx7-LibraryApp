package com.example.labex7;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private DBHelper db;
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private List<Book> books = new ArrayList<>();
    private final List<String> rows = new ArrayList<>();

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = new DBHelper(this);

        listView = findViewById(R.id.listBooks);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((p,v,pos,id)->{
            Book b = books.get(pos);
            Intent i = new Intent(this, BookFormActivity.class);
            i.putExtra("BOOK_ID", b.id);
            startActivity(i);
        });

        listView.setOnItemLongClickListener((p,v,pos,id)->{
            Book b = books.get(pos);
            new AlertDialog.Builder(this)
                    .setTitle("Delete Book")
                    .setMessage("Delete \""+b.title+"\"?")
                    .setPositiveButton("Delete",(d,w)->{ db.deleteBook(b.id); load(); })
                    .setNegativeButton("Cancel",null).show();
            return true;
        });

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> startActivity(new Intent(this, BookFormActivity.class)));
    }

    @Override protected void onResume() { super.onResume(); load(); }

    private void load(){
        books = db.getAllBooks();
        rows.clear();
        for (Book b: books) rows.add(b.title+" • "+b.author+" • "+b.genre+" • "+b.year);
        adapter.notifyDataSetChanged();
    }
}
