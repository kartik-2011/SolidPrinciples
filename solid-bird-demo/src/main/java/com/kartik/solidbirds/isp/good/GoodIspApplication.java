package com.kartik.solidbirds.isp.good;

import java.util.ArrayList;
import java.util.List;

public class GoodIspApplication {

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow("Jack");
        Penguin penguin = new Penguin("Pingu");
        Duck duck = new Duck("Donald");
        Drone drone = new Drone("Falcon-X");

        FlyingShowService flyingShowService =
                new FlyingShowService();

        SwimmingShowService swimmingShowService =
                new SwimmingShowService();

        System.out.println(
                "----- Normal Bird Behaviour -----"
        );

        sparrow.eat();
        penguin.eat();
        duck.eat();

        System.out.println();
        System.out.println(
                "----- Flying Show -----"
        );

        flyingShowService.perform(sparrow);
        flyingShowService.perform(duck);
        flyingShowService.perform(drone);

        System.out.println();
        System.out.println(
                "----- Swimming Show -----"
        );

        swimmingShowService.perform(penguin);
        swimmingShowService.perform(duck);

        System.out.println();
        System.out.println(
                "----- Flying Participants List -----"
        );

        List<Flyable> flyingParticipants =
                new ArrayList<>();

        flyingParticipants.add(sparrow);
        flyingParticipants.add(duck);
        flyingParticipants.add(drone);

        for (Flyable participant : flyingParticipants) {
            participant.fly();
        }

        System.out.println();
        System.out.println(
                "----- Swimming Participants List -----"
        );

        List<Swimmable> swimmingParticipants =
                new ArrayList<>();

        swimmingParticipants.add(penguin);
        swimmingParticipants.add(duck);

        for (Swimmable participant : swimmingParticipants) {
            participant.swim();
        }

        System.out.println();
        System.out.println(
                "----- Multiple Views of One Object -----"
        );

        Bird birdView = duck;
        Flyable flyingView = duck;
        Swimmable swimmingView = duck;

        birdView.eat();
        flyingView.fly();
        swimmingView.swim();
    }
}