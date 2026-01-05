package ir.maktabsharif138.ui;

import ir.maktabsharif138.services.BankCardService;
import ir.maktabsharif138.services.TransactionService;
import ir.maktabsharif138.services.UserService;
import ir.maktabsharif138.util.ApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = ApplicationContext.getInstance();

        UserService userService = new UserService(context.getUserRepository());
        BankCardService bankCardService = new BankCardService(context.getBankCardRepository());
        TransactionService transactionService = new TransactionService(
                context.getTransactionRepository(),
                context.getBankCardRepository()
        );


        MenuManager menuManager = new MenuManager(userService, bankCardService, transactionService);
        menuManager.start();
    }
}