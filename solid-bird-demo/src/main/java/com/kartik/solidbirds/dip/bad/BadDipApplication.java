package com.kartik.solidbirds.dip.bad;

public class BadDipApplication {

    public static void main(String[] args) {

        Bird bird = new Sparrow("Jack");

        BirdRegistrationService registrationService =
                new BirdRegistrationService();

        registrationService.register(bird);
    }
}