package com.tugba.spring.lifecycle;

import com.tugba.spring.beans.MyPrototypeBean;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

import java.util.LinkedList;
import java.util.List;

public class PrototypeDestroyer implements BeanPostProcessor, BeanFactoryAware, DisposableBean {

    private BeanFactory beanFactory;
    private final List<Object> prototypeBeans = new LinkedList<>();

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.beanFactory = beanFactory;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (beanFactory instanceof ConfigurableBeanFactory) {
            if (((ConfigurableBeanFactory) beanFactory).isPrototype(beanName)) {
                prototypeBeans.add(bean);
                System.out.println("Prototip bean eklendi: " + beanName);
            }
        }
        return bean;
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Uygulama kapanıyor, prototip bean'ler yok ediliyor...");
        for (Object bean : prototypeBeans) {
            if (bean instanceof MyPrototypeBean) {
                ((MyPrototypeBean) bean).destroy();
            }
        }
        System.out.println("Tüm prototip bean'ler yok edildi.");
    }
}