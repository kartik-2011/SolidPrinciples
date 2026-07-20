package com.kartik.solidbirds.lsp;

public class LspApplication {

    public static void main(String[] args) {

        Bird sparrow = new Sparrow("Jack");
        Bird penguin = new Penguin("Pingu");

        BirdRepository birdRepository =
                new BirdRepository();

        BirdNotificationService notificationService =
                new BirdNotificationService();

        BirdShowService birdShowService =
                new BirdShowService();

        System.out.println(
                "----- Safe Parent Substitution -----"
        );

        birdShowService.feedBird(sparrow);
        birdShowService.feedBird(penguin);

        System.out.println();
        System.out.println(
                "----- Repository -----"
        );

        birdRepository.save(sparrow);
        birdRepository.save(penguin);

        System.out.println();
        System.out.println(
                "----- Notifications -----"
        );

        notificationService
                .sendRegistrationNotification(sparrow);

        notificationService
                .sendRegistrationNotification(penguin);

        System.out.println();
        System.out.println(
                "----- Child-Specific Behaviour -----"
        );

        birdShowService.performSpecialShow(sparrow);
        birdShowService.performSpecialShow(penguin);
    }
}