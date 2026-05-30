package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Customer(String name, BigDecimal oldBalance, BigDecimal newBalance) {

    @Override
    public String toString() {
        return "name: " + name + ", oldBalance: " + oldBalance + ", newBalance: " + newBalance;
    }
}
