package com.kartik.solidbirds.srp;

public class BirdNotificationService {

    public void sendShowNotification(Bird bird) {
        System.out.println(
                "Sending show notification for "
                        + bird.getName() + "."
        );
    }

    public void sendRegistrationNotification(Bird bird) {
        System.out.println(
                "Sending registration notification for "
                        + bird.getName() + "."
        );
    }
}