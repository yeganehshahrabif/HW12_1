package ir.maktabsharif138.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "bank_cards")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class BankCard extends BaseEntity{

    public static final String USER_ID_COLUMN = "user_id";
    public static final String CARD_NUMBER_COLUMN = "card_number";
    public static final String BALANCE_COLUMN = "balance";
    public static final String CVV2_COLUMN = "cvv2";
    public static final String EXP_DATE_COLUMN = "exp_date";
    public static final String BANK_NAME_COLUMN = "bank_name";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = USER_ID_COLUMN, nullable = false)
    private User user;

    @Column(name = CARD_NUMBER_COLUMN, nullable = false, unique = true, length = 16)
    private String cardNumber;

    @Column(name = BALANCE_COLUMN, nullable = false)
    private Double balance;

    @Column(name = CVV2_COLUMN, nullable = false)
    private String cvv2;

    @Column(name = EXP_DATE_COLUMN, nullable = false)
    private LocalDate expDate;

    @Column(name = BANK_NAME_COLUMN, nullable = false)
    @Enumerated(EnumType.STRING)
    private BankName bankName;

    public BankCard(User user, String cardNumber,
                    BankName bankName, Double balance, String cvv2, LocalDate expDate) {
        this.user = user;
        this.cardNumber = cardNumber;
        this.bankName = bankName;
        this.balance = balance;
        this.cvv2 = cvv2;
        this.expDate = expDate;
    }

    public Integer getUserId() {
        return user != null ? user.getId() : null;
    }

    public void setUserId(Integer userId) {
        if(this.user == null) {
            this.user = new User();
        }
        this.user.setId(userId);
    }

}
