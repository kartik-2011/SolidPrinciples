package com.kartik.solidbirds.dip.good;

public class BirdRegistrationService {

    private final BirdRepository repository;
    private final NotificationService notificationService;

    public BirdRegistrationService(BirdRepository repository, NotificationService notificationService) {
        this.repository = repository;
        this.notificationService = notificationService;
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