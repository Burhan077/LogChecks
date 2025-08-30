package com.example.library;
import java.util.*;
public class Library {
  List<Book> books = new ArrayList<>();
  public void addBook(Book b) { books.add(b); }
  public void listBooks() { for(Book b: books) System.out.println(b); }
}
