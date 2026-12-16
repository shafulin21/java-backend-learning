package object;

/**
 * ClassName: Accunt
 * Package: object
 * Description: 存取钱联系账户
 *
 * @author ayp
 * @version 1.0
 * @since 2026/12/16 11:52
 */
public class Account {
    private int id;
    private double balance;
    private double annualInterestRate;

    public Account() {}

    public Account(int id, double balance, double annualInterestRate) {
        this.id = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setBalance(double balance) {
        this.balance = balance;
        IO.println("账户余额设置为：" + balance);
    }
    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    /**
     * 取钱
     * @param amount 账户余额
     */
    public void withdraw(double amount) {
        if(this.balance >= amount) {
            this.balance -= amount;
            IO.println("成功取钱： " + amount +", 当前余额为："+this.balance);
        }else  {
         IO.println("余额不足!");
        }
    }

    /**
     *  存钱
     * @param amount  账户余额
     */
    public void deposit(double amount) {
        this.balance += amount;
        IO.println("成功存钱："+amount+", 当前余额为："+this.balance);
    }
}
