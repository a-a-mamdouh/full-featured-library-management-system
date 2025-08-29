package com.global.library.repository;

import com.global.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// واجهة بسيطة تتعامل مع قاعدة البيانات
// Spring Data JPA توفر لك عمليات CRUD جاهزة
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
