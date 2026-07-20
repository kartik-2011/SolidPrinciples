package com.kartik.solidbirds.ocp.bad;

public class BadOcpApplication {

    public static void main(String[] args) {

        Bird sparrow = new Sparrow("Jack");
        Bird penguin = new Penguin("Pingu");
        Bird eagle = new Eagle("Thor");

        BirdShowService showService =
                new BirdShowService();

        showService.performShow(sparrow);
        showService.performShow(penguin);
        showService.performShow(eagle);
    }
}