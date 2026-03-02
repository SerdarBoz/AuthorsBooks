package be.ucll.HerhalingLes1.service;

import be.ucll.HerhalingLes1.entity.Author;
import be.ucll.HerhalingLes1.entity.Book;
import be.ucll.HerhalingLes1.entity.Chapter;
import be.ucll.HerhalingLes1.repository.AuthorRepository;
import be.ucll.HerhalingLes1.repository.BookRepository;
import be.ucll.HerhalingLes1.repository.ChapterRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final ChapterRepository chapterRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, ChapterRepository chapterRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.chapterRepository = chapterRepository;
        this.authorRepository = authorRepository;
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Transactional
    public Book addBookWithAuthors(Book book, Set<Long> authorIds) {
        Book savedBook = bookRepository.save(book);

        if(authorIds == null && authorIds.isEmpty()) {
            for(Long authorId : authorIds) {
                Author author = authorRepository.findById(authorId)
                        .orElseThrow(() -> new RuntimeException("Author not found " + authorId));
                savedBook.addAuthor(author);
            }
        }
        return savedBook;
    }

    public Chapter addChapterToBook(Long bookId, Chapter chapter) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found " + bookId));

        chapter.setBook(book);
        book.getChapters().add(chapter);

        return chapterRepository.save(chapter);
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found " + id));

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setPublicationDate(updatedBook.getPublicationDate());

        return bookRepository.save(existingBook);
    }

    @Transactional
    public Book findBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found " + id));

        book.getChapters().size();
        book.getAuthors().size();

        return book;
    }

    public List<Book> findAllBooks() {
        List<Book> books = bookRepository.findAll();

        for(Book book : books) {
            book.getAuthors().size();
            book.getChapters().size();
        }

        return books;
    }

    public void deleteBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found " + id));
        bookRepository.delete(book);
    }

}
