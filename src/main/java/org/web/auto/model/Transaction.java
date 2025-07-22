package org.web.auto.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Schema(
        name = "Transaction",
        description = "Financial transaction entity representing a deposit or withdrawal"
)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique transaction identifier (auto-generated)", example = "1")
    private Integer transactionId;

    @Column(nullable = false)
    @Schema(description = "Account ID this transaction belongs to", example = "1", required = true)
    private Integer accountId;

    @Column(nullable = false)
    @Schema(description = "Type of transaction (DEPOSIT or WITHDRAW)", example = "DEPOSIT", required = true)
    private String transactionType;

    @Column(nullable = false)
    @Schema(description = "Transaction amount", example = "1000.00", required = true)
    private BigDecimal amount;

    @Schema(description = "Transaction description", example = "ATM withdrawal")
    private String description;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    @Schema(description = "Transaction timestamp", example = "2026-01-02T12:00:00")
    private LocalDateTime transactionDate;

    // Constructors
    public Transaction() {
    }

    public Transaction(Integer accountId, String transactionType, BigDecimal amount) {
        this.accountId = accountId;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public Transaction(Integer accountId, String transactionType, BigDecimal amount, String description) {
        this.accountId = accountId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
    }

    public Transaction(Integer accountId, String transactionType, BigDecimal amount, String description, LocalDateTime transactionDate) {
        this.accountId = accountId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    // Getters and Setters
    public Integer getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }
}
