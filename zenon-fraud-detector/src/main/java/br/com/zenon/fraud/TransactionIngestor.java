package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


public class TransactionIngestor {

    public List<Transaction> read(String fileName) {
        Path path = Paths.get(fileName);
        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream()
                    .skip(1)
                    .limit(1000)
                    .map(this::createTransaction)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler o arquivo:" + fileName, e);
        }

    }

    private Transaction createTransaction(String line){
        String[] chunks = line.split(",");
        int step = Integer.parseInt(chunks[0]);
        TransactionType type = TransactionType.valueOf(chunks[1]);
        BigDecimal amount = new BigDecimal(chunks[2]);
        String nameOrig =  chunks[3];
        BigDecimal oldBalanceOrig = new BigDecimal(chunks[4]);
        BigDecimal newBalanceOrig = new BigDecimal(chunks[5]);
        String nameDest = chunks[6];
        BigDecimal newAmountDest = new BigDecimal(chunks[7]);
        BigDecimal newBalanceDest = new BigDecimal(chunks[8]);
        boolean isFraud = "1".equals(chunks[9]);
        boolean isFlaggedFraud = "1".equals(chunks[10]);

        Customer orig = new Customer(nameOrig, oldBalanceOrig, newBalanceOrig);
        Customer dest = new Customer(nameDest, newAmountDest, newBalanceDest);

        return new Transaction(step, type, amount, orig, dest, isFraud, isFlaggedFraud);
    }

}
