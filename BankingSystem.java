import java.util.Scanner;

class AccountNode {
    String accountHolder;
    int accountNumber;
    double balance;
    AccountNode next;
    AccountNode prev;

    AccountNode(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.next = null;
        this.prev = null;
    }
}

abstract class AbstractBankingSystem {
    abstract void createAccount(String name, int accNumber, double balance);
    abstract void closeAccount(int accNumber);
    abstract void viewAccounts();        // Forward
    abstract void viewAccountsBackward(); // Backward
    abstract void searchAccount(int accNumber); // Search by account number
}

class DoubleLinkedBankList extends AbstractBankingSystem {
    private AccountNode head;
    private AccountNode tail;

    public DoubleLinkedBankList() {
        head = tail = null;
    }

    @Override
    public void createAccount(String name, int accNumber, double balance) {
        AccountNode newNode = new AccountNode(name, accNumber, balance);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    @Override
    public void closeAccount(int accNumber) {
        AccountNode current = head;
        while (current != null) {
            if (current.accountNumber == accNumber) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }
                System.out.println("Account closed successfully.");
                return;
            }
            current = current.next;
        }
        System.out.println("Account not found.");
    }

    @Override
    public void viewAccounts() {
        AccountNode current = head;
        if (current == null) {
            System.out.println("No accounts to display.");
            return;
        }
        while (current != null) {
            System.out.println("Name: " + current.accountHolder +
                               ", Account No: " + current.accountNumber +
                               ", Balance: " + current.balance);
            current = current.next;
        }
    }

    @Override
    public void viewAccountsBackward() {
        AccountNode current = tail;
        if (current == null) {
            System.out.println("No accounts to display.");
            return;
        }
        while (current != null) {
            System.out.println("Name: " + current.accountHolder +
                               ", Account No: " + current.accountNumber +
                               ", Balance: " + current.balance);
            current = current.prev;
        }
    }

    @Override
    public void searchAccount(int accNumber) {
        AccountNode current = head;
        while (current != null) {
            if (current.accountNumber == accNumber) {
                System.out.println("Account Found: " + current.accountHolder +
                                   ", Account No: " + current.accountNumber +
                                   ", Balance: " + current.balance);
                return;
            }
            current = current.next;
        }
        System.out.println("Account not found.");
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AbstractBankingSystem bank = new DoubleLinkedBankList();
        int choice;

        do {
            System.out.println("\n==== Banking System Menu ====");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts (Forward)");
            System.out.println("3. View Accounts (Backward)");
            System.out.println("4. Close Account");
            System.out.println("5. Search Account");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter account number: ");
                    int accNum = sc.nextInt();
                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(name, accNum, balance);
                    System.out.println("Account created successfully!");
                    break;
                case 2:
                    System.out.println("Accounts (Forward):");
                    bank.viewAccounts();
                    break;
                case 3:
                    System.out.println("Accounts (Backward):");
                    bank.viewAccountsBackward();
                    break;
                case 4:
                    System.out.print("Enter account number to close: ");
                    int closeNum = sc.nextInt();
                    bank.closeAccount(closeNum);
                    break;
                case 5:
                    System.out.print("Enter account number to search: ");
                    int searchNum = sc.nextInt();
                    bank.searchAccount(searchNum);
                    break;
                case 6:
                    System.out.println("Exiting Banking System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
