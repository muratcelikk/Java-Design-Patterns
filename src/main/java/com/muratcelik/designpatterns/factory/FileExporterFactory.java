package com.muratcelik.designpatterns.factory;

public class FileExporterFactory {
    public static FileExporter getInstance(FileType filetype) {
        switch (filetype) {
            case PDF:
                return new PdfExporter();
            case EXCEL:
                return new ExcelExporter();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public enum FileType {
        PDF,
        EXCEL;
    }
}
