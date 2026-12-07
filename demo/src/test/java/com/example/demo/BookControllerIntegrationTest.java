package com.example.demo;
import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.test.context.*;
import org.springframework.boot.webmvc.test.autoconfigure.*;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.*;
import tools.jackson.databind.*;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

//@SuppressWarnings("ALL")
@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private BookService bookService;
    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void clearBooks() {
        List<Book> books = bookService.getAllBooks();
        if (books != null) {
            books.clear();
        }
    }

    @Test
    public void addBook_thenGetAllBooks() throws Exception {
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(b1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value(b1.getTitle()))
                .andExpect(jsonPath("$.author").value(b1.getAuthor()));

        mockMvc.perform(
                get("/api/books"))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.size()").value(1))
                        .andExpect(jsonPath("$[0].id").value(b1.getId()))
                        .andExpect(jsonPath("$[0].title").value(b1.getTitle()))
                        .andExpect(jsonPath("$[0].author").value(b1.getAuthor()));
    }

    @Test
    public void getBookById_Found() throws Exception {
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(b1)));
        mockMvc.perform(get("/api/books/{id}", b1.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(b1.getId()))
                .andExpect(jsonPath("$.title").value(b1.getTitle()))
                .andExpect(jsonPath("$.author").value(b1.getAuthor()));

    }
    @Test
    public void getBookById_NotFound() throws Exception {
        mockMvc.perform(get("/api/books/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }

    @Test
    public void deleteBookById_Found() throws Exception {
        Book b1 = new Book(1L,"Kitap-1","Yazar-1");
        bookService.addBook(b1);
        mockMvc.perform(delete("/api/books/{id}", b1.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string("Book Deleted Successfully"));
    }

    @Test
    public void deleteBookById_NotFound()  throws  Exception{
        mockMvc.perform(delete("/api/books/{id}", 999L))
                .andExpect(status().isOk())
                .andExpect(content().string("Book Not Found"));
    }

    @Test
    public void addBook_thenDeleteBook_thenGetBook() throws Exception {
        Book book = new Book(8L, "Tutunamayanlar", "Oğuz Atay");
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/books/{id}", book.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(book.getId()))
                .andExpect(jsonPath("$.title").value(book.getTitle()))
                .andExpect(jsonPath("$.author").value(book.getAuthor()));

        mockMvc.perform(delete("/api/books/{id}", book.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string("Book Deleted Successfully"));

        mockMvc.perform(get("/api/books/{id}", book.getId()))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }

    @Test
    public void addBook_InvalidId_ShouldReturnNullBody() throws Exception{
        // BookService.addBook(-1L) null döndürüyor, controller da body olarak null dönecek
        Book b1 = new Book(-5L,"Kitap-1","Yazar-1");
        mockMvc.perform(
                post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(b1)))
                .andExpect(content().string(""));
    }


    @Test
    public void addBook_thenDeleteBook_thenGetBook () throws Exception{
        String uri = "/api/books";
        Book b1 = new Book(1L,"Karanlik Oda Kurallari","Robin Roe2");
        mockMvc.perform(post(uri)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(b1)))
                .andExpect(status().is(200));

        mockMvc.perform(get(uri+"/{id}", b1.getId()))
                .andExpect(status().is(200))
                .andExpect(jsonPath("$.id").value(b1.getId()))
                .andExpect(jsonPath("$.title").value(b1.getTitle()))
                .andExpect(jsonPath("$.author").value(b1.getAuthor()));

        mockMvc.perform(delete(uri+"/{id}", b1.getId()))
                .andExpect(status().is(200))
                .andExpect(content().string("Book Deleted Successfully"));


        mockMvc.perform(get(uri+"/{id}", b1.getId()))
                .andExpect(status().is(404));
    }
}
