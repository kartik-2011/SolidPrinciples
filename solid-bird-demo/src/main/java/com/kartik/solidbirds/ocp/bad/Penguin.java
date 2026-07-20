package com.kartik.solidbirds.ocp.bad;

public class Penguin extends Bird {

    public Penguin(String name) {
        super(name);
    }

    public void swim() {
        System.out.println(
                getName() + " the penguin is swimming."
        );
    }
}