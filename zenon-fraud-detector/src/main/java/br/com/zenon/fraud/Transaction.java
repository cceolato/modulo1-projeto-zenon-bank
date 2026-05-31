package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record Transaction(int step, TransactionType type, BigDecimal amount, Customer orig, Customer dest, boolean isFraud,
                          boolean isFlaggedFraud) {

    public Transaction {

        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(amount, "type must not be null");


        if (step <= 0) throw new IllegalArgumentException("step must be greater than zero: " + step);
        if (amount.signum() < 0) throw new IllegalArgumentException("amount must be positive or zero: " + amount);
    }


    private int booleanToInt(boolean b) {
        return b ? 1 : 0;
    }

    @Override
    public String toString() {
        return "step: " + step + ", type: " + type + ", amount: " + amount + ", " + orig + ", " + dest +
                ", isFraud: " + booleanToInt(isFraud) + ", isFlaggedFraud: " + booleanToInt(isFlaggedFraud);
    }
}
