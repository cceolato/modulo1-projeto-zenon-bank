package br.com.zenon.fraud;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository{

    private final Map<String, Transaction> transactionsByOrigName;

    public TransactionMapRepository(List<Transaction> list){
        Objects.requireNonNull(list);

        this.transactionsByOrigName =
                list.stream()
                        .collect(Collectors.toMap(
                                transaction -> transaction.orig().name(),
                                Function.identity()
                        ));
    }

    @Override
    public void save(Transaction transaction) {
        this.transactionsByOrigName.putIfAbsent(transaction.orig().name(), transaction);
    }

    @Override
    public Optional<Transaction> findByClientID(String clientID) {
        return Optional.ofNullable(transactionsByOrigName.get(clientID));
    }


}
