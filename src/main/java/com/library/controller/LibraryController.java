package com.library.controller;

import com.library.model.Book;
import com.library.model.IssuedBook;
import com.library.model.User;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow frontend to call APIs
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        User user = libraryService.login(username, password);
        if (user != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("user", user);
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
    }

    // Dummy endpoint for creating a user (e.g. initial setup)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        return ResponseEntity.ok(libraryService.registerUser(user));
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return ResponseEntity.ok(libraryService.addBook(book));
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getBooks(@RequestParam(required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            return ResponseEntity.ok(libraryService.searchBooks(search));
        }
        return ResponseEntity.ok(libraryService.getAllBooks());
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        return ResponseEntity.ok(libraryService.updateBook(book));
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        libraryService.deleteBook(id);
        return ResponseEntity.ok(Map.of("message", "Book deleted successfully"));
    }

    @GetMapping("/issuedBooks")
    public ResponseEntity<List<IssuedBook>> getIssuedBooks() {
        return ResponseEntity.ok(libraryService.getAllIssuedBooks());
    }

    @PostMapping("/issueBook")
    public ResponseEntity<?> issueBook(@RequestBody Map<String, Long> payload) {
        Long bookId = payload.get("bookId");
        Long userId = payload.get("userId");
        try {
            IssuedBook issuedBook = libraryService.issueBook(bookId, userId);
            return ResponseEntity.ok(issuedBook);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/returnBook")
    public ResponseEntity<?> returnBook(@RequestBody Map<String, Long> payload) {
        Long issueId = payload.get("issueId");
        try {
            IssuedBook issuedBook = libraryService.returnBook(issueId);
            return ResponseEntity.ok(issuedBook);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}
