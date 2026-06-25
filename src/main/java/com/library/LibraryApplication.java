package com.library;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 图书管理系统启动类
 */
@SpringBootApplication
@MapperScan("com.library.mapper")
@EnableTransactionManagement
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
        System.out.println("====================================");
        System.out.println("  图书管理系统启动成功！");
        System.out.println("  访问地址：http://localhost:8080/library");
        System.out.println("====================================");
    }
}
