package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.List;

public class DBMain {

    void main(){

        ConnectorFactory.getConnection();
        IO.println("Conexão com o DB criada! :)");

        var tr =  new TransactionSQLRepository();

        long startTimeSQL = System.nanoTime();

        var transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv");
        IO.println(transactions.size());

        transactions.forEach(tr::save);

        long endTimeSQL = System.nanoTime();

        IO.println("Tempo de inserção - SQL (ms): " + (endTimeSQL - startTimeSQL) / 1_000_000.00);

        tr.findByClientID("C1231006815").ifPresentOrElse(IO::println,
                () -> IO.println("Transação não encontrada para: C1231006815"));

    }

}
