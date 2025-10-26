package com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.entity;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;


@Entity(name = "wallet")
@Table(name = "wallet", schema = "finance",
        uniqueConstraints = @UniqueConstraint(columnNames = {"owner_type", "owner_id"}))
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class WalletDBEntity {
    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private WalletTargetType ownerType;

    @NonNull
    @Column(name = "owner_id", nullable = false)
    private UUID ownerId;

    @Builder.Default
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

}
