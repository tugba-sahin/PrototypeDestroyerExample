package com.tugba.spring.beans;

import javax.annotation.PreDestroy;

public class MyPrototypeBean {

    public MyPrototypeBean() {
        System.out.println("MyPrototypeBean oluşturuldu.");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("MyPrototypeBean yok ediliyor.");
    }
}