package org.web.auto.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
@Schema(
        name = "Account",
        description = "Financial Account entity representing a customer's bank account"
)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique account identifier (auto-generated)", example = "1")
    private Integer accountId;

    @Column(unique = true, nullable = false)
    @Schema(description = "Unique account number", example = "ACC1001", required = true)
    private String accountNumber;

    @Column(nullable = false)
    @Schema(description = "Name of the account owner", example = "John Doe", required = true)
    private String ownerName;

    @Column(nullable = false)
    @Schema(
            description = "Type of account (SAVINGS, CHECKING, BUSINESS, JOINT, STUDENT, CREDIT, INVESTMENT, RETIREMENT, LOAN, FIXED_DEPOSIT)",
            example = "SAVINGS",
            required = true
    )
    private String accountType;

    @Column(nullable = false)
    @Schema(description = "Current account balance", example = "5000.00", required = true)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(nullable = false)
    @Schema(description = "Currency code (ISO 4217)", example = "USD", required = true)
    private String currency = "USD";

    @Column(nullable = false)
    @Schema(description = "Account status (ACTIVE, INACTIVE, FROZEN, SUSPENDED)", example = "ACTIVE", required = true)
    private String status = "ACTIVE";

    @Column(name = "created_at")
    @Schema(description = "Account creation timestamp", example = "2026-01-01T10:00:00")
    private LocalDateTime createdAt;

    // Constructors
    public Account() {}

    public Account(String accountNumber, String ownerName, String accountType, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.accountType = accountType;
        this.balance = balance;
        this.currency = "USD";
        this.status = "ACTIVE";
    }

    public Account(String accountNumber, String ownerName, String accountType, BigDecimal balance, String currency, String status) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.accountType = accountType;
        this.balance = balance;
        this.currency = currency;
        this.status = status;
    }

    // Getters and Setters
    public Integer getAccountId() { return accountId; }
    public void setAccountId(Integer accountId) { this.accountId = accountId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // Compatibility methods for old API
    public Integer getId() { return accountId; }
    public void setId(Integer id) { this.accountId = id; }

    public String getName() { return ownerName; }
    public void setName(String name) { this.ownerName = name; }

    public String getType() { return accountType; }
    public void setType(String type) { this.accountType = type; }
}
