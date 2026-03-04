package com.homepring.minispring.beans.factory.support;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DefaultSingletonBeanRegistry implements SingletonBeanRegistry {
    private final Map<String, Object> singletonObjects = new ConcurrentHashMap<>();

    @Override
    public void registerSingleton(String beanName, Object singletonObject) {
        if (beanName == null || beanName.isBlank()) {
            throw new IllegalArgumentException("beanName must not be blank");
        }
        if (singletonObject == null) {
            throw new IllegalArgumentException("singletonObject must not be null");
        }
        singletonObjects.put(beanName, singletonObject);
    }

    @Override
    public Object getSingleton(String beanName) {
        return singletonObjects.get(beanName);
    }
}
