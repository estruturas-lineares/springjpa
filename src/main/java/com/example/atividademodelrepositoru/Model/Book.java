package com.example.atividademodelrepositoru.Model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String isbn;
    private String title;
    private String publisher;
    private Integer publicationYear;
    private Integer totalPages;
    private Integer totalQuantity;
    private String quantityAvailable;

    @ManyToOne
    private Category category;

    @JoinTable(
            name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors;

}
