package com.homepring.minispring.beans.factory.support;

import com.homepring.minispring.beans.factory.config.BeanDefinition;
import com.homepring.minispring.beans.factory.config.BeanDefinitionRegistry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SimpleBeanDefinitionRegistry implements BeanDefinitionRegistry {
    private final Map<String, BeanDefinition> beanDefinitions = new ConcurrentHashMap<>();

    @Override
    public void registerBeanDefinition(String beanName, BeanDefinition beanDefinition) {
        if (beanName == null || beanName.isBlank()) {
            throw new IllegalArgumentException("beanName must not be blank");
        }
        if (beanDefinition == null) {
            throw new IllegalArgumentException("beanDefinition must not be null");
        }
        beanDefinitions.put(beanName, beanDefinition);
    }

    @Override
    public BeanDefinition getBeanDefinition(String beanName) {
        BeanDefinition beanDefinition = beanDefinitions.get(beanName);
        if (beanDefinition == null) {
            throw new IllegalArgumentException("No bean definition found for name: " + beanName);
        }
        return beanDefinition;
    }

    @Override
    public boolean containsBeanDefinition(String beanName) {
        return beanDefinitions.containsKey(beanName);
    }
}
