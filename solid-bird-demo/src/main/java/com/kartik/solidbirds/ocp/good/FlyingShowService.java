package com.kartik.solidbirds.ocp.good;

public class FlyingShowService {

    public void perform(Flyable participant) {

        System.out.println(
                "Starting the flying show."
        );

        participant.fly();
    }
}