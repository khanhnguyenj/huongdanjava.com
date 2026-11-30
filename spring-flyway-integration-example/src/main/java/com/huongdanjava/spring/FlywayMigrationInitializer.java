package com.huongdanjava.spring;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class FlywayMigrationInitializer implements InitializingBean {

  private final Flyway flyway;

  public FlywayMigrationInitializer(Flyway flyway) {
    this.flyway = flyway;
  }

  @Override
  public void afterPropertiesSet() {
    flyway.migrate();
  }
}
