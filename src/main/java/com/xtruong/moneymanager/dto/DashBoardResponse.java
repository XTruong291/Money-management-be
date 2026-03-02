package com.xtruong.moneymanager.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DashBoardResponse {
    private Double totalIncome;
    private Double totalExpense;
    private Double balance;

}
