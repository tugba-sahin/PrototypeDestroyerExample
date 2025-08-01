package com.tugba.spring.config;

import com.tugba.spring.lifecycle.PrototypeDestroyer;
import com.tugba.spring.beans.MyPrototypeBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    public MyPrototypeBean myPrototypeBean() {
        return new MyPrototypeBean();
    }

    @Bean
    public PrototypeDestroyer prototypeDestroyer() {
        return new PrototypeDestroyer();
    }
}