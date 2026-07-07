package Entity;
import jakarta.persistence.*;
import Entity.Account;

import java.time.LocalDateTime;

@Entity
@Table(name="Transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Column(name = "amount")
    private Double amount;
    @Column(name = "timestamp")
    private LocalDateTime timestamp;
    @Column(name = "description")
    private String description;
    @ManyToOne
    @JoinColumn(name = "account_id",nullable = false)
    private Account account;
    public Transaction()
    {}
    public Transaction(TransactionType type, Double amount,
                       String description, Account account) {
        this.type        = type;
        this.amount      = amount;
        this.description = description;
        this.account     = account;
        this.timestamp   = LocalDateTime.now();
        // timestamp set automatically to current time
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", type=" + type +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                ", description='" + description + '\'' +
                ", account=" + account +
                '}';
    }
}
enum TransactionType
{
    CREDIT,DEBIT,TRANSFER
}
