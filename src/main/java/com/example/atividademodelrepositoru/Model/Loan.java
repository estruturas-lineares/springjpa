package com.example.atividademodelrepositoru.Model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;


@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date dateLoan;
    private Date datePrevReturn;
    private Date dateReturned;

    @Enumerated(EnumType.STRING)
    private String status;
    public enum LoanStatus {
        ATIVO, DEVOLVIDO, ATRASADO
    }

    private double tax;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<LoanItem> loans;

}
