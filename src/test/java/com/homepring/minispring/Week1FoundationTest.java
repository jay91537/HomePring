package com.homepring.minispring;

import com.homepring.minispring.beans.factory.config.BeanDefinition;
import com.homepring.minispring.beans.factory.support.DefaultSingletonBeanRegistry;
import com.homepring.minispring.beans.factory.support.SimpleBeanDefinitionRegistry;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Week1FoundationTest {

    @Test
    void registersAndFindsBeanDefinition() {
        SimpleBeanDefinitionRegistry registry = new SimpleBeanDefinitionRegistry();
        BeanDefinition beanDefinition = new BeanDefinition("sampleService", "com.homepring.SampleService");

        registry.registerBeanDefinition("sampleService", beanDefinition);

        assertTrue(registry.containsBeanDefinition("sampleService"));
        assertEquals(beanDefinition, registry.getBeanDefinition("sampleService"));
        assertTrue(registry.getBeanDefinition("sampleService").isSingleton());
    }

    @Test
    void registersAndFindsSingleton() {
        DefaultSingletonBeanRegistry registry = new DefaultSingletonBeanRegistry();
        Object singleton = new Object();

        registry.registerSingleton("sampleSingleton", singleton);

        assertSame(singleton, registry.getSingleton("sampleSingleton"));
    }
}
