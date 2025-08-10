package com.spring.MongoCrud.repository;

import com.spring.MongoCrud.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<Book,Integer>{

}
