package com.xtruong.moneymanager.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class TransactionDTO {
    private Double amount;
    private String note;
    private LocalDate transactionDate;
    private Long categoryId;
    private Long userId;

}
