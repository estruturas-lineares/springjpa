package com.example.atividademodelrepositoru.Repository;

import com.example.atividademodelrepositoru.Model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByUserNameWhereStatusIsAtivo(String name);
    @Query("""
        SELECT e FROM Loan e 
        JOIN FETCH e.user 
        JOIN FETCH e.loans i
        JOIN FETCH i.book 
        WHERE e.datePrevReturn < :dataAtual AND e.status = 'ATIVO'
    """)
    List<Loan> findAtrasados(@Param("dateLoan") LocalDate dateLoan);
}
