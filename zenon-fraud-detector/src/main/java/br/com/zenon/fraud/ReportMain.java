package br.com.zenon.fraud;

import br.com.zenon.fraud.TransactionReport.Statistics;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {

    void main(String[] args){

        String language = (args.length > 0 ? args[0] : "pt");

        var locale = Locale.of(language);

        var integerFormatter = NumberFormat.getIntegerInstance(locale);

        var currencyFormatter = DecimalFormat.getCurrencyInstance(locale);
        currencyFormatter.setCurrency(Currency.getInstance("USD"));

        var resourceBundle = ResourceBundle.getBundle("report", locale);

        var transactionReport = new TransactionReport();
        Statistics s = transactionReport.generateReport("data/PS_20174392719_1491204439457_log.csv");

        String fmtTotalTransactions = integerFormatter.format(s.totalTransactions());
        String fmtTotalFrauds = integerFormatter.format(s.totalFrauds());
        String fmtTotalAmount = currencyFormatter.format(s.totalAmount());

        var msgTotalTransactions = resourceBundle.getString("label.total.transactions");
        var msgTotalFrauds = resourceBundle.getString("label.total.frauds");
        var msgTotalAmount = resourceBundle.getString("label.total.amount");

        IO.println("""
                %s: %s
                %s: %s
                %s: %s
                """.formatted(msgTotalTransactions, fmtTotalTransactions,
                msgTotalFrauds, fmtTotalFrauds,
                msgTotalAmount, fmtTotalAmount));
    }
}
