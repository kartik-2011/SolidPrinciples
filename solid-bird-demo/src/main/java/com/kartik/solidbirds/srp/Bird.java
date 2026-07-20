package com.kartik.solidbirds.srp;

public abstract class Bird {

    private final String name;

    public Bird(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public abstract void fly();

    public abstract void swim();
}