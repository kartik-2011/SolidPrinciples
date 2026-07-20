package com.kartik.solidbirds.isp.bad;

public class BadIspApplication {

    public static void main(String[] args) {

        BirdAbilities sparrow = new BadSparrow();
        BirdAbilities penguin = new BadPenguin();

        System.out.println("----- Valid Operations -----");

        sparrow.fly();
        penguin.swim();

        System.out.println();
        System.out.println("----- Invalid Operations -----");

        try {
            sparrow.swim();
        } catch (UnsupportedOperationException exception) {
            System.out.println(
                    "Runtime problem: " + exception.getMessage()
            );
        }

        try {
            penguin.fly();
        } catch (UnsupportedOperationException exception) {
            System.out.println(
                    "Runtime problem: " + exception.getMessage()
            );
        }
    }
}