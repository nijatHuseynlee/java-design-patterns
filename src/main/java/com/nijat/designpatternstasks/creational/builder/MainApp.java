package com.nijat.designpatternstasks.creational.builder;

public class MainApp {
    public static void main(String[] args) {
        //generate Pdf document
        Document pdfDocument = new PDFDocument.Builder("PDF header")
                .body("PDF body")
                .footer("PDF footer")
                .metadata("PDF metadata")
                .compressionEnabled(true)
                .build();

        pdfDocument.display();

        System.out.println();

        //generate Excel document
        Document excelDocument = new ExcelDocument.Builder()
                .sheets(2)
                .build();

        excelDocument.display();


        System.out.println();

        //generate Word document
        Document wordDocument = new WordDocument.Builder()
                .header("test word file")
                .body("new Letter")
                .build();

        wordDocument.display();

        System.out.println();

        //generate Text document
        Document textDocument = new TextDocument.Builder()
                .content("Text body")
                .build();

        textDocument.display();
    }
}
