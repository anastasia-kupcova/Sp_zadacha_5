import java.util.concurrent.atomic.AtomicInteger;
/**
 * Класс Account представляет банковский аккаунт с потокобезопасными операциями.
 * Использует AtomicInteger для обеспечения атомарности операций с балансом.
 */
public class Account {
    /** Текущий баланс счета. Используется AtomicInteger для потокобезопасности */
    private AtomicInteger balance;
    /**
     * Конструктор создает новый аккаунт с указанным начальным балансом.
     *
     * @param initialBalance начальный баланс аккаунта
     */
    public Account(int initialBalance) {
        this.balance = new AtomicInteger(initialBalance);
    }
    /**
     * Пополняет баланс на указанную сумму.
     * Метод потокобезопасен и уведомляет все ожидающие потоки об изменении баланса.
     *
     * @param amount сумма для пополнения (должна быть положительной)
     */
    public void deposit(int amount) {
        if (amount > 0) {
            int newBalance = balance.addAndGet(amount);
            System.out.println(Thread.currentThread().getName() + " пополнил на " + amount + ". Баланс: " + newBalance);
        }
    }
    /**
     * Снимает указанную сумму со счета.
     * Метод потокобезопасен и использует compareAndSet для атомарного снятия.
     *
     * @param amount сумма для снятия (должна быть положительной)
     * @return true если снятие прошло успешно, false если недостаточно средств
     */
    public boolean withdraw(int amount) {
        if (amount <= 0) {
            return false;
        }
        while (true) {
            int currentBalance = balance.get();
            if (currentBalance < amount) {
                return false;
            }
            if (balance.compareAndSet(currentBalance, currentBalance - amount)) {
                System.out.println(Thread.currentThread().getName() + " снял " + amount + ". Баланс: " + balance.get());
                return true;
            }
        }
    }
    /**
     * Ожидает пока баланс достигнет указанной целевой суммы.
     *
     * @param targetAmount целевая сумма баланса
     */
    public void waitForBalance(int targetAmount) {
        System.out.println(Thread.currentThread().getName() + " ожидает баланс " + targetAmount + ". Текущий баланс: " + balance.get());
        while (balance.get() < targetAmount) {
            // Простое ожидание без блокировок
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(Thread.currentThread().getName() + ": Баланс достиг " + targetAmount + ". Можно снимать деньги.");
    }
    /**
     * Возвращает текущий баланс аккаунта.
     *
     * @return текущий баланс
     */
    public int getBalance() {
        return balance.get();
    }
}