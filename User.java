
import java.util.Date;

public class User {
    private int id;
    private double balance;
    private Date createdAt;

    public User(int id,double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
        this.createdAt = new Date();
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    
}
