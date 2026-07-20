package com.kartik.solidbirds.bad;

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
                "A sparrow cannot participate in the swimming show."
        );
    }
}