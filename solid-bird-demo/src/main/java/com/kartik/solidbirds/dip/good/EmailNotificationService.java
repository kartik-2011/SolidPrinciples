package com.kartik.solidbirds.dip.good;

public class EmailNotificationService
        implements NotificationService {

    @Override
    public void sendRegistrationNotification(Bird bird) {
        System.out.println(
                "Sending registration email for "
                        + bird.getName() + "."
        );
    }
}
