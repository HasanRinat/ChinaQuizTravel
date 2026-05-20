package com.china.quiz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChinaQuizApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChinaQuizApplication.class, args);
        System.out.println("🎉 Приложение 'Путешествие по Китаю' запущено!");
    }
}