package be.ucll.HerhalingLes1.controller;

import be.ucll.HerhalingLes1.dto.BookDTO;
import be.ucll.HerhalingLes1.entity.Book;
import be.ucll.HerhalingLes1.entity.Chapter;
import be.ucll.HerhalingLes1.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("book")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/basic")
    @ResponseStatus(HttpStatus.CREATED)
    public Book createBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book createBookWithAuthors(@RequestBody BookDTO bookDTO) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setPublicationDate(bookDTO.getPublicationDate());

        return bookService.addBookWithAuthors(book, bookDTO.getAuthorIds());
    }

    @PostMapping("/{id}/chapter")
    @ResponseStatus(HttpStatus.CREATED)
    public Chapter addChapterToBook(@PathVariable Long id, @RequestBody Chapter chapter) {
        return bookService.addChapterToBook(id, chapter);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.findAllBooks();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBookById(id);
    }
}
