package ir.maktabsharif138.util;

import ir.maktabsharif138.repositories.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Objects;

public class ApplicationContext {

    private static ApplicationContext instance;

    private EntityManagerFactory emf;

    private UserRepository userRepository;
    private BankCardRepository bankCardRepository;
    private TransactionRepository transactionRepository;

    private ApplicationContext() {
        emf = Persistence.createEntityManagerFactory("default");
    }

    public static ApplicationContext getInstance() {
        if (instance == null) {
            instance = new ApplicationContext();
        }
        return instance;
    }

    public EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }

    public EntityManager getEntityManager() {
       return emf.createEntityManager();
    }

//    public UserRepository getUserRepository() {
//        if (Objects.isNull(userRepository)) {
//            userRepository = new UserRepositoryImpl(getEntityManager());
//        }
//        return userRepository;
//    }
//
//    public BankCardRepository getBankCardRepository() {
//        if (Objects.isNull(bankCardRepository)) {
//            bankCardRepository = new BankCardRepositoryImpl(getEntityManager());
//        }
//        return bankCardRepository;
//    }
//
//    public TransactionRepository getTransactionRepository() {
//        if (Objects.isNull(transactionRepository)) {
//            transactionRepository = new TransactionRepositoryImpl(getEntityManager());
//        }
//        return transactionRepository;
//    }
}
