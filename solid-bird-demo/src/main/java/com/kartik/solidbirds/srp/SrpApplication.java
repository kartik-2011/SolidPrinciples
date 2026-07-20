package com.kartik.solidbirds.srp;

public class SrpApplication {

    public static void main(String[] args) {

        Bird sparrow = new Sparrow("Jack");
        Bird penguin = new Penguin("Pingu");

        BirdRepository birdRepository =
                new BirdRepository();

        BirdNotificationService notificationService =
                new BirdNotificationService();

        BirdShowService birdShowService =
                new BirdShowService();

        System.out.println("----- Bird Behaviour -----");

        sparrow.eat();
        penguin.eat();

        System.out.println();
        System.out.println("----- Repository Responsibility -----");

        birdRepository.delete(sparrow);
        birdRepository.save(penguin);

        System.out.println();
        System.out.println("----- Notification Responsibility -----");

        notificationService.sendRegistrationNotification(sparrow);
        notificationService.sendShowNotification(penguin);

        System.out.println();
        System.out.println("----- Show Responsibility -----");

        birdShowService.performShow(sparrow);
        birdShowService.performShow(penguin);
    }
}