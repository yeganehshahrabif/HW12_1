package ir.maktabsharif138.repositories;

import ir.maktabsharif138.entities.Transaction;
import ir.maktabsharif138.repositories.base.AbstractCrudRepository;
import jakarta.persistence.EntityManager;

public class TransactionRepositoryImpl extends AbstractCrudRepository<Transaction,Integer> implements TransactionRepository {


    public TransactionRepositoryImpl(EntityManager em) {
        super(em, Transaction.class);
    }
}
