package com.kartik.solidbirds.srp;

public class Penguin extends Bird {

    public Penguin(String name) {
        super(name);
    }

    @Override
    public void fly() {
        throw new UnsupportedOperationException(
                "Penguin cannot fly."
        );
    }

    @Override
    public void swim() {
        System.out.println(
                getName() + " the penguin is swimming."
        );
    }
}
