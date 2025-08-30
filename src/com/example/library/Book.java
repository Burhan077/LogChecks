package com.example.library;
public class Book {
  String title; String author;
  public Book(String t, String a) { title=t; author=a; }
  public String toString() { return title + " by " + author; }
}
