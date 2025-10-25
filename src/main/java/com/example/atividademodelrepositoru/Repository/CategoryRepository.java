package com.example.atividademodelrepositoru.Repository;

import com.example.atividademodelrepositoru.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository  extends JpaRepository<Category, Integer> {

    @Query("""
        SELECT c.name, COUNT(b.id) FROM Category c
        LEFT JOIN c.books b
        GROUP BY c.name
        ORDER BY COUNT(b.id) DESC
        
       """)
    List<Category[]> findByCategoryAndCount(String categoryName);
}
