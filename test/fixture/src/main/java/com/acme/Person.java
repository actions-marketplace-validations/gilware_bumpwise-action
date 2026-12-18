package com.acme;

import com.google.common.base.Objects;

/** Calls Objects.toStringHelper, which Guava 21.0 removed: the self-test expects one broken place here. */
public class Person {
    private final String name;

    public Person(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return Objects.toStringHelper(this).add("name", name).toString();
    }
}
