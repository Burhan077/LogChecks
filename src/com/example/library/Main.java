package com.example.library;
public class Main {
  public static void main(String[] args) {
    Library lib = new Library();
    lib.addBook(new Book("1984", "Orwell"));
    lib.addBook(new Book("Brave New World", "Huxley"));
    lib.listBooks();
  }
}
