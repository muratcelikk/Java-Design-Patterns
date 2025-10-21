package com.muratcelik.designpatterns.singleton;

import com.muratcelik.designpatterns.factory.PdfExporter;

public class Run {
    public static void main(String[] args) {

        EagerSingleton.getInstance().eagerSingletonMethod();

        StaticBlockSingleton.getInstance().singletonMethod();

        LazySingleton.getLazySingleton().singletonMethod();

        ThreadSafeSingleton.getThreadSafeSingleton().singletonMethod();

        BillPughSingleton.getInstance().singletonMethod();

    }
}
