package com.example.labex7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "library.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_BOOKS = "books";
    public static final String COL_ID = "id";
    public static final String COL_TITLE = "title";
    public static final String COL_AUTHOR = "author";
    public static final String COL_GENRE = "genre";
    public static final String COL_YEAR = "year";

    public DBHelper(Context ctx) { super(ctx, DB_NAME, null, DB_VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_BOOKS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_TITLE + " TEXT," +
                COL_AUTHOR + " TEXT," +
                COL_GENRE + " TEXT," +
                COL_YEAR + " INTEGER)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS); onCreate(db);
    }

    public long insertBook(Book b){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TITLE,b.title); cv.put(COL_AUTHOR,b.author);
        cv.put(COL_GENRE,b.genre); cv.put(COL_YEAR,b.year);
        return db.insert(TABLE_BOOKS,null,cv);
    }
    public List<Book> getAllBooks(){
        List<Book> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_BOOKS,null,null,null,null,null,COL_TITLE+" ASC");
        if(c!=null){ while(c.moveToNext()){
            out.add(new Book(
                    c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_TITLE)),
                    c.getString(c.getColumnIndexOrThrow(COL_AUTHOR)),
                    c.getString(c.getColumnIndexOrThrow(COL_GENRE)),
                    c.getInt(c.getColumnIndexOrThrow(COL_YEAR))
            ));
        } c.close();}
        return out;
    }
    public Book getBookById(int id){
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_BOOKS,null,COL_ID+"=?",new String[]{String.valueOf(id)},null,null,null);
        Book b=null; if(c!=null){ if(c.moveToFirst()){
            b = new Book(
                    c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_TITLE)),
                    c.getString(c.getColumnIndexOrThrow(COL_AUTHOR)),
                    c.getString(c.getColumnIndexOrThrow(COL_GENRE)),
                    c.getInt(c.getColumnIndexOrThrow(COL_YEAR))
            ); }
            c.close();
        }
        return b;
    }
    public int updateBook(Book b){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TITLE,b.title); cv.put(COL_AUTHOR,b.author);
        cv.put(COL_GENRE,b.genre); cv.put(COL_YEAR,b.year);
        return db.update(TABLE_BOOKS,cv,COL_ID+"=?",new String[]{String.valueOf(b.id)});
    }
    public int deleteBook(int id){
        return getWritableDatabase().delete(TABLE_BOOKS,COL_ID+"=?",new String[]{String.valueOf(id)});
    }
}
