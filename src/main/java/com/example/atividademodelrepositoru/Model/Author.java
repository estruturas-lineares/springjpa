package com.example.atividademodelrepositoru.Model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String description;
    private Date birthDate;
    private String nationality;
    private String biography;

    @ManyToMany(mappedBy = "authors")
    private List<Book> books;
}
