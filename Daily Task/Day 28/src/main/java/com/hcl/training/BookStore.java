package com.hcl.training;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class BookStore {
    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Book> findAll(String title, String author) {
        String titleFilter = title == null ? null : title.toLowerCase(Locale.ROOT);
        String authorFilter = author == null ? null : author.toLowerCase(Locale.ROOT);

        return books.values().stream()
                .filter(book -> titleFilter == null
                        || book.title().toLowerCase(Locale.ROOT).contains(titleFilter))
                .filter(book -> authorFilter == null
                        || book.author().toLowerCase(Locale.ROOT).contains(authorFilter))
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }

    public Optional<Book> findById(long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book create(BookRequest request) {
        long id = sequence.incrementAndGet();
        Book book = new Book(id, request.title(), request.author(), request.isbn());
        books.put(id, book);
        return book;
    }

    public Optional<Book> update(long id, BookRequest request) {
        if (!books.containsKey(id)) {
            return Optional.empty();
        }
        Book book = new Book(id, request.title(), request.author(), request.isbn());
        books.put(id, book);
        return Optional.of(book);
    }

    public boolean delete(long id) {
        return books.remove(id) != null;
    }
}
