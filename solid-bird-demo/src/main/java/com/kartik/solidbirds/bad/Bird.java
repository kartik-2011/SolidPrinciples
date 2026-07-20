package com.kartik.solidbirds.bad;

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

    public void saveToDatabase() {
        System.out.println(
                "Saving bird " + name + " to the database."
        );
    }

    public void sendShowNotification() {
        System.out.println(
                "Sending notification for " + name + "'s show."
        );
    }
}