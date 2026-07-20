package com.kartik.solidbirds.ocp.bad;

public class BirdShowService {

    public void performShow(Bird bird) {

        if (bird instanceof Sparrow sparrow) {

            System.out.println(
                    "Preparing the sparrow flying show."
            );

            sparrow.fly();

        } else if (bird instanceof Penguin penguin) {

            System.out.println(
                    "Preparing the penguin swimming show."
            );

            penguin.swim();

        } else if (bird instanceof Eagle eagle) {

            System.out.println(
                    "Preparing the eagle flying show."
            );

            eagle.fly();

        } else {

            System.out.println(
                    "No show is configured for "
                            + bird.getName()
            );
        }
    }
}