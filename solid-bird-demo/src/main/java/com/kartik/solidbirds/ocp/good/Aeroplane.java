package com.kartik.solidbirds.ocp.good;

public class Aeroplane implements Flyable {

    private final String flightNumber;

    public Aeroplane(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    @Override
    public void fly() {
        System.out.println(
                "Aeroplane " + flightNumber
                        + " is flying using engines."
        );
    }
}