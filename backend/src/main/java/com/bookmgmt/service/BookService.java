package com.bookmgmt.service;

import com.bookmgmt.dto.BookDTO;
import com.bookmgmt.entity.Book;
import com.bookmgmt.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * 分页查询图书列表（支持关键字搜索）
     */
    public Page<Book> getBooks(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        if (keyword != null && !keyword.isBlank()) {
            return bookRepository.searchByKeyword(keyword.trim(), pageable);
        }
        return bookRepository.findAll(pageable);
    }

    /**
     * 根据 ID 查询单本图书
     */
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("图书不存在"));
    }

    /**
     * 新增图书
     */
    public Book createBook(BookDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setCategory(dto.getCategory());
        book.setPublisher(dto.getPublisher());
        book.setPublishDate(dto.getPublishDate());
        book.setDescription(dto.getDescription());
        return bookRepository.save(book);
    }

    /**
     * 更新图书
     */
    public Book updateBook(Long id, BookDTO dto) {
        Book book = getBookById(id);
        if (dto.getTitle() != null) book.setTitle(dto.getTitle());
        if (dto.getAuthor() != null) book.setAuthor(dto.getAuthor());
        if (dto.getIsbn() != null) book.setIsbn(dto.getIsbn());
        if (dto.getCategory() != null) book.setCategory(dto.getCategory());
        if (dto.getPublisher() != null) book.setPublisher(dto.getPublisher());
        if (dto.getPublishDate() != null) book.setPublishDate(dto.getPublishDate());
        if (dto.getDescription() != null) book.setDescription(dto.getDescription());
        return bookRepository.save(book);
    }

    /**
     * 删除图书
     */
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("图书不存在");
        }
        bookRepository.deleteById(id);
    }
}
