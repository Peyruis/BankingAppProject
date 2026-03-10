package Exceptions;

import java.math.BigDecimal;

public class InsufficientBalanceException extends RuntimeException {

    private final BigDecimal balance;
    private final BigDecimal amount;

    public InsufficientBalanceException(BigDecimal balance, BigDecimal amount) {
        super(String.format("Operación rechazada: Saldo insuficiente." +
                " Disponible: %s, Intentado: %s",balance,amount));

        this.balance = balance;
        this.amount = amount;
    }







}
