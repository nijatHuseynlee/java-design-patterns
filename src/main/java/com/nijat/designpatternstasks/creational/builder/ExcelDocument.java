package com.nijat.designpatternstasks.creational.builder;

public class ExcelDocument extends Document{
    //sheets, rows, columns, formulas, formatting
    private final int sheets, rows, columns;
    private final String formulas, formatting;

    private ExcelDocument(Builder builder) {
        super(builder.documentType);
        this.sheets = builder.sheets;
        this.rows = builder.rows;
        this.columns = builder.columns;
        this.formulas = builder.formulas;
        this.formatting = builder.formatting;
    }

    public static class Builder {
        private final DocumentType documentType;
        private int sheets = 1, rows = 50, columns = 20;
        private String formulas = "None", formatting = "None";

        public Builder() {
            this.documentType = DocumentType.EXCEL;
        }

        public Builder sheets(int sheets) {
            this.sheets = sheets;
            return this;
        }

        public Builder rows(int rows) {
            this.rows = rows;
            return this;
        }

        public Builder columns(int columns) {
            this.columns = columns;
            return this;
        }

        public Builder formulas(String formulas) {
            this.formulas = formulas;
            return this;
        }

        public Builder formatting(String formatting) {
            this.formatting = formatting;
            return this;
        }

        public ExcelDocument build() {
            return new ExcelDocument(this);
        }
    }

    @Override
    public void display() {
        System.out.println(
                "Excel with sheets: " + sheets
                        + ", rows: " + rows
                        + ", columns: " + columns
                        + ", formulas: " + formulas
                        + ", formatting: " + formatting
        );
    }
}
