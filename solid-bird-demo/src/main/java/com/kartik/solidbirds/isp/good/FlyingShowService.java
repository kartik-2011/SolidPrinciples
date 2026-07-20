package com.kartik.solidbirds.isp.good;

public class FlyingShowService {

    public void perform(Flyable participant) {

        System.out.println(
                "Preparing a participant for the flying show."
        );

        participant.fly();
    }
}