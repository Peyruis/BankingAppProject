package Exceptions;

import java.math.BigDecimal;

public class InsufficientDepositInitialException extends RuntimeException {

    private final BigDecimal amount;

    public InsufficientDepositInitialException(BigDecimal amount) {
        super(String.format("El monto: %s  . Es insuficiente para el minimo requerido para la cuenta",amount));
        this.amount  = amount;
    }

}
