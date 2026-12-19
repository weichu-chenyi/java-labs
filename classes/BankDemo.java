// 银行账户类：保存账户信息，实现存款、取款和查询操作。
class BankAccount {
    private double balance;      // 账户余额
    private double interestRate; // 利率，0.03 表示 3%

    // 查询当前余额。
    public double getBalance() {
        return balance;
    }

    // 将存款金额加入余额。
    public void deposit(double money) {
        balance += money;
    }

    // 余额充足时取款，否则给出提示。
    public void withdraw(double money) {
        if (money <= balance) {
            balance -= money;
        } else {
            System.out.println("余额不足");
        }
    }

    // 查询利率。
    public double getInterestRate() {
        return interestRate;
    }

    // 设置利率。
    public void setInterestRate(double rate) {
        interestRate = rate;
    }
}

// 主类：创建银行账户对象，并调用各方法。
public class BankDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setInterestRate(0.03);
        account.deposit(1000);
        System.out.println("存款后余额：" + account.getBalance());
        account.withdraw(200);
        System.out.println("取款后余额：" + account.getBalance());
        System.out.println("当前利率：" + account.getInterestRate());
    }
}
