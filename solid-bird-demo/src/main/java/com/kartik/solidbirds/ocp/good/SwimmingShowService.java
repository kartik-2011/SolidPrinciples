package com.kartik.solidbirds.ocp.good;

public class SwimmingShowService {

    public void perform(Swimmable participant) {

        System.out.println(
                "Starting the swimming show."
        );

        participant.swim();
    }
}