package br.com.zenon;

import br.com.zenon.fraud.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

     void main() {
//
//        Customer orig1 = new Customer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"));
//        Customer orig2 = new Customer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
//        Customer dest1 = new Customer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0"));
//        Customer dest2 = new Customer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));
//
//        Transaction t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"), orig1, dest1, false,false);
//        Transaction t2 = new Transaction(743, TransactionType.CASH_OUT, new BigDecimal("850002.52"), orig2, dest2, true,false);
//
//        IO.println(t1);
//        IO.println(t2);

         TransactionIngestor ti = new TransactionIngestor();
         List<Transaction> transactionList = ti.read("data/PS_20174392719_1491204439457_log.csv");
         IO.println(transactionList.size());

         FraudAnalyzer fa = new FraudAnalyzer();

         List<Transaction> transactions =  transactionList.stream()
                 .limit(50000)
                 .toList();

         IO.println("1. Total de Fraudes: " + fa.countFraudTransactions(transactions));

         IO.println("Top 3 Fraudes de Maior Valor: ");

         List<Transaction> fraudTransactions = fa.fraudTransactions(transactions);

         for (BigDecimal topFraud : fa.topFrauds(fraudTransactions, 3)) {
             IO.println(topFraud.toPlainString());
         }

         IO.println("3. Clientes Suspeitos: ");

         Map<String, BigDecimal> origCustomer = fa.origCustomers(fraudTransactions);

         origCustomer.keySet().stream().limit(5).forEach(IO::println);

         IO.println("4. Prejuízo Total: " + fa.totalFraudAmount(fraudTransactions));

         IO.println("5. Fraudes por Tipo: ");

         fa.getFraudsType(fraudTransactions).forEach((TransactionType type, Long sum) -> {
             IO.println(" - " + type + " : " + sum);
         });


//         List<Transaction> transactionBadList = ti.read("data/paysim_with_bad_data.txt");
//         IO.println(transactionBadList.size());
//
//         transactionBadList.forEach(IO::println);
    }



}
