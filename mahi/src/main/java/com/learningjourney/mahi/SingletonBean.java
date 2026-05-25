package com.learningjourney.mahi;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class SingletonBean {
    public SingletonBean() {
        System.out.println("Singleton bean constructor");
    }

    @PostConstruct
    public void start(){
        System.out.println("Singleton bean initialized");
    }

    @PreDestroy
    public void stop(){
        System.out.println("Singleton bean destroyed");
    }
}
