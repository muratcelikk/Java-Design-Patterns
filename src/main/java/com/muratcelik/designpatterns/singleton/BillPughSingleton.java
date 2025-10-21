package com.muratcelik.designpatterns.singleton;

public class BillPughSingleton {

    private BillPughSingleton() { //new ile sınıfa ait nesne oluşturulmamasını sağlar.
    }

    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;

    }

    private static class SingletonHelper { //inner class
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public void singletonMethod() {
        System.out.println("Bill Pugh Singleton Method calisti.");
    }
}
