package com.klu.library.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.library.model.Book;
import com.klu.library.repository.BookRepository;

@RestController
public class LibraryController {

	@Autowired
	BookRepository repo;

	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome to Online Library System";
	}

	@GetMapping("/count")
	public int count() {
		return 100;
	}

	@GetMapping("/price")
	public double price() {
		return 499.99;
	}

	@GetMapping("/books")
	public List<String> books() {
		return Arrays.asList("Java", "Spring Boot", "Python");
	}

	@GetMapping("/books/{id}")
	public String bookById(@PathVariable int id) {
		return "Book Details for ID: " + id;
	}

	@GetMapping("/search")
	public String search(@RequestParam String title) {
		return "Searching Book: " + title;
	}

	@GetMapping("/author/{name}")
	public String author(@PathVariable String name) {
		return "Books by Author: " + name;
	}

	@PostMapping("/addbook")
	public String addBook(@RequestBody Book book) {
		repo.save(book);
		return "Book Added Successfully";
	}

	@GetMapping("/viewbooks")
	public List<Book> viewBooks() {
		return repo.findAll();
	}
}