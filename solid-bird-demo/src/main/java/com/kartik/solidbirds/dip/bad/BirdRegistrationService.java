package com.kartik.solidbirds.dip.bad;

public class BirdRegistrationService {

    private final MySqlBirdRepository repository;
    private final EmailNotificationService notificationService;

    public BirdRegistrationService() {
        this.repository = new MySqlBirdRepository();
        this.notificationService =
                new EmailNotificationService();
    }

    public void register(Bird bird) {

        System.out.println(
                "Starting registration for "
                        + bird.getName()
        );

        repository.save(bird);

        notificationService
                .sendRegistrationNotification(bird);

        System.out.println(
                "Registration completed for "
                        + bird.getName()
        );
    }
}