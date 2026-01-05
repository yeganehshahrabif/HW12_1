package ir.maktabsharif138.repositories;

import ir.maktabsharif138.entities.BankCard;
import ir.maktabsharif138.entities.BankName;
import ir.maktabsharif138.repositories.base.CrudRepository;

import java.util.List;

public interface BankCardRepository extends CrudRepository<BankCard, Integer> {

    BankCard findByCardNumber(String cardNumber);
    List<BankCard> findByBank(BankName bankName);

}
