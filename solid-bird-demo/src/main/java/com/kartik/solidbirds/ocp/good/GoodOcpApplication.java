package com.kartik.solidbirds.ocp.good;

public class GoodOcpApplication {

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow("Jack");
        Penguin penguin = new Penguin("Pingu");
        Duck duck = new Duck("Donald");
        Eagle eagle = new Eagle("Thor");
        Aeroplane aeroplane =
                new Aeroplane("AI-202");

        FlyingShowService flyingShowService =
                new FlyingShowService();

        SwimmingShowService swimmingShowService =
                new SwimmingShowService();

        System.out.println("----- Flying Show -----");

        flyingShowService.perform(sparrow);
        flyingShowService.perform(duck);
        flyingShowService.perform(eagle);

        System.out.println();
        System.out.println("----- Swimming Show -----");

        swimmingShowService.perform(penguin);
        swimmingShowService.perform(duck);
        flyingShowService.perform(aeroplane);
    }
}