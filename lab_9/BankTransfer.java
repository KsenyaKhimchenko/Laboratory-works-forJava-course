
package lab_9;

import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

public class BankTransfer {

    static class Account {

        private final int id;
        private int balance;

        public Account(int id, int balance) {
            this.id = id;
            this.balance = balance;
        }

        public synchronized int getBalance() {
            return balance;
        }

        public void withdraw(int amount) {
            balance -= amount;
        }

        public void deposit(int amount) {
            balance += amount;
        }
    }

    static class Bank {

        public void transfer(Account from,
                             Account to,
                             int amount) {

            if (from == to || amount <= 0) {
                return;
            }

            Account first =
                    from.id < to.id ? from : to;

            Account second =
                    from.id < to.id ? to : from;

            synchronized (first) {

                synchronized (second) {

                    if (from.balance >= amount) {

                        from.withdraw(amount);
                        to.deposit(amount);
                    }
                }
            }
        }
    }

    public static long totalBalance(Account[] accounts) {

        long total = 0;

        for (Account account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

    public static void main(String[] args)
            throws InterruptedException {

        final int ACCOUNT_COUNT = 100;
        final int THREAD_COUNT = 2000;
        final int TRANSFERS_PER_THREAD = 100;

        Random random = new Random(42);
        Bank bank = new Bank();

        Account[] accounts = new Account[ACCOUNT_COUNT];

        // Створення банківських рахунків
        for (int i = 0; i < ACCOUNT_COUNT; i++) {

            accounts[i] = new Account(
                    i,
                    1000 + random.nextInt(9001)
            );
        }

        long before = totalBalance(accounts);

        System.out.println("=== BANK TRANSFER TEST ===");
        System.out.println("Accounts: " + ACCOUNT_COUNT);
        System.out.println("Threads: " + THREAD_COUNT);
        System.out.println("Balance before: " + before);

        Thread[] threads = new Thread[THREAD_COUNT];

        CountDownLatch start = new CountDownLatch(1);

        // Створення потоків
        for (int i = 0; i < THREAD_COUNT; i++) {

            threads[i] = Thread.startVirtualThread(() -> {

                try {

                    start.await();

                    ThreadLocalRandom rnd =
                            ThreadLocalRandom.current();

                    for (int j = 0;
                         j < TRANSFERS_PER_THREAD;
                         j++) {

                        Account from = accounts[
                                rnd.nextInt(ACCOUNT_COUNT)
                        ];

                        Account to = accounts[
                                rnd.nextInt(ACCOUNT_COUNT)
                        ];

                        int amount = rnd.nextInt(1, 501);

                        bank.transfer(from, to, amount);
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();
                }
            });
        }

        // Одночасний початок переказів
        start.countDown();

        // Очікування завершення всіх потоків
        for (Thread thread : threads) {
            thread.join();
        }

        long after = totalBalance(accounts);

        boolean nonNegative = true;

        for (Account account : accounts) {

            if (account.getBalance() < 0) {
                nonNegative = false;
                break;
            }
        }

        System.out.println("Balance after: " + after);

        System.out.println(
                "Transfer attempts: "
                + THREAD_COUNT * TRANSFERS_PER_THREAD
        );

        System.out.println(
                "No negative balances: " + nonNegative
        );

        System.out.println(
                "Test: "
                + (before == after && nonNegative
                ? "PASSED" : "FAILED")
        );
    }
}
