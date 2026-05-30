package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(int step, TransactionType type, BigDecimal amount, Customer orig, Customer dest, boolean isFraud,
                          boolean isFlaggedFraud) {



    public int booleanToInt(boolean b) {
        return b ? 1 : 0;
    }

    @Override
    public String toString() {
        return "step: " + step + ", type: " + type + ", amount: " + amount + ", " + orig + ", " + dest +
                ", isFraud: " + booleanToInt(isFraud) + ", isFlaggedFraud: " + booleanToInt(isFlaggedFraud);
    }
}
