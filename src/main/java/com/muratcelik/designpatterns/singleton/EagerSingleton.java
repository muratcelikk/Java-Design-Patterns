package com.muratcelik.designpatterns.singleton;

public class EagerSingleton {

    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }

    public void eagerSingletonMethod() {
        System.out.println("Eager Singleton Method calisti.");
    }
}

// Sınıf yüklendiği anda instance oluşturulur.
//Nesne, kullanılıp kullanılmayacağı belli olmadan  uygulama başlangıcında oluşturulur.
//Thread-safe'dir, Tekil.
