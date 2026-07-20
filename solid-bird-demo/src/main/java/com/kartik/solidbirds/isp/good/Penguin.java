package com.kartik.solidbirds.isp.good;

public class Penguin extends Bird implements Swimmable {

    public Penguin(String name) {
        super(name);
    }

    @Override
    public void swim() {
        System.out.println(
                getName() + " the penguin is swimming."
        );
    }
}