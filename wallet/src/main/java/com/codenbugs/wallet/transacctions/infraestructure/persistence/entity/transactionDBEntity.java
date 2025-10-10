package com.codenbugs.wallet.transacctions.infraestructure.persistence.entity;

import com.codenbugs.wallet.transacctions.domain.enums.transactionTargetType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "transaction")
@Table(name = "transaction", schema = "finance")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class transactionDBEntity {
    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Column(nullable = false)
    private UUID wallet_id;

    @NonNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false)
    private transactionTargetType transactionType;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NonNull
    @Column(name = "transaction_date", nullable = false)
    private Instant transactionDate;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

}
