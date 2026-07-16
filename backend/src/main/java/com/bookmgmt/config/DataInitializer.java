package com.bookmgmt.config;

import com.bookmgmt.entity.Book;
import com.bookmgmt.entity.User;
import com.bookmgmt.repository.BookRepository;
import com.bookmgmt.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public DataInitializer(UserRepository userRepository, BookRepository bookRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        initAdminUser();
        initSampleBooks();
    }

    private void initAdminUser() {
        if (userRepository.existsByUsername("admin")) {
            return;
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(encoder.encode("admin123"));
        admin.setRole("ADMIN");
        userRepository.save(admin);
        System.out.println(">>> 管理员账号已创建: admin / admin123");
    }

    private void initSampleBooks() {
        if (bookRepository.count() > 0) {
            return;
        }

        List<Book> books = Arrays.asList(
                createBook("Java编程思想", "Bruce Eckel", "978-7-111-21382-6",
                        "计算机", "机械工业出版社", LocalDate.of(2007, 6, 1),
                        "本书赢得了全球程序员的广泛赞誉，从Java的基础语法到高级特性都有深入讲解。"),
                createBook("深入理解Java虚拟机", "周志明", "978-7-111-34966-6",
                        "计算机", "机械工业出版社", LocalDate.of(2013, 9, 1),
                        "全面讲解JVM的工作原理、内存管理、类加载机制等核心内容。"),
                createBook("Spring实战", "Craig Walls", "978-7-115-42039-5",
                        "计算机", "人民邮电出版社", LocalDate.of(2016, 4, 1),
                        "全面介绍Spring框架的核心特性和实战技巧，是学习Spring的经典之作。"),
                createBook("活着", "余华", "978-7-5063-6543-7",
                        "文学", "作家出版社", LocalDate.of(1993, 6, 1),
                        "讲述了一个人历尽世间沧桑和磨难的一生，展现了中国式农民的生存意志。"),
                createBook("三体", "刘慈欣", "978-7-5366-9293-0",
                        "科幻", "重庆出版社", LocalDate.of(2008, 1, 1),
                        "中国科幻文学的里程碑之作，讲述了地球人类文明和三体文明的信息交流与生死搏杀。"),
                createBook("万历十五年", "黄仁宇", "978-7-101-00665-6",
                        "历史", "中华书局", LocalDate.of(1981, 1, 1),
                        "以1587年为切入点，展现了一个看似无所作为的年份背后深刻的历史变迁。"),
                createBook("人类简史", "Yuval Noah Harari", "978-7-5086-4735-6",
                        "历史", "中信出版社", LocalDate.of(2014, 11, 1),
                        "从认知革命到科学革命，讲述人类这个物种如何从动物界中脱颖而出。"),
                createBook("人月神话", "Frederick Brooks", "978-7-302-39592-5",
                        "计算机", "清华大学出版社", LocalDate.of(1975, 1, 1),
                        "软件工程领域的经典之作，深刻影响了软件开发管理的思想和实践。")
        );

        bookRepository.saveAll(books);
        System.out.println(">>> 已初始化 " + books.size() + " 本示例图书");
    }

    private Book createBook(String title, String author, String isbn,
                            String category, String publisher, LocalDate publishDate,
                            String description) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setCategory(category);
        book.setPublisher(publisher);
        book.setPublishDate(publishDate);
        book.setDescription(description);
        return book;
    }
}
