package com.huongdanjava.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

  static void main(String[] args) {
    try (AnnotationConfigApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class)) {

      // Application starts here
    }
  }
}
