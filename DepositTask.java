import java.util.Random;
/**
 * Класс для выполнения задачи пополнения счета в отдельном потоке.
 */
class DepositTask implements Runnable {
    private Account account;
    private Random random;
    public DepositTask(Account account) {
        this.account = account;
        this.random = new Random();
    }
    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                int amount = random.nextInt(200) + 50;
                account.deposit(amount);
                Thread.sleep(random.nextInt(500) + 200);
            }
        } catch (InterruptedException e) {
            System.out.println("Поток пополнения был прерван");
        }
    }
}