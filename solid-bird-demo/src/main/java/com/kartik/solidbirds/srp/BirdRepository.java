package com.kartik.solidbirds.srp;

public class BirdRepository {

    public void save(Bird bird) {
        System.out.println(
                "Saving bird " + bird.getName()
                        + " to the database."
        );
    }

    public Bird findByName(String name) {
        System.out.println(
                "Searching database for bird: " + name
        );

        return null;
    }

    public void delete(Bird bird) {
        System.out.println(
                "Deleting bird " + bird.getName()
                        + " from the database."
        );
    }
}