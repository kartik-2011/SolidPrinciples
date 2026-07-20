package com.kartik.solidbirds.ocp.good;

public class Sparrow extends Bird implements Flyable {

    public Sparrow(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(
                getName() + " the sparrow is flying."
        );
    }
}