package com.kartik.solidbirds.ocp.bad;

public class Eagle extends Bird {

    public Eagle(String name) {
        super(name);
    }

    public void fly() {
        System.out.println(
                getName() + " the eagle is gliding."
        );
    }
}