package com.kartik.solidbirds.isp.good;

public class Drone implements Flyable {

    private final String model;

    public Drone(String model) {
        this.model = model;
    }

    @Override
    public void fly() {
        System.out.println(
                model + " drone is flying using propellers."
        );
    }
}