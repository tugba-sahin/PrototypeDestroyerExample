package com.tugba.spring.lifecycle;

import com.tugba.spring.beans.MyPrototypeBean;
import com.tugba.spring.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {
        System.out.println("Spring Context başlatılıyor...");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Prototip bean'ler alınıyor...");
        MyPrototypeBean bean1 = context.getBean(MyPrototypeBean.class);
        MyPrototypeBean bean2 = context.getBean(MyPrototypeBean.class);

        System.out.println("Uygulama çalışıyor, prototip bean'ler bellekte...");

        System.out.println("Spring Context kapatılıyor...");
        context.close();
    }
}