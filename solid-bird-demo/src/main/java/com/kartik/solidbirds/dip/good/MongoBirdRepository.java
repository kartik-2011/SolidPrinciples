package com.kartik.solidbirds.dip.good;

public class MongoBirdRepository
        implements BirdRepository {

    @Override
    public void save(Bird bird) {
        System.out.println(
                "Saving " + bird.getName()
                        + " in MongoDB."
        );
    }
}