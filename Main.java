public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Иван");
        BankAccount account2 = new BankAccount("Петр");

        System.out.println("Пополнение account1 на 1000: " + account1.deposit(1000));
        System.out.println("Баланс account1: " + account1.getBalance());

        System.out.println("Снятие 300 с account1: " + account1.withdraw(300));
        System.out.println("Баланс account1: " + account1.getBalance());

        System.out.println("Попытка снять 1000 с account1: " + account1.withdraw(1000));
        System.out.println("Баланс account1: " + account1.getBalance());

        System.out.println("Перевод 500 с account1 на account2: " + account1.transfer(account2, 500));

        System.out.println("Баланс account1: " + account1.getBalance());
        System.out.println("Баланс account2: " + account2.getBalance());
    }
}
