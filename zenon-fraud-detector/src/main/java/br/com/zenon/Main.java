package br.com.zenon;

import br.com.zenon.fraud.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

     void main() {

         TransactionIngestor ti = new TransactionIngestor();
         List<Transaction> transactionList = ti.read("data/PS_20174392719_1491204439457_log.csv");
         IO.println(transactionList.size());

         TransactionRepository repository;

         //String clientID = "C1231006815";
         String clientID = "C1868032458";

         repository = new TransactionListRepository(transactionList);

         long inicio = System.nanoTime();
         repository.findByClientID(clientID)
                 .ifPresentOrElse(IO::println , () -> IO.println(("Transação não encontrada para o cliente " + clientID)));
         long fim = System.nanoTime();
         IO.println("Tempo decorrido List(ms) = " + (fim - inicio) / 1_000_000.0);

         repository = new TransactionMapRepository(transactionList);

         inicio = System.nanoTime();
         repository.findByClientID(clientID)
                 .ifPresentOrElse(IO::println , () -> IO.println(("Transação não encontrada para o cliente " + clientID)));
         fim = System.nanoTime();
         IO.println("Tempo decorrido Map(ms) = " + (fim - inicio) / 1_000_000.0);

    }



}
