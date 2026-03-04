package com.homepring.minispring.beans.factory.config;

import java.util.Objects;

public final class BeanDefinition {
    public static final String SCOPE_SINGLETON = "singleton";
    public static final String SCOPE_PROTOTYPE = "prototype";

    private final String id;
    private final String className;
    private final String scope;

    public BeanDefinition(String id, String className) {
        this(id, className, SCOPE_SINGLETON);
    }

    public BeanDefinition(String id, String className, String scope) {
        this.id = requireText(id, "id");
        this.className = requireText(className, "className");
        this.scope = (scope == null || scope.isBlank()) ? SCOPE_SINGLETON : scope;
    }

    public String getId() {
        return id;
    }

    public String getClassName() {
        return className;
    }

    public String getScope() {
        return scope;
    }

    public boolean isSingleton() {
        return SCOPE_SINGLETON.equals(scope);
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BeanDefinition that)) {
            return false;
        }
        return id.equals(that.id) && className.equals(that.className) && scope.equals(that.scope);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, className, scope);
    }
}
