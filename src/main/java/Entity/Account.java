package Entity;
import jakarta.persistence.*;// It is a pacakage that conatin

@Entity// Tells Hibernate-public class Account is a database table
//When app starts!Hiberanates read This annnotation and create account
//table in pgadmine automatically
@Table(name="account") // sets exact table in postgresql

public class Account {
    @Id //-The field is the primary key of account table
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    //Account 1 → id = 1  (auto)
    //Account 2 → id = 2  (auto)
    //Account 3 → id = 3  (auto)
    //You never set id manually — PostgreSQL does it
    private long id;
@Column(name="account_number",unique = true,nullable = false)
//unique=true-No two accounts can have same number
//nullable=false-Every account must have number
private String account_number;
    @Enumerated(EnumType.STRING)
    //
    @Column(name = "account_type")
    private AccountType accountType;
    // AccountType = SAVINGS or CURRENT
    // Stored as string in database

    @Column(name = "balance")
    private Double balance;
    // Current money in account

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}

// Enum for account type
enum AccountType {
    SAVINGS, CURRENT
}

