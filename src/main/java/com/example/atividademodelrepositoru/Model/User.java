package com.example.atividademodelrepositoru.Model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String email;
    private String password;
    private String cpf;
    private String phone;
    private Date signupDate;
    private String address;
    private Boolean active;

    @OneToMany(mappedBy = "books")
    private List<Loan> loans;
}
