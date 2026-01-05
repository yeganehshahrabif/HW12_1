package ir.maktabsharif138.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "bank_cards")
@Getter
@Setter
@NoArgsConstructor
public class BankCard extends BaseEntity{

    private Integer userId;
    private String cardNumber;
    private BankName bankName;
    private Double balance;
    private String cvv2;
    private LocalDate expDate;
    private User user;
}
