package com.muratcelik.designpatterns.decorator;

public class IPhone implements Phone {

    @Override
    public String getName() {
        return "Iphone 17";
    }

    @Override
    public int cameraCount() {
        return 1;
    }

    @Override
    public double getPrice() {
        return 499.99;
    }
}
