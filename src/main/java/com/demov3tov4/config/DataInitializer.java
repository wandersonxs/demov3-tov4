package com.demov3tov4.config;

import com.demov3tov4.model.Book;
import com.demov3tov4.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(BookRepository bookRepository) {
        return (args) -> {

            Book book1 = new Book();
            book1.setTitle("O Alienista");
            book1.setAuthor("Machado de Assis");
            bookRepository.save(book1);

            Book book2 = new Book();
            book2.setTitle("1984");
            book2.setAuthor("George Orwell");
            bookRepository.save(book2);

        };
    }
}