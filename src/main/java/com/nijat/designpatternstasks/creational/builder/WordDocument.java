package com.nijat.designpatternstasks.creational.builder;

public class WordDocument extends Document {
    //header, body, footer, styles, page layout
    private final String header;
    private final String body;
    private final String footer;
    private final String styles;
    private final String pageLayout;

    private WordDocument(Builder builder) {
        super(builder.documentType);
        this.header = builder.header;
        this.body = builder.body;
        this.footer = builder.footer;
        this.styles = builder.styles;
        this.pageLayout = builder.pageLayout;
    }

    public static class Builder {
        private final DocumentType documentType = DocumentType.WORD;
        private String header = "Unnamed Document";
        private String body;
        private String footer;
        private String styles;
        private String pageLayout = "default";

        public Builder header(String header) {
            this.header = header;
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder footer(String footer) {
            this.footer = footer;
            return this;
        }

        public Builder styles(String styles) {
            this.styles = styles;
            return this;
        }

        public Builder pageLayout(String pageLayout) {
            this.pageLayout = pageLayout;
            return this;
        }

        public WordDocument build() {
            return new WordDocument(this);
        }
    }

    @Override
    public void display() {
        System.out.println(
                "Word with header: " + header
                        + ", body: " + body
                        + ", footer: " + footer
                        + ", styles: " + styles
                        + ", pageLayout: " + pageLayout
        );
    }
}
