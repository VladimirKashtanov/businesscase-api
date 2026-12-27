package org.vladimir.businesscaseapi.shared.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class AsyncConfig {

  @Bean
  public TransactionTemplate transactionTemplate(PlatformTransactionManager tManager) {
    return new TransactionTemplate(tManager);
  }

  @Bean(name = "virtualExecutor", destroyMethod = "shutdown")
  public ExecutorService virtualExecutor() {
    return Executors.newVirtualThreadPerTaskExecutor();
  }
}
