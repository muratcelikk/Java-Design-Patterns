package com.muratcelik.designpatterns.singleton;

public class ThreadSafeSingleton {

    public static ThreadSafeSingleton threadSafeSingleton;

    private ThreadSafeSingleton() {
    }

    public static synchronized ThreadSafeSingleton getThreadSafeSingleton(){
        if(threadSafeSingleton == null)
            threadSafeSingleton = new ThreadSafeSingleton();
        return threadSafeSingleton;
    }

    public void singletonMethod() {
        System.out.println("ThreadSafe Singleton Method calisti.");
    }
}

//synchronized ile atomik (kesintisiz ve bölünmez) olur.