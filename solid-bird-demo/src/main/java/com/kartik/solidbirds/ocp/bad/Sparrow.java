package com.kartik.solidbirds.ocp.bad;

public class Sparrow extends Bird {

    public Sparrow(String name) {
        super(name);
    }

    public void fly() {
        System.out.println(
                getName() + " the sparrow is flying."
        );
    }
}