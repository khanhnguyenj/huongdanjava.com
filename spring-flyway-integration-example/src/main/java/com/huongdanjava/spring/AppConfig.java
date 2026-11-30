package com.huongdanjava.spring;

import javax.sql.DataSource;
import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class AppConfig {

  @Bean
  public DataSource dataSource() {
    return new DriverManagerDataSource(
        "jdbc:postgresql://localhost:5431/spring_flyway_example", "khanh", "123456");
  }

  @Bean(initMethod = "migrate")
  public Flyway flyway(DataSource dataSource) {
    return Flyway.configure()
        .dataSource(dataSource)
        .load();
  }
}
