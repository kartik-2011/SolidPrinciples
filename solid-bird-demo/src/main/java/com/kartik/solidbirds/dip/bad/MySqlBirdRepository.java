package com.kartik.solidbirds.dip.bad;

public class MySqlBirdRepository {

    public void save(Bird bird) {
        System.out.println(
                "Saving " + bird.getName()
                        + " in MySQL database."
        );
    }
}