package com.kartik.solidbirds.lsp;

public class BirdRepository {

    public void save(Bird bird) {
        System.out.println(
                "Saving " + bird.getName()
                        + " to the database."
        );
    }

    public void delete(Bird bird) {
        System.out.println(
                "Deleting " + bird.getName()
                        + " from the database."
        );
    }
}
