package object;

/**
 * ClassName: CustomerTest
 * Package: object
 * Description:
 *
 * @author ayp
 * @version 1.0
 * @since 2026/12/16 17:18
 */
public class CustomerTest {
    static void main(String[] args) {
        Customer jane =new Customer("Jane","Smith");
        Account janeAccount = jane.getAccount();
        janeAccount.setId(1000);
        janeAccount.setBalance(2000);
        janeAccount.setAnnualInterestRate(0.012);

        janeAccount.deposit(100);
        janeAccount.withdraw(960);
        janeAccount.withdraw(2000);

    }
}
