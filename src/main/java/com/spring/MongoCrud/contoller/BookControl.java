package com.spring.MongoCrud.contoller;

import com.spring.MongoCrud.model.Book;
import com.spring.MongoCrud.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookControl {
    @Autowired
    private BookRepository rpo;
    @PostMapping("/addBook")
    public String saveBook(@RequestBody Book book){
        rpo.save(book);
        return null;
    }
    @GetMapping("/findAllBooks")
    public List<Book> getBooks() {

        return rpo.findAll();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id){
        rpo.deleteById(id);
        return "Deleted successfully";
    }
}
