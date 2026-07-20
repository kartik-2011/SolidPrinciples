package com.kartik.solidbirds.lsp;

public class BirdNotificationService {

    public void sendRegistrationNotification(Bird bird) {
        System.out.println(
                "Registration notification sent for "
                        + bird.getName() + "."
        );
    }
}