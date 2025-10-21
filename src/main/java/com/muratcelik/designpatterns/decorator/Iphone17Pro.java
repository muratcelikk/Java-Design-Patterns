package com.muratcelik.designpatterns.decorator;

public class Iphone17Pro extends PhoneDecorator {

    public Iphone17Pro(IPhone basicPhone) {
        super(basicPhone);
    }

    @Override
    public String getName() {
        return basicPhone.getName() + " Pro ";
    }

    @Override
    public int cameraCount() {
        return basicPhone.cameraCount();
    }

    @Override
    public double getPrice() {
        return basicPhone.getPrice() + 100;
    }
}
