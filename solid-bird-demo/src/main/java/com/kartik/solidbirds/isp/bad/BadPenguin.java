package com.kartik.solidbirds.isp.bad;

public class BadPenguin implements BirdAbilities {

    @Override
    public void fly() {
        throw new UnsupportedOperationException(
                "Penguin does not support flying."
        );
    }

    @Override
    public void swim() {
        System.out.println("Penguin is swimming.");
    }
}