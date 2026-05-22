package com.praveen.experiment.springexplore;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfig {

    @PostConstruct
    public void doPostConstruct(){
        System.out.println("--> life cyce begin");
    }

    @PreDestroy
    public void doPreDestroy(){
        System.out.println("--> life cyce end");
    }

}
