package com.kartik.solidbirds.ocp.good;

public class Eagle extends Bird implements Flyable {

    public Eagle(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(
                getName() + " the eagle is gliding."
        );
    }
}