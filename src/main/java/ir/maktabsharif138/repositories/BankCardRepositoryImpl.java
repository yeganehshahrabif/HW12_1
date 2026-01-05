package ir.maktabsharif138.repositories;

import ir.maktabsharif138.entities.BankCard;
import ir.maktabsharif138.entities.BankName;
import ir.maktabsharif138.entities.BaseEntity;
import ir.maktabsharif138.repositories.base.AbstractCrudRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.List;

public class BankCardRepositoryImpl extends AbstractCrudRepository<BankCard, Integer> implements BankCardRepository{

    public BankCardRepositoryImpl(EntityManager em) {
        super(em, BankCard.class);
    }

    @Override
    public BankCard findByCardNumber(String cardNumber) {
        try {
            return em.createQuery("FROM BankCard b WHERE b.cardNumber = :cardNumber", BankCard.class)
                    .setParameter("cardNumber", cardNumber)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public List<BankCard> findByBank(BankName bankName) {
        return em.createQuery("FROM BankCard b WHERE b.bankName = :bankName", BankCard.class)
                .setParameter("bankName", bankName)
                .getResultList();
    }



}
