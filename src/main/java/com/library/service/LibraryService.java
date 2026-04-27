package com.library.service;

import com.library.model.Book;
import com.library.model.IssuedBook;
import com.library.model.User;
import com.library.repository.BookRepository;
import com.library.repository.IssuedBookRepository;
import com.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private IssuedBookRepository issuedBookRepository;

    public User login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt.get();
        }
        return null;
    }

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> searchBooks(String query) {
        return bookRepository.searchBooks(query);
    }

    public List<IssuedBook> getAllIssuedBooks() {
        return issuedBookRepository.findAllWithDetails();
    }

    public IssuedBook issueBook(Long bookId, Long userId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        Optional<User> userOpt = userRepository.findById(userId);

        if (bookOpt.isPresent() && userOpt.isPresent()) {
            Book book = bookOpt.get();
            if (book.getAvailable() > 0) {
                book.setAvailable(book.getAvailable() - 1);
                bookRepository.save(book);

                IssuedBook issuedBook = new IssuedBook();
                issuedBook.setBook(book);
                issuedBook.setUser(userOpt.get());
                issuedBook.setIssueDate(LocalDate.now());

                return issuedBookRepository.save(issuedBook);
            } else {
                throw new RuntimeException("Book not available (no copies left).");
            }
        }
        throw new RuntimeException("Book or User not found.");
    }

    public IssuedBook returnBook(Long issueId) {
        Optional<IssuedBook> issuedBookOpt = issuedBookRepository.findById(issueId);
        if (issuedBookOpt.isPresent()) {
            IssuedBook issuedBook = issuedBookOpt.get();
            if (issuedBook.getReturnDate() == null) {
                issuedBook.setReturnDate(LocalDate.now());
                issuedBookRepository.save(issuedBook);

                Book book = issuedBook.getBook();
                book.setAvailable(book.getAvailable() + 1);
                bookRepository.save(book);

                return issuedBook;
            } else {
                throw new RuntimeException("Book already returned.");
            }
        }
        throw new RuntimeException("Issue record not found.");
    }
}
