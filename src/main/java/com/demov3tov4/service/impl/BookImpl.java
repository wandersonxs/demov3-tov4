package com.demov3tov4.service.impl;

import com.demov3tov4.model.Book;
import com.demov3tov4.repository.BookRepository;
import com.demov3tov4.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BookImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }
}
