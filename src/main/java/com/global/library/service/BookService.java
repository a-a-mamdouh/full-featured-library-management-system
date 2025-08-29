package com.global.library.service;

import com.global.library.entity.Book;
import com.global.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// طبقة منطق الأعمال
@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // إضافة كتاب جديد
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // الحصول على جميع الكتب
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // الحصول على كتاب بواسطة الـ ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // تعديل بيانات كتاب موجود
    public Book updateBook(Long id, Book updatedBook) {
        return bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                    book.setPublicationYear(updatedBook.getPublicationYear());
                    book.setAvailable(updatedBook.isAvailable());
                    return bookRepository.save(book);
                })
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
    }

    // حذف كتاب
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
