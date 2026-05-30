package br.com.zenon;

import br.com.zenon.fraud.Customer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionType;

import java.math.BigDecimal;

public class Main {

     void main() {

        Customer orig1 = new Customer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"));
        Customer orig2 = new Customer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
        Customer dest1 = new Customer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0"));
        Customer dest2 = new Customer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));

        Transaction t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"), orig1, dest1, false,false);
        Transaction t2 = new Transaction(743, TransactionType.CASH_OUT, new BigDecimal("850002.52"), orig2, dest2, true,false);

        System.out.println(t1);
        System.out.println(t2);

    }



}
