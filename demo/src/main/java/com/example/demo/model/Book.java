package com.example.demo.model;

public class Book {
    private Long id;
     private String title;
     private String author;

    public Book(Long id, String title, String author) {
         this.id = id;
         this.title = title;
         this.author = author;
     }
    public Long getId() {return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
  //   public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    // --Commented out by Inspection (12/7/2026 7:56 PM):public void setAuthor(String author) { this.author = author; }
}
