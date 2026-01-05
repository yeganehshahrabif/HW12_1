package ir.maktabsharif138.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Transaction extends BaseEntity{

    public static final String SENDER_CARD_ID_COLUMN = "sender_card_id";
    public static final String RECEIVER_CARD_ID_COLUMN = "receiver_card_id";
    public static final String AMOUNT_COLUMN = "amount";
    public static final String TRANSFER_TYPE_COLUMN = "transfer_type";
    public static final String STATUS_COLUMN = "status";
    public static final String TIME_COLUMN = "created_at";

    @Column(name = SENDER_CARD_ID_COLUMN, nullable = false)
    private Integer sendercardId;

    @Column(name = RECEIVER_CARD_ID_COLUMN, nullable = false)
    private Integer receivercardId;

    @Column(name = AMOUNT_COLUMN, nullable = false)
    private double amount;

    @Column(name = TRANSFER_TYPE_COLUMN, nullable = false)
    @Enumerated(EnumType.STRING)
    private TransferType transferType;

    @Column(name = STATUS_COLUMN, nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @Column(name = TIME_COLUMN, nullable = false)
    private LocalDateTime time;
}
