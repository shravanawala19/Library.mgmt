package com.library.repository;

import com.library.model.IssuedBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface IssuedBookRepository extends JpaRepository<IssuedBook, Long> {
    @Query("SELECT i FROM IssuedBook i JOIN FETCH i.book JOIN FETCH i.user")
    List<IssuedBook> findAllWithDetails();
}
