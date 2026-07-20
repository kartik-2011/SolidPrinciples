package com.kartik.solidbirds.dip.bad;

public class EmailNotificationService {

    public void sendRegistrationNotification(Bird bird) {
        System.out.println(
                "Sending registration email for "
                        + bird.getName() + "."
        );
    }
}