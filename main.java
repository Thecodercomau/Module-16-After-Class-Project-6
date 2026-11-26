import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Maximum capacity set to 5 accounts using arrays
        int maxAccounts = 5;
        int[] accountNumbers = new int[maxAccounts];
        String[] accountNames = new String[maxAccounts];
        double[] accountBalances = new double[maxAccounts];
        int[] accountPins = new int[maxAccounts]; // Security PIN array
        int totalAccounts = 0;

        int choice;
        
        do {
            System.out.println("\n========================================");
            System.out.println("   CODINGAL BANKING SERVICES (ADVANCED) ");
            System.out.println("========================================");
            System.out.println("1. Create Account");
            System.out.println("2. Update Account Name");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money Between Accounts");
            System.out.println("6. Check Balance");
            System.out.println("7. Delete Account");
            System.out.println("8. Display All Accounts");
            System.out.println("9. Exit");
            System.out.print("Enter your choice (1-9): ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1: // Create Account
                    if (totalAccounts < maxAccounts) {
                        System.out.print("Enter Account Number: ");
                        int accNo = scanner.nextInt();
                        scanner.nextLine();
                        
                        // Check if account number already exists
                        boolean exists = false;
                        for (int i = 0; i < totalAccounts; i++) {
                            if (accountNumbers[i] == accNo) {
                                exists = true;
                                break;
                            }
                        }
                        
                        if (exists) {
                            System.out.println("Error: Account number already exists!");
                        } else {
                            accountNumbers[totalAccounts] = accNo;
                            
                            System.out.print("Enter Account Holder Name: ");
                            accountNames[totalAccounts] = scanner.nextLine();
                            
                            System.out.print("Set a 4-digit Security PIN: ");
                            accountPins[totalAccounts] = scanner.nextInt();
                            
                            System.out.print("Enter Initial Deposit Amount: ");
                            accountBalances[totalAccounts] = scanner.nextDouble();
                            
                            totalAccounts++;
                            System.out.println("Account created successfully!");
                        }
                    } else {
                        System.out.println("Bank storage is full! Cannot create more accounts.");
                    }
                    break;

                case 2: // Update Account Name
                    System.out.print("Enter Account Number to update: ");
                    int updateAccNo = scanner.nextInt();
                    scanner.nextLine();
                    
                    boolean foundName = false;
                    for (int i = 0; i < totalAccounts; i++) {
                        if (accountNumbers[i] == updateAccNo) {
                            System.out.print("Enter Security PIN: ");
                            int pin = scanner.nextInt();
                            scanner.nextLine();
                            
                            if (accountPins[i] == pin) {
                                System.out.print("Enter New Name: ");
                                accountNames[i] = scanner.nextLine();
                                System.out.println("Account name updated successfully!");
                            } else {
                                System.out.println("Incorrect PIN! Access denied.");
                            }
                            foundName = true;
                            break;
                        }
                    }
                    if (!foundName) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3: // Deposit Money
                    System.out.print("Enter Account Number for deposit: ");
                    int depAccNo = scanner.nextInt();
                    boolean foundDep = false;
                    for (int i = 0; i < totalAccounts; i++) {
                        if (accountNumbers[i] == depAccNo) {
                            System.out.print("Enter amount to deposit: ");
                            double amount = scanner.nextDouble();
                            if (amount > 0) {
                                accountBalances[i] += amount;
                                System.out.println("Deposit successful! New Balance: $" + accountBalances[i]);
                            } else {
                                System.out.println("Invalid deposit amount!");
                            }
                            foundDep = true;
                            break;
                        }
                    }
                    if (!foundDep) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4: // Withdraw Money
                    System.out.print("Enter Account Number for withdrawal: ");
                    int witAccNo = scanner.nextInt();
                    boolean foundWit = false;
                    for (int i = 0; i < totalAccounts; i++) {
                        if (accountNumbers[i] == witAccNo) {
                            System.out.print("Enter Security PIN: ");
                            int pin = scanner.nextInt();
                            
                            if (accountPins[i] == pin) {
                                System.out.print("Enter amount to withdraw: ");
                                double amount = scanner.nextDouble();
                                if (amount > 0 && amount <= accountBalances[i]) {
                                    accountBalances[i] -= amount;
                                    System.out.println("Withdrawal successful! Remaining Balance: $" + accountBalances[i]);
                                } else {
                                    System.out.println("Insufficient balance or invalid amount!");
                                }
                            } else {
                                System.out.println("Incorrect PIN! Access denied.");
                            }
                            foundWit = true;
                            break;
                        }
                    }
                    if (!foundWit) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5: // Transfer Money Between Accounts
                    System.out.print("Enter Your Account Number (Sender): ");
                    int senderAcc = scanner.nextInt();
                    System.out.print("Enter Recipient Account Number: ");
                    int receiverAcc = scanner.nextInt();
                    
                    int senderIdx = -1, receiverIdx = -1;
                    for (int i = 0; i < totalAccounts; i++) {
                        if (accountNumbers[i] == senderAcc) senderIdx = i;
                        if (accountNumbers[i] == receiverAcc) receiverIdx = i;
                    }
                    
                    if (senderIdx != -1 && receiverIdx != -1) {
                        System.out.print("Enter Security PIN for Sender Account: ");
                        int pin = scanner.nextInt();
                        
                        if (accountPins[senderIdx] == pin) {
                            System.out.print("Enter amount to transfer: ");
                            double transferAmount = scanner.nextDouble();
                            
                            if (transferAmount > 0 && transferAmount <= accountBalances[senderIdx]) {
                                accountBalances[senderIdx] -= transferAmount;
                                accountBalances[receiverIdx] += transferAmount;
                                System.out.println("Transfer successful!");
                                System.out.println("Your New Balance: $" + accountBalances[senderIdx]);
                            } else {
                                System.out.println("Insufficient balance or invalid transfer amount!");
                            }
                        } else {
                            System.out.println("Incorrect PIN! Transfer cancelled.");
                        }
                    } else {
                        System.out.println("One or both account numbers are invalid!");
                    }
                    break;

                case 6: // Check Balance
                    System.out.print("Enter Account Number to check balance: ");
                    int balAccNo = scanner.nextInt();
                    boolean foundBal = false;
                    for (int i = 0; i < totalAccounts; i++) {
                        if (accountNumbers[i] == balAccNo) {
                            System.out.print("Enter Security PIN: ");
                            int pin = scanner.nextInt();
                            
                            if (accountPins[i] == pin) {
                                System.out.println("--- Account Details ---");
                                System.out.println("Account Holder: " + accountNames[i]);
                                System.out.println("Current Balance: $" + accountBalances[i]);
                            } else {
                                System.out.println("Incorrect PIN!");
                            }
                            foundBal = true;
                            break;
                        }
                    }
                    if (!foundBal) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 7: // Delete Account
                    System.out.print("Enter Account Number to delete: ");
                    int delAccNo = scanner.nextInt();
                    boolean foundDel = false;
                    for (int i = 0; i < totalAccounts; i++) {
                        if (accountNumbers[i] == delAccNo) {
                            System.out.print("Enter Security PIN to confirm deletion: ");
                            int pin = scanner.nextInt();
                            
                            if (accountPins[i] == pin) {
                                for (int j = i; j < totalAccounts - 1; j++) {
                                    accountNumbers[j] = accountNumbers[j + 1];
                                    accountNames[j] = accountNames[j + 1];
                                    accountBalances[j] = accountBalances[j + 1];
                                    accountPins[j] = accountPins[j + 1];
                                }
                                totalAccounts--;
                                System.out.println("Account closed and deleted successfully!");
                            } else {
                                System.out.println("Incorrect PIN! Deletion aborted.");
                            }
                            foundDel = true;
                            break;
                        }
                    }
                    if (!foundDel) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 8: // Display All Accounts
                    if (totalAccounts == 0) {
                        System.out.println("No accounts found in the bank.");
                    } else {
                        System.out.println("\n--- All Bank Accounts Summary ---");
                        for (int i = 0; i < totalAccounts; i++) {
                            System.out.println("Account No: " + accountNumbers[i] + 
                                               " | Name: " + accountNames[i] + 
                                               " | Balance: $" + accountBalances[i]);
                        }
                    }
                    break;

                case 9: // Exit
                    System.out.println("Thank you for using Codingal Banking Services!");
                    break;

                default:
                    System.out.println("Invalid choice! Please choose a number between 1 and 9.");
            }
        } while (choice != 9);

        scanner.close();
    }
}