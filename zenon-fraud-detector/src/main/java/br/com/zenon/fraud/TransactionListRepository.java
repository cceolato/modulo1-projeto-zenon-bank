package br.com.zenon.fraud;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository{

    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    @Override
    public void save(Transaction transaction) {
        this.transactions.add(transaction);
    }

    @Override
    public Optional<Transaction> findByClientID (String clientID) {

        return transactions
                .stream()
                .filter(transaction -> transaction.orig().name().equals(clientID))
                .findFirst();
    }


}
