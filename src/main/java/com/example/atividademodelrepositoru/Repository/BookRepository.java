package com.example.atividademodelrepositoru.Repository;

import com.example.atividademodelrepositoru.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    //Consultas automaticas
    List<Book> findByQuantityAvailableGreaterThanOrderByTitleAsc(Integer quantity);
    List<Book> findByCategoryName(String category);
    List<Book> findByAuthorNameOrderByPublicationYearAsc(String authorName);

}
