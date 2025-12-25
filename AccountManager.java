/**
 * Главный класс для управления банковским аккаунтом.
 * Демонстрирует работу с многопоточностью: пополнение и снятие средств.
 */
public class AccountManager {
    /**
     * Главный метод приложения.
     * Создает аккаунт, запускает поток для пополнения и выполняет операции снятия.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Thread.currentThread().setName("Банк-Менеджер");
        Account account = new Account(100);
        System.out.println("=== Банковский аккаунт ===");
        System.out.println("Начальный баланс: " + account.getBalance());
        Thread depositThread = new Thread(new DepositTask(account), "Поток-пополнения");
        depositThread.start();
        try {
            account.waitForBalance(500);
            boolean success = account.withdraw(300);
            if (success) {
                System.out.println("Снятие 300 прошло успешно");
            } else {
                System.out.println("Не удалось снять 300");
            }
            account.waitForBalance(800);
            success = account.withdraw(400);
            if (success) {
                System.out.println("Снятие 400 прошло успешно");
            } else {
                System.out.println("Не удалось снять 400");
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            depositThread.join();
        } catch (InterruptedException e) {
            System.out.println("Ожидание потока было прервано");
        }
        System.out.println("Финальный баланс: " + account.getBalance());
    }
}