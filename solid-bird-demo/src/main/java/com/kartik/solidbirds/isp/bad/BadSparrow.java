package com.kartik.solidbirds.isp.bad;

public class BadSparrow implements BirdAbilities {

    @Override
    public void fly() {
        System.out.println("Sparrow is flying.");
    }

    @Override
    public void swim() {
        throw new UnsupportedOperationException(
                "Sparrow does not support swimming."
        );
    }
}