package com.kartik.solidbirds.srp;

public class Sparrow extends Bird {

    public Sparrow(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(
                getName() + " the sparrow is flying."
        );
    }

    @Override
    public void swim() {
        throw new UnsupportedOperationException(
                "Sparrow cannot participate in the swimming show."
        );
    }
}