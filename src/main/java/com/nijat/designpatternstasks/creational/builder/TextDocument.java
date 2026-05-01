package com.nijat.designpatternstasks.creational.builder;

public class TextDocument extends Document {
    //content, encoding
    private final String content;
    private final String encoding;

    protected TextDocument(Builder builder) {
        super(builder.documentType);
        this.content = builder.content;
        this.encoding = builder.encoding;
    }

    public static class Builder {
        private final DocumentType documentType = DocumentType.TEXT;
        private String content;
        private String encoding = "UTF-8";

        public Builder content(String content) {
            this.content = content;
            return this;
        }

        public Builder encoding(String encoding) {
            this.encoding = encoding;
            return this;
        }

        public TextDocument build() {
            return new TextDocument(this);
        }
    }

    @Override
    public void display() {
        System.out.println(
                "Text with content: " + content
                        + ", encoding: " + encoding
        );
    }
}
