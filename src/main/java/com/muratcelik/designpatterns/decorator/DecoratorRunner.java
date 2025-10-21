package com.muratcelik.designpatterns.decorator;

public class DecoratorRunner {

    public static void main(String[] args) {

        Phone phone = new IPhone();

        System.out.println("Name: " + phone.getName());
        System.out.println("Camera Count: " + phone.cameraCount());
        System.out.println("Price: " + phone.getPrice());

        System.out.println("*********************** ");


        Phone phone1 = new Iphone17Pro(new IPhone());

        System.out.println("Name: " + phone1.getName());
        System.out.println("Camera Count: " + phone1.cameraCount());
        System.out.println("Price: " + phone1.getPrice());

        System.out.println("*********************** ");

        Phone phone2 = new Iphone17ProMax(new IPhone());

        System.out.println("Name: " + phone2.getName());
        System.out.println("Camera Count: " + phone2.cameraCount());
        System.out.println("Price: " + phone2.getPrice());
    }
}
