package com.example.labex7;

public class Book {
    public int id;
    public String title, author, genre;
    public int year;

    public Book(int id, String title, String author, String genre, int year){
        this.id=id; this.title=title; this.author=author; this.genre=genre; this.year=year;
    }
    public Book(String title, String author, String genre, int year){
        this(-1,title,author,genre,year);
    }
}
