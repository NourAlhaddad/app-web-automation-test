package org.web.auto;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.web.auto.model.Account;
import org.web.auto.model.Transaction;
import org.web.auto.repository.AccountRepository;
import org.web.auto.repository.TransactionRepository;

import java.io.FileReader;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Component
public class DataLoader implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public DataLoader(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Load accounts from CSV first
        loadAccountsFromCSV();
        
        // Then load transactions (respects FK constraint)
        loadTransactionsFromCSV();
    }

    /**
     * Load accounts from accounts.csv file
     * CSV format: account_id, account_number, owner_name, account_type, balance, currency, status, created_at
     */
    private void loadAccountsFromCSV() throws Exception {
        String csvPath = new ClassPathResource("accounts.csv").getFile().getAbsolutePath();
        
        try (CSVReader reader = new CSVReaderBuilder(new FileReader(csvPath))
                .withSkipLines(1)  // Skip header row
                .build()) {
            
            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                try {
                    Account account = new Account(
                        nextLine[1],  // account_number
                        nextLine[2],  // owner_name
                        nextLine[3],  // account_type
                        new BigDecimal(nextLine[4]),  // balance
                        nextLine[5],  // currency
                        nextLine[6]   // status
                    );
                    
                    // Set created_at timestamp
                    if (nextLine.length > 7 && !nextLine[7].isEmpty()) {
                        account.setCreatedAt(LocalDateTime.parse(nextLine[7], DATE_FORMATTER));
                    }
                    
                    accountRepository.save(account);
                } catch (Exception e) {
                    System.err.println("Error loading account record: " + String.join(", ", nextLine));
                    e.printStackTrace();
                }
            }
        }
        
        System.out.println("✓ Accounts data loaded successfully from accounts.csv");
    }

    /**
     * Load transactions from transactions.csv file
     * CSV format: transaction_id, account_id, transaction_type, amount, description, transaction_date
     */
    private void loadTransactionsFromCSV() throws Exception {
        String csvPath = new ClassPathResource("transactions.csv").getFile().getAbsolutePath();
        
        try (CSVReader reader = new CSVReaderBuilder(new FileReader(csvPath))
                .withSkipLines(1)  // Skip header row
                .build()) {
            
            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                try {
                    Transaction transaction = new Transaction(
                        Integer.parseInt(nextLine[1]),  // account_id
                        nextLine[2],  // transaction_type
                        new BigDecimal(nextLine[3])  // amount
                    );
                    
                    // Set optional fields
                    if (nextLine.length > 4 && !nextLine[4].isEmpty()) {
                        transaction.setDescription(nextLine[4]);  // description
                    }
                    
                    if (nextLine.length > 5 && !nextLine[5].isEmpty()) {
                        transaction.setTransactionDate(LocalDateTime.parse(nextLine[5], DATE_FORMATTER));
                    }
                    
                    transactionRepository.save(transaction);
                } catch (Exception e) {
                    System.err.println("Error loading transaction record: " + String.join(", ", nextLine));
                    e.printStackTrace();
                }
            }
        }
        
        System.out.println("✓ Transactions data loaded successfully from transactions.csv");
    }
}

