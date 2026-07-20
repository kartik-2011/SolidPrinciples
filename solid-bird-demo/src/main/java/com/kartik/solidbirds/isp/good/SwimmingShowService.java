package com.kartik.solidbirds.isp.good;

public class SwimmingShowService {

    public void perform(Swimmable participant) {

        System.out.println(
                "Preparing a participant for the swimming show."
        );

        participant.swim();
    }
}