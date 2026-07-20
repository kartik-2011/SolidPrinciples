package com.kartik.solidbirds.bad;

public class BirdShowService {

    public void performShow(Bird bird) {

        if (bird instanceof Sparrow) {
            System.out.println(
                    "Preparing a flying show for a sparrow."
            );

            Sparrow sparrow = (Sparrow) bird;
            sparrow.fly();

        } else if (bird instanceof Penguin) {
            System.out.println(
                    "Preparing a swimming show for a penguin."
            );

            Penguin penguin = (Penguin) bird;
            penguin.swim();

        } else {
            System.out.println(
                    "No show is available for this bird type."
            );
        }
    }
}