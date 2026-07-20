package com.kartik.solidbirds.dip.good;

public class MySqlBirdRepository
        implements BirdRepository {

    @Override
    public void save(Bird bird) {
        System.out.println(
                "Saving " + bird.getName()
                        + " in MySQL database."
        );
    }
}