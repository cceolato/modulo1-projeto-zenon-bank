package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    public long countFraudTransactions(List<Transaction> transactions) {
        return fraudTransactions(transactions).size();
    }

    public List<Transaction> fraudTransactions (List<Transaction> transactions) {
        return transactions.stream().filter(Transaction::isFraud).toList();
    }

    public List<BigDecimal> topFrauds(List<Transaction> transactions, int limit) {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(limit)
                .map(Transaction::amount)
                .toList();
    }

    public Map<String, BigDecimal> origCustomers(List<Transaction> transactions) {
        Map<String, BigDecimal> origTotalFraud = new HashMap<>();
        for(Transaction transaction : transactions) {
            origTotalFraud.merge(transaction.orig().name(), transaction.amount(), BigDecimal::add);
        }
        return origTotalFraud.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().
                        thenComparing(Map.Entry.comparingByKey()).reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public BigDecimal totalFraudAmount(List<Transaction> fraudTransactions) {
        return fraudTransactions.stream()
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> getFraudsType(List<Transaction> fraudTransactions) {
        Map<TransactionType, Long> fraudTypeCount = new HashMap<>();
        for (Transaction fraudTransaction : fraudTransactions) {
            fraudTypeCount.merge(fraudTransaction.type(), 1L, Long::sum);
        }
        return fraudTypeCount;
    }

}
