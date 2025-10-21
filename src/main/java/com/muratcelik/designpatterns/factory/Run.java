package com.muratcelik.designpatterns.factory;

public class Run {
    public static void main(String[] args) {
        String file = FileExporterFactory.getInstance(FileExporterFactory.FileType.EXCEL).export(" Test content..");
        System.out.println(file);
    }
}
