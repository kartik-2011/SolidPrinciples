package com.kartik.solidbirds.srp;

public class BirdShowService {

    public void performShow(Bird bird) {

        if (bird instanceof Sparrow sparrow) {

            System.out.println(
                    "Preparing a flying show for a sparrow."
            );

            sparrow.fly();

        } else if (bird instanceof Penguin penguin) {

            System.out.println(
                    "Preparing a swimming show for a penguin."
            );

            penguin.swim();

        } else {

            System.out.println(
                    "No show is available for this bird type."
            );
        }
    }
}
