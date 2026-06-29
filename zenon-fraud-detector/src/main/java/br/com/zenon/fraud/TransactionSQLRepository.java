package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository{

    @Override
    public void save(Transaction transaction) {
        String sql = """
                insert into zenon_frauds.transactions
                (step, `type` , amount, name_origin, old_balance_origin, new_balance_origin,
                name_recipient, old_balance_recipient, new_balance_recipient, is_fraud,
                is_flagged_fraud) VALUES
                (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
                """;
        try (Connection connection = ConnectorFactory.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, transaction.step());
            ps.setString(2, transaction.type().name());
            ps.setBigDecimal(3, transaction.amount());

            ps.setString(4, transaction.orig().name());
            ps.setBigDecimal(5, transaction.orig().oldBalance());
            ps.setBigDecimal(6, transaction.orig().newBalance());

            ps.setString(7, transaction.dest().name());
            ps.setBigDecimal(8, transaction.dest().oldBalance());
            ps.setBigDecimal(9, transaction.dest().newBalance());

            ps.setInt(10, transaction.isFraud() ? 1 : 0);
            ps.setInt(11, transaction.isFlaggedFraud() ? 1 : 0);

            ps.execute();
        } catch (SQLException e){
            throw new RuntimeException("Erro ao salvar nova transação", e);
        }
    }

    @Override
    public Optional<Transaction> findByClientID(String originName) {

        String sql = """
                
                SELECT id, step, `type`, amount, name_origin, old_balance_origin,
                new_balance_origin, name_recipient, old_balance_recipient, 
                new_balance_recipient, is_fraud, is_flagged_fraud
                FROM zenon_frauds.transactions
                WHERE name_origin = ?
                ORDER BY step
                LIMIT 1
                """;
        try {
            Connection connection = ConnectorFactory.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, originName);

            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    Transaction tr = mapResultSetToTransaction(rs);
                    return Optional.of(tr);
                } else {
                    IO.println("Transação não encontrada para Origin: " + originName);
                    return Optional.empty();
                }


            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private Transaction mapResultSetToTransaction(ResultSet rs) {
        try {
            int step = rs.getInt("step");
            TransactionType type = TransactionType.valueOf(rs.getString("type"));
            BigDecimal amount = rs.getBigDecimal("amount");

            String originName = rs.getString("name_origin");
            BigDecimal originOldBalance = rs.getBigDecimal("old_balance_origin");
            BigDecimal originNewBalance = rs.getBigDecimal("new_balance_origin");

            Customer origin = new Customer(originName, originOldBalance, originNewBalance);

            String destName = rs.getString("name_recipient");
            BigDecimal recipientOldBalance = rs.getBigDecimal("old_balance_recipient");
            BigDecimal recipientNewBalance = rs.getBigDecimal("new_balance_recipient");

            Customer recipient = new Customer(destName, recipientOldBalance, recipientNewBalance);

            boolean isFraud = rs.getInt("is_fraud") == 1;

            boolean isFlaggedFraud = rs.getInt("is_flagged_fraud") == 1;

            return new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

}
