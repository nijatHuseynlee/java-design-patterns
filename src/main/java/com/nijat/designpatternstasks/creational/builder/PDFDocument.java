package com.nijat.designpatternstasks.creational.builder;

public class PDFDocument extends Document
{
    private final String header;
    private final String body;
    private final String footer;
    private final String metadata;
    private final boolean compressionEnabled;

    private PDFDocument(Builder builder) {
        super(builder.documentType);
        this.header = builder.header;
        this.body = builder.body;
        this.footer = builder.footer;
        this.metadata = builder.metadata;
        this.compressionEnabled = builder.compressionEnabled;

    }

    @Override
    public void display() {
        System.out.println("PDF: " + header + " | " + body + " | " + footer + " | " + metadata + " | " + compressionEnabled);
    }

    public static class Builder {
        private final DocumentType documentType;
        private final String header;
        private String body;
        private String footer;
        private String metadata;
        private Boolean compressionEnabled = false;

        public Builder(String header) {
            this.documentType = DocumentType.PDF;
            this.header = header;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder footer(String footer) {
            this.footer = footer;
            return this;
        }

        public Builder metadata(String metadata) {
            this.metadata = metadata;
            return this;
        }

        public Builder compressionEnabled(Boolean compressionEnabled) {
            this.compressionEnabled = compressionEnabled;
            return this;
        }

        public PDFDocument build() {
            return new PDFDocument(this);
        }
    }
}
