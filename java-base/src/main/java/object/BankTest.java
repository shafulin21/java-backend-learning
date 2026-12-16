package object;

public class BankTest {
    static void main() {
        Bank bank = new Bank(10);
        bank.addCustomer("Jane", "Smith");
        bank.getCustomer(0).setAccount(new Account(1, 3000, 0.12));
        bank.getCustomer(0).getAccount().deposit(100);
    }
}
