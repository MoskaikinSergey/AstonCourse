package org.example.chainPattern;

public class TestChainPattern {
    public static void main(String[] args) {

        SupportHandler operator = new OperatorHandler();
        operator.setNext(new EngineerHandler())
                .setNext(new DirectorHandler());

        operator.handle("Забыл пароль, как войти?");
        operator.handle("Не работает принтер, выдаёт ошибку");
        operator.handle("Хочу возврат денег за заказ");
        operator.handle("А какой у вас график работы?");

    }
}
