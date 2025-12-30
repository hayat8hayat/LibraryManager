package com.job.ql_tp3.repository;

import com.job.ql_tp3.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    // Ajoutez des méthodes personnalisées si nécessaire
}
