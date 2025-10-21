package com.muratcelik.designpatterns.singleton;

public class StaticBlockSingleton {

    private static StaticBlockSingleton staticBlockSingleton; //static: değişkenin sınıfa ait olduğunu belirtir.

    private StaticBlockSingleton() {
    }

    static {
        try {
            staticBlockSingleton = new StaticBlockSingleton();
        } catch (Exception e) {
        }
    }

    public static StaticBlockSingleton getInstance() {
        return staticBlockSingleton;
    }

    public void singletonMethod() {
        System.out.println("Static Block Singleton Method calisti.");
    }
}

//Nesne, kullanılıp kullanılmayacağı belli olmadan  uygulama başlangıcında oluşturulur. Sınıf yüklendiği anda instance oluşurturulur. Eager Singleton gibi.