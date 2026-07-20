package com.kartik.solidbirds.dip.good;

public class GoodDipApplication {

    public static void main(String[] args) {

        Bird bird = new Sparrow("Jack");

        BirdRepository repository =
                new MySqlBirdRepository();

        NotificationService notificationService =
                new EmailNotificationService();

        BirdRegistrationService registrationService =
                new BirdRegistrationService(
                        repository,
                        notificationService
                );

        registrationService.register(bird);
    }
}