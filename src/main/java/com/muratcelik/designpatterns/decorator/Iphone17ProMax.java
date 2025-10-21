package com.muratcelik.designpatterns.decorator;

public class Iphone17ProMax extends Iphone17Pro {

    public Iphone17ProMax(IPhone basicPhone) {
        super(basicPhone);
    }

    @Override
    public String getName() {
        return basicPhone.getName() + " Max";
    }

    @Override
    public int cameraCount() {
        return basicPhone.cameraCount() + 1;
    }

    @Override
    public double getPrice() {
        return basicPhone.getPrice() + 400;
    }

    public String extraMethod() {
        return "TİTANYUM";
    }
}
