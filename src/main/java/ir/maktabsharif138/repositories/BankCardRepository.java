package ir.maktabsharif138.repositories;

import ir.maktabsharif138.entities.BankCard;
import ir.maktabsharif138.entities.BankName;

import java.util.List;

public interface BankCardRepository {

    BankCard findByCardNumber(String cardNumber);
    List<BankCard> findByBank(BankName bankName);

}
