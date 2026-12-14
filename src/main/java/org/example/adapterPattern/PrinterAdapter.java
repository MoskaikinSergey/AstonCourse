package org.example.adapterPattern;

public class PrinterAdapter implements ModernPrinter{

    private LegacyPrinter legacyPrinter;

    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void printNew(String text) {
        System.out.println("Выполняем запрос для старого принтера в новом.");
        legacyPrinter.printOld(text);
    }
}
