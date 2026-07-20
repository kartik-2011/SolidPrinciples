package com.kartik.solidbirds.lsp;

public class BirdShowService {

    public void feedBird(Bird bird) {
        System.out.println(
                "Preparing food for " + bird.getName()
        );

        bird.eat();
    }

    public void performSpecialShow(Bird bird) {

        if (bird instanceof Sparrow sparrow) {

            System.out.println(
                    "Starting the flying show."
            );

            sparrow.fly();

        } else if (bird instanceof Penguin penguin) {

            System.out.println(
                    "Starting the swimming show."
            );

            penguin.swim();

        } else {

            System.out.println(
                    "No special show registered."
            );
        }
    }
}