package Exceptions;

import java.math.BigDecimal;

public class MinimumWithdrawalException extends RuntimeException {
    private final BigDecimal amount;
    private final BigDecimal minimoPermitido;

    public MinimumWithdrawalException(BigDecimal amount ,BigDecimal minimoPermitido) {
        super(String.format("El monto de : %s .Es insuficiente" +
                " para el minimo permitido de : %s", amount,minimoPermitido));

        this.amount = amount;
        this.minimoPermitido = minimoPermitido;
    }
}
