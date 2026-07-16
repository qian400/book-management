package com.bookmgmt.controller;

import com.bookmgmt.dto.ApiResponse;
import com.bookmgmt.dto.BookDTO;
import com.bookmgmt.entity.Book;
import com.bookmgmt.service.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * 图书列表（分页 + 搜索）
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> listBooks(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Book> bookPage = bookService.getBooks(keyword, page, size);

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("content", bookPage.getContent());
        data.put("totalElements", bookPage.getTotalElements());
        data.put("totalPages", bookPage.getTotalPages());
        data.put("number", bookPage.getNumber());
        data.put("size", bookPage.getSize());

        return ApiResponse.success(data);
    }

    /**
     * 图书详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Book> getBook(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ApiResponse.success(book);
    }

    /**
     * 新增图书（仅管理员）
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Book> createBook(@Valid @RequestBody BookDTO dto) {
        Book book = bookService.createBook(dto);
        return ApiResponse.success("添加成功", book);
    }

    /**
     * 更新图书（仅管理员）
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Book> updateBook(@PathVariable Long id, @RequestBody BookDTO dto) {
        Book book = bookService.updateBook(id, dto);
        return ApiResponse.success("更新成功", book);
    }

    /**
     * 删除图书（仅管理员）
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ApiResponse.success("删除成功", null);
    }
}
