package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
//@NamedQuery(
//        name = "Book.getBooksOfAuthor",
//        query = "FROM Book WHERE author = :authorName"
//)
//
//@NamedQueries({
//        @NamedQuery(name = "allStudents", query = "FROM Book"),
//        @NamedQuery(name = "bookById", query = "FROM Book WHERE id = :std_id")
//})

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column
    private String category;

    // Getters and Setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                '}';
    }}
