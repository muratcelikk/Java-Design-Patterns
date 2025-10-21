package com.muratcelik.designpatterns.factory;

public class ExcelExporter implements FileExporter {
    @Override
    public String export(String content) {
        return "Excel -> " + content;
    }
}
