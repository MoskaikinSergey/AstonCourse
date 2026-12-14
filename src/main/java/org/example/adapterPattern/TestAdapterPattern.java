package org.example.adapterPattern;

public class TestAdapterPattern {

    public static void main(String[] args) {
        LegacyPrinter oldPrinter = new LegacyPrinter();

        ModernPrinter modernPrinter = new PrinterAdapter(oldPrinter);

        modernPrinter.printNew("Работа нового принтера");
    }
}
