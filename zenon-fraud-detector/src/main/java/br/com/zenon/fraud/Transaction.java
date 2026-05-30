package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(int step, Type type, BigDecimal amount, Customer orig, Customer dest, int isFraud,
                          int isFlaggedFraud) {

    public enum Type {ASH_IN, CASH_OUT, DEBIT, PAYMENT, TRANSFER}

    @Override
    public String toString() {
        return "step: " + step + ", type: " + type + ", amount: " + amount + ", " + orig + ", " + dest +
                ", isFraud: " + isFraud + ", isFlaggedFraud: " + isFlaggedFraud;
    }
}
