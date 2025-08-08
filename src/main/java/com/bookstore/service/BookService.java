package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

	@Autowired
	private BookRepository bookRepository;

	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	public Optional<Book> getBookById(Long id) {
		return bookRepository.findById(id);
	}

	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}

	public Book updateBook(Long id, Book updatedBook) {
		Book existingBook = bookRepository.findById( id )
				.orElseThrow(() -> new ResourceNotFoundException("Book Not Found with id: " + id));

		if (updatedBook.getTitle() == null)
			updatedBook.setTitle(existingBook.getTitle());
		if (updatedBook.getAuthor() == null)
			updatedBook.setAuthor(existingBook.getAuthor());
		if (updatedBook.getPrice() == null)
			updatedBook.setPrice(existingBook.getPrice());
		if (updatedBook.getQuantity() == null)
			updatedBook.setQuantity(existingBook.getQuantity());

		return bookRepository.save(updatedBook);

	}

	public void deleteBook(Long id) {
		Book book = bookRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Book Not Found with id: " + id));
		bookRepository.delete(book);
	}

	public List<Book> getBooksByAuthor(String author) {
		return bookRepository.findByAuthor(author);
	}

	public List<Book> searchBooks(String title) {
		return bookRepository.findByTitleContainingIgnoreCase(title);
	}
}






















