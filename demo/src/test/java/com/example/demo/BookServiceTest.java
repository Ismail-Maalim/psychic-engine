package com.example.demo;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class BookServiceTest {
    private BookService bookService;

    @BeforeEach
    public void setup() {
        bookService = new BookService();
    }
    @Test
    public void testGetAllBooks_EmptyResult() {
        List<Book> result = bookService.getAllBooks();
        assertNull(result);
     //   assertEquals(0, result.size());//ayni mantik
       // assertNotNull(result);// the method must return null
    }
//    @Test
//    public void testAddBookRejectsNegativeId() {
//        Book b1 = new Book(-1L,"Kitap-1","Yazar-1");
//       // Book addedBook = bookService.addBook(b1);
//        Book b2 = new Book(-1L,"Kitap-1","Yazar-1");
//       assertNull(b1);
//
//
//    }

    @Test
    public void testGetAllBooks(){
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        Book b2 = new Book(2L,"Kitap-2","Yazar-2");
        Book b3 = new Book(3L,"Kitap-3","Yazar-3");
        Book b4 = new Book(4L,"Kitap-4","Yazar-4");
        Book b5 = new Book(5L,"Kitap-5","Yazar-5");
        bookService.addBook(b1);
        bookService.addBook(b2);
        bookService.addBook(b3);
        bookService.addBook(b4);
        bookService.addBook(b5);
        List<Book> book = bookService.getAllBooks();
//        Assertions.assertNotNull(book);
//        Assertions.assertEquals(5, book.size());
//        Assertions.assertEquals(b1.getId(), book.get(0).getId());
//        Assertions.assertEquals(b2.getId(), book.get(1).getId());
        assertNotNull(book);
        assertEquals(5,book.size());
        assertEquals(b1.getTitle(),book.get(0).getTitle());

       Book result2 =  bookService.getBookById(13L);
//        Assertions.assertNull(result2);
//        Assertions.assertSame(b2, bookService.getBookById(2L));
        assertNull(result2);
    }

    @Test
    public void testAddBook() {
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        Book addedBook = bookService.addBook(b1);
      //  Assertions.assertSame(b1, addedBook);
        assertNotNull(addedBook);
        assertTrue(addedBook.getId() > 0);
    }


    @Test
    public void testNullAddBook() {
        Book b1 =  new Book(-1L,"Kitap-1","Yazar-1");
        Book addedBook = bookService.addBook(b1);
        assertNull(addedBook);
        assertEquals(-1L, b1.getId());
        assertNull(bookService.getAllBooks());

    }
//    @Test
//    public void testNullAddBook() {
//        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
//        Book addedBook = bookService.addBook(b1);
//        Assertions.assertNull(addedBook);
//    }


    @Test
    public void testGetBookById() {
        Book book1 = new Book(1L,"Kitap-1","Yazar-1");
        Book book2 = new Book(22L,"Kitap-22","Yazar-22");
        Book book3 = new Book(3L,"Kitap-3","Yazar-3");
        bookService.addBook(book1);
        bookService.addBook(book2);
        bookService.addBook(book3);
        Book bookResult = bookService.getBookById(1L);
        Book bookResult2 = bookService.getBookById(22L);
        Book bookResult3 = bookService.getBookById(3L);
        assertNotNull(bookResult);
        assertEquals(book1.getId(), bookResult.getId());
        assertEquals(book2.getTitle(), bookResult2.getTitle());
        assertEquals(book3.getAuthor(), bookResult3.getAuthor());

        Book result = bookService.getBookById(2L);//if we request an id not added will pass or else fails
        assertNull(result);
    }


    @Test
    public void testDeleteBookById(){
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        Book b2 = new Book(2L,"Kitap-2","Yazar-2");
        Book b3 = new Book(3L,"Kitap-3","Yazar-3");
        Book b4 = new Book(4L,"Kitap-4","Yazar-4");
        Book b5 = new Book(5L,"Kitap-5","Yazar-5");
        bookService.addBook(b1);
        bookService.addBook(b2);
        bookService.addBook(b3);
        bookService.addBook(b4);
        bookService.addBook(b5);

        boolean  result = bookService.deleteBookById(1L);
        boolean result2 = bookService.deleteBookById(12L);
//        Assertions.assertTrue(result);
//        Assertions.assertTrue(result2);
//        Assertions.assertFalse(bookService.deleteBookById(13L));
        assertFalse(result);

        assertEquals(bookService.getBookById(3L).getTitle(), b3.getTitle());
        assertEquals(bookService.getBookById(2L).getTitle(), b2.getTitle());
        assertFalse(result2);

    }

    @Test
    public void testDeleteBookAndCheckRemainingBooks (){
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        Book b2 = new Book(2L,"Kitap-2","Yazar-2");
        Book b3 = new Book(3L,"Kitap-3","Yazar-3");
        bookService.addBook(b1);
        bookService.addBook(b2);
        bookService.addBook(b3);

        boolean silme = bookService.deleteBookById(2L);
        assertTrue(silme);
        assertNull(bookService.getBookById(2L));

     //   assertEquals(2, bookService.getAllBooks().size());

        assertEquals(b1, bookService.getBookById(1L));// the same objwct passes but
        // this makes the value explicit
        assertEquals(bookService.getBookById(1L),b1);
        assertEquals(bookService.getBookById(3L),b3);
    }
}
