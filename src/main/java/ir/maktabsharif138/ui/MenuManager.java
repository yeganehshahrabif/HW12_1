package ir.maktabsharif138.ui;


import ir.maktabsharif138.entities.*;
import ir.maktabsharif138.services.BankCardService;
import ir.maktabsharif138.services.TransactionService;
import ir.maktabsharif138.services.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuManager {

    private final UserService userService;
    private final BankCardService bankCardService;
    private final TransactionService transactionService;

    private final Scanner scanner = new Scanner(System.in);

    public MenuManager(UserService userService, BankCardService bankCardService, TransactionService transactionService) {
        this.userService = userService;
        this.bankCardService = bankCardService;
        this.transactionService = transactionService;
    }

    public void start() {
        while (true) {
            if (userService.getLoggedInUser() == null) {
                showWelcomeMenu();
            } else {
                showUserMenu();
            }
        }
    }

    private void showWelcomeMenu() {
        System.out.println("=== Welcome ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> register();
            case "2" -> login();
            case "0" -> {
                System.out.println("Exit!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void register() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userService.register(username, password);
        if (user != null) {
            System.out.println("Registration successful! Please login.");
        }
    }

    private void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (userService.login(username, password)) {
            System.out.println("Login successful! Welcome, " + userService.getLoggedInUser().getUsername());
        } else {
            System.out.println("Invalid username or password");
        }
    }

    private void showUserMenu() {
        System.out.println("=== User Menu ===");
        System.out.println("1. Create Bank Card");
        System.out.println("2. View My Cards");
        System.out.println("3. Transfer Money");
        System.out.println("4. View Transactions");
        System.out.println("0. Logout");
        System.out.print("Choose: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> createBankCard();
            case "2" -> viewMyCards();
            case "3" -> transferMoney();
            case "4" -> viewTransactions();
            case "0" -> {
                userService.logout();
                System.out.println("Logged out!");
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void createBankCard() {
        try {
            System.out.print("Enter card number (16 digits): ");
            String cardNumber = scanner.nextLine();

            System.out.print("Enter CVV2 (3 digits): ");
            String cvv2 = scanner.nextLine();

            System.out.print("Enter expiration date (YYYY-MM-DD): ");
            LocalDate expDate = LocalDate.parse(scanner.nextLine());

            System.out.print("Enter initial balance: ");
            double balance = Double.parseDouble(scanner.nextLine());


            BankName[] banks = BankName.values();
            System.out.println("Choose bank:");
            for (int i = 0; i < banks.length; i++) {
                System.out.println((i + 1) + ". " + banks[i]);
            }

            int bankChoice = Integer.parseInt(scanner.nextLine());
            BankName bankName = banks[bankChoice - 1];


            BankCard card = bankCardService.createCard(
                    userService.getLoggedInUser().getId(),
                    cardNumber,
                    bankName,
                    balance,
                    cvv2,
                    expDate
            );

            if (card != null) {
                System.out.println("Bank card created successfully!");
            } else {
                System.out.println("Card creation failed.");
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Try again.");
        }

    }

    private void viewMyCards() {
        List<BankCard> cards = bankCardService.findAllCards();
        System.out.println("=== My Cards ===");
        for (BankCard card : cards) {
            if (card.getUserId().equals(userService.getLoggedInUser().getId())) {
                System.out.println(card);
            }
        }
    }

    private void transferMoney() {
        try {
            System.out.print("Enter sender card number: ");
            String senderNumber = scanner.nextLine();
            System.out.print("Enter receiver card number: ");
            String receiverNumber = scanner.nextLine();
            System.out.print("Enter amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            System.out.println("Choose transfer type:");

            TransferType[] types = TransferType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i]);
            }

            int typeChoice = Integer.parseInt(scanner.nextLine());
            TransferType type = TransferType.values()[typeChoice - 1];

            int batchCount = 1;
            if (type == TransferType.PAYA_BATCH) {
                System.out.print("Enter batch count: ");
                batchCount = Integer.parseInt(scanner.nextLine());
            }

            BankCard senderCard = bankCardService.findByCardNumber(senderNumber);
            BankCard receiverCard = bankCardService.findByCardNumber(receiverNumber);

            if (senderCard == null || !senderCard.getUserId().equals(userService.getLoggedInUser().getId())) {
                System.out.println("Invalid sender card!");
                return;
            }

            if (receiverCard == null) {
                System.out.println("Receiver card not found!");
                return;
            }

            Transaction tx = transactionService.createTransaction(senderCard.getId(), receiverCard.getId(), amount, type, batchCount);
            System.out.println("Transaction status: " + tx.getStatus());
        } catch (Exception e) {
            System.out.println("Invalid input! Try again.");
        }
    }

    private void viewTransactions() {
        List<Transaction> transactions = transactionService.findAllTransactions();
        List<BankCard> myCards = bankCardService.findAllCards().stream()
                .filter(c -> c.getUserId().equals(userService.getLoggedInUser().getId()))
                .toList();

        System.out.println("\n=== Transactions ===");
        for (Transaction tx : transactions) {
            boolean involved = myCards.stream().anyMatch(c ->
                    c.getId().equals(tx.getSendercardId()) || c.getId().equals(tx.getReceivercardId())
            );
            if (involved) {
                System.out.println(tx);
            }
        }
    }
}
