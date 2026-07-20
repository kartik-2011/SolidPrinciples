package com.kartik.solidbirds.isp.good;

public class Duck extends Bird
        implements Flyable, Swimmable {

    public Duck(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(
                getName() + " the duck is flying."
        );
    }

    @Override
    public void swim() {
        System.out.println(
                getName() + " the duck is swimming."
        );
    }
}