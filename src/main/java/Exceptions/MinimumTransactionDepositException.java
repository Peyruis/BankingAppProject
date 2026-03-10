package Exceptions;

import java.math.BigDecimal;

public class MinimumTransactionDepositException extends RuntimeException {
    private final BigDecimal minimo_permitido;
    private final BigDecimal amount;


    public MinimumTransactionDepositException(BigDecimal amount, BigDecimal min) {
        super("Error , tu monto es " + amount + " es inferior al monto minimo permitido para transferir " +  min);
        this.amount = amount;
        this.minimo_permitido = min;
    }








}
