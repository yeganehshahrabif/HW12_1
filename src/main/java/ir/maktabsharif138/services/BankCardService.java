package ir.maktabsharif138.services;

import ir.maktabsharif138.entities.BankCard;
import ir.maktabsharif138.entities.BankName;
import ir.maktabsharif138.entities.BaseEntity;
import ir.maktabsharif138.repositories.BankCardRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BankCardService {

    private final BankCardRepository bankCardRepository;

    public BankCardService(BankCardRepository bankCardRepository) {
        this.bankCardRepository = bankCardRepository;
    }

    public BankCard createCard(Integer userId, String cardNumber, BankName bankName, Double balance,
                               String cvv2, LocalDate expDate) {
        if (bankCardRepository.findByCardNumber(cardNumber) != null) {
            System.out.println("This BankCard already exists");
            return null;
        }
        BankCard card = new BankCard();
        card.setUserId(userId);
        card.setCardNumber(cardNumber);
        card.setBankName(bankName);
        card.setBalance(balance);
        card.setCvv2(cvv2);
        card.setExpDate(expDate);

        return (BankCard) bankCardRepository.save(card);
    }

    public BankCard findByCardNumber(String cardNumber) {
        return bankCardRepository.findByCardNumber(cardNumber);
    }

    public List<BankCard> findAllCards() {
        List<BankCard> entities = bankCardRepository.findAll();
        List<BankCard> cards = new ArrayList<>();

        for (BaseEntity entity : entities) {
            if (entity instanceof BankCard) {
                cards.add((BankCard) entity);
            }
        }
        return cards;
    }


}

