package com.bookstore.BookStore.Entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private int price;

    @ManyToOne
    private Author author;

    @ManyToOne
    private Category category;


}
