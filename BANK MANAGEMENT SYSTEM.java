import java.util.*;

class BankAccount {
    int accNo;
    String name;
    double balance;

    void setData(int a, String n, double b) {
        accNo = a;
        name = n;
        balance = b;
    }

    void display() {
        System.out.println(accNo + "\t" + name + "\t\t" + balance);
    }
}

class BankManagementSystem {

    static BankAccount[] accounts = new BankAccount[50];
    static int count = 0;

    // ✅ Create Account
    static void createAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        accounts[count] = new BankAccount();
        accounts[count].setData(acc, name, bal);
        count++;

        System.out.println("✅ Account Created Successfully!\n");
    }

    // ✅ Display Accounts
    static void displayAccounts() {
        if (count == 0) {
            System.out.println("❌ No Accounts Found\n");
            return;
        }

        System.out.println("\nAccNo\tName\t\tBalance");
        System.out.println("----------------------------------");
        for (int i = 0; i < count; i++) {
            accounts[i].display();
        }
        System.out.println();
    }

    // ✅ Search Account
    static void searchAccount(Scanner sc) {
        System.out.print("Enter Account Number to Search: ");
        int acc = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (accounts[i].accNo == acc) {
                System.out.println("\n✅ Account Found:");
                System.out.println("AccNo\tName\t\tBalance");
                accounts[i].display();
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("❌ Account Not Found\n");
    }

    // ✅ Deposit
    static void depositMoney(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        System.out.print("Enter Amount to Deposit: ");
        double amount = sc.nextDouble();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (accounts[i].accNo == acc) {
                accounts[i].balance += amount;
                System.out.println("✅ Money Deposited Successfully!");
                System.out.println("Updated Balance: " + accounts[i].balance + "\n");
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("❌ Account Not Found\n");
    }

    // ✅ Withdraw
    static void withdrawMoney(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        System.out.print("Enter Amount to Withdraw: ");
        double amount = sc.nextDouble();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (accounts[i].accNo == acc) {

                if (amount > accounts[i].balance) {
                    System.out.println("❌ Insufficient Balance\n");
                } else {
                    accounts[i].balance -= amount;
                    System.out.println("✅ Money Withdrawn Successfully!");
                    System.out.println("Updated Balance: " + accounts[i].balance + "\n");
                }

                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("❌ Account Not Found\n");
    }

    // ✅ Delete Account
    static void deleteAccount(Scanner sc) {
        System.out.print("Enter Account Number to Delete: ");
        int acc = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (accounts[i].accNo == acc) {

                for (int j = i; j < count - 1; j++) {
                    accounts[j] = accounts[j + 1];
                }

                count--;
                found = true;
                System.out.println("✅ Account Deleted Successfully!\n");
                break;
            }
        }

        if (!found)
            System.out.println("❌ Account Not Found\n");
    }

    // ✅ MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount(sc);
                    break;
                case 2:
                    displayAccounts();
                    break;
                case 3:
                    searchAccount(sc);
                    break;
                case 4:
                    depositMoney(sc);
                    break;
                case 5:
                    withdrawMoney(sc);
                    break;
                case 6:
                    deleteAccount(sc);
                    break;
                case 7:
                    System.out.println("✅ Program Exited");
                    break;
                default:
                    System.out.println("❌ Invalid Choice\n");
            }

        } while (choice != 7);

        sc.close();
    }
}
