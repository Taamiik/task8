package org.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_limits")
public class Limit {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "available_Limit")
    private BigDecimal availableLimit;

    @Column(name = "reserved_Limit")
    private BigDecimal reservedLimit ;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;
}
