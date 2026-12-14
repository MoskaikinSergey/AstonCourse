package org.example.chainPattern;

public abstract class SupportHandler {
    private SupportHandler nextHandler;

    public SupportHandler setNext(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public void handle(String message) {
        if (canHandle(message)) {
            process(message);
        } else if (nextHandler != null) {
            nextHandler.handle(message);
        } else {
            System.out.println("Запрос: \"" +  message + "\" никто не может обработать.");
        }
    }

    public abstract boolean canHandle(String message);
    public abstract void process(String message);
}
