package com.kartik.solidbirds.dip.good;

public class SmsNotificationService
        implements NotificationService {

    @Override
    public void sendRegistrationNotification(Bird bird) {
        System.out.println(
                "Sending registration SMS for "
                        + bird.getName() + "."
        );
    }
}