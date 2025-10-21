package com.muratcelik.designpatterns.singleton;

public class LazySingleton {

    private static LazySingleton lazySingleton;

    private LazySingleton() {
    }

    public static LazySingleton getLazySingleton() {
        if (lazySingleton == null)
            lazySingleton = new LazySingleton();
        return lazySingleton;
    }

    public void singletonMethod() {
        System.out.println("Lazy Singleton Method calisti.");
    }
}

//Nesne, gerçekten kullanıldığında oluşturulur.
//Thread-safe değildir.