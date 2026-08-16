import java.util.*;

class banksystem {

    static ArrayList<newacc> accounts = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println(" ---------------------------------------------------------");
            System.out.println("|       ---------->  Welcome to DON Bank   <----------   |");
            System.out.println(" ---------------------------------------------------------");
            System.out.println("|     1.Create Account  2.Check Balance  3.Deposit       |");
            System.out.println("| 4.Withdrawl  5.Transaction History  6.View All Accounts|");
            System.out.println("|                          7.Exit                        |");
            System.out.println(" ---------------------------------------------------------");
            int a = sc.nextInt();

            if (a == 1) {
                System.out.println(" ---------------------------------------------------");
                System.out.println("|          You are creating an account              |");
                System.out.println(" ---------------------------------------------------");
                sc.nextLine();
                System.out.print("Enter Your name:- ");
                String name = sc.nextLine();
                System.out.println("---------------------------------------------------");
                System.out.print("Enter Your DOB(dd/mm/yyyy):-  ");
                String DOB = sc.nextLine();
                System.out.println("---------------------------------------------------");
                System.out.print("Enter Your phone number:-  ");
                String phone = sc.nextLine();
                System.out.println("---------------------------------------------------");
                System.out.print("Enter Your adhaar number:- ");
                String aadhaar = sc.nextLine();
                System.out.println("---------------------------------------------------");
                System.out.print("Create an account number:-  ");
                String accountNumber = sc.nextLine();
                System.out.println("---------------------------------------------------");
                System.out.print("Enter Initial Balance:- ");
                float balance = sc.nextFloat();
                System.out.println("---------------------------------------------------");
                newacc acc1 = new newacc(name, DOB, phone, aadhaar, accountNumber, balance);
                accounts.add(acc1);
                System.out.println("********Account Created Successfully!*********");
            }


            
            else if (a == 2) {
                sc.nextLine();
                System.out.println(" ---------------------------------------------------");
                System.out.println("|          You are checking Account Balance         |");
                System.out.println(" ---------------------------------------------------");
                System.out.print("Enter Account Number: ");
                String accNo = sc.nextLine();
                int found = 0;
                for (int i = 0; i < accounts.size(); i++) {
                    newacc acc = accounts.get(i);
                    if (acc.accountNumber.equals(accNo)) {
                        System.out.println(" -----------------------------------------");
                        System.out.println("Account Holder : " + acc.name);
                        System.out.println("Account Number : " + acc.accountNumber);
                        System.out.println("Current Balance: " + acc.balance);
                        System.out.println(" -----------------------------------------");
                        found = 1;
                        break;
                    }
                }
                if (found == 0) {
                    System.out.println("Account Does Not Exist!!");
                }
            }

            else if (a == 3) {
                sc.nextLine();
                System.out.println(" ---------------------------------------------------");
                System.out.println("|              You are Depositing Cash             |");
                System.out.println(" ---------------------------------------------------");
                System.out.print("Enter Account Number:- ");
                String accNo = sc.nextLine();
                System.out.print("Enter Amount: ");
                float amount = sc.nextFloat();
                int found = 0;
                for (int i = 0; i < accounts.size(); i++) {
                    newacc acc = accounts.get(i);
                    if (acc.accountNumber.equals(accNo)) {
                        acc.balance = acc.balance + amount;
                        acc.transactions.add("Deposited: " + amount);
                        System.out.println("Amount Deposited Successfully!");
                        System.out.println("New Balance: " + acc.balance);
                        found = 1;
                        break;
                    }
                }
                if (found == 0) {
                    System.out.println("Account Does Not Exist!!");
                }
            }

            else if (a == 4) {
                sc.nextLine();
                System.out.println(" ---------------------------------------------------");
                System.out.println("|             You are Withdrawing Cash             |");
                System.out.println(" ---------------------------------------------------");
                System.out.print("Enter Account Number: ");
                String accNo = sc.nextLine();
                System.out.print("Enter Amount: ");
                float amount = sc.nextFloat();
                int found = 0;
                for (int i = 0; i < accounts.size(); i++) {
                    newacc acc = accounts.get(i);
                    if (acc.accountNumber.equals(accNo)) {
                        if (amount <= acc.balance) {
                            acc.balance = acc.balance - amount;
                            acc.transactions.add("Withdrawn: " + amount);
                            System.out.println("Amount Withdrawn Successfully!");
                            System.out.println("Remaining Balance: " + acc.balance);
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                        found = 1;
                        break;
                    }
                }
                if (found == 0) {
                    System.out.println("Account Does Not Exist!!");
                }
            }

            else if (a == 5) {
                sc.nextLine();
                System.out.println(" ---------------------------------------------------");
                System.out.println("|             Transaction History                  |");
                System.out.println(" ---------------------------------------------------");
                System.out.print("Enter Account Number: ");
                String accNo = sc.nextLine();
                int found = 0;
                for (int i = 0; i < accounts.size(); i++) {
                    newacc acc = accounts.get(i);
                    if (acc.accountNumber.equals(accNo)) {
                        found = 1;
                        System.out.println("Account Holder: " + acc.name);
                        System.out.println("Account Number: " + acc.accountNumber);
                        System.out.println("---------------------------------------------");
                        if (acc.transactions.size() == 0) {
                            System.out.println("No transactions yet.");
                        } else {
                            System.out.println("Account Holder: " + acc.name);
                            System.out.println("Account Number: " + acc.accountNumber);
                            System.out.println("------------------------------- ----------");
                            for (int j = 0; j < acc.transactions.size(); j++) {
                                System.out.println((j + 1) + ". " + acc.transactions.get(j));
                            }
                            System.out.println("Current Balance = " + acc.balance);
                        }
                        break;
                    }
                }
                if (found == 0) {
                    System.out.println("Account Does Not Exist!!");
                }
            }

            else if (a == 6) {
                System.out.println(" ---------------------------------------------------");
                System.out.println("|       Below are all accounts in your database     |");
                System.out.println(" ---------------------------------------------------");

                System.out.println("| Total Number of Accounts: " + accounts.size() + "|");
                System.out.println(" ---------------------------------------------------");

                if (accounts.size() == 0) {

                    System.out.println("|        No accounts have been created yet.     |");
                    System.out.println(" ------------------------------------------------");

                } else {

                    int count = 1;

                    for (newacc acc : accounts) {

                        System.out.println(" -------------------------------");
                        System.out.println("|          Account " + count + "           |");
                        System.out.println(" -------------------------------");

                        System.out.println("Name          : " + acc.name);
                        System.out.println("DOB           : " + acc.DOB);
                        System.out.println("Phone         : " + acc.phone);
                        System.out.println("Aadhaar       : " + acc.aadhaar);
                        System.out.println("Account Number: " + acc.accountNumber);
                        System.out.println("Balance       : " + acc.balance);

                        count++;
                    }
                }
            }

            else if (a == 7) {
                System.out.println(" ==================================================");
                System.out.println("||           Thanks For choosing Don Bank         ||");
                System.out.println(" ==================================================");
                break;
            }

            else {
                System.out.println("Please try again and enter a valid Option");
            }
        }

    }
}

class newacc {
    String name;
    String DOB;
    String phone;
    String aadhaar;
    String accountNumber;
    float balance;
    ArrayList<String> transactions = new ArrayList<>();

    newacc(String name, String DOB, String phone, String aadhaar,
            String accountNumber, float balance) {

        this.name = name;
        this.DOB = DOB;
        this.phone = phone;
        this.aadhaar = aadhaar;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}
