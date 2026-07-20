package com.kartik.solidbirds.bad;

public class BadDesignApplication {

    public static void main(String[] args) {

        Bird sparrow = new Sparrow("Jack");
        Bird penguin = new Penguin("Pingu");

        System.out.println("----- Common Bird Behaviour -----");

        sparrow.eat();
        penguin.eat();

        System.out.println();
        System.out.println("----- Database and Notification -----");

        sparrow.saveToDatabase();
        sparrow.sendShowNotification();

        System.out.println();
        System.out.println("----- Bird Show Service -----");

        BirdShowService birdShowService = new BirdShowService();

        birdShowService.performShow(sparrow);
        birdShowService.performShow(penguin);

        System.out.println();
        System.out.println("----- Invalid Parent Contract -----");

        try {
            penguin.fly();
        } catch (UnsupportedOperationException exception) {
            System.out.println(
                    "Runtime problem: " + exception.getMessage()
            );
        }

        try {
            sparrow.swim();
        } catch (UnsupportedOperationException exception) {
            System.out.println(
                    "Runtime problem: " + exception.getMessage()
            );
        }
    }
}