package com.xtruong.moneymanager.saervice;


import com.xtruong.moneymanager.dto.DashBoardResponse;
import com.xtruong.moneymanager.entity.Transaction;
import com.xtruong.moneymanager.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashBoardService {

    private final TransactionRepository transactionRepository;

    public DashBoardResponse getDashBoardSumary(Long userId){
        Double totalIncome = transactionRepository.sumIncomeByUserId(userId);
        if (totalIncome == null){
            totalIncome = 0.0;
        }

        Double totalExpense = transactionRepository.sumExpenseByUserId(userId);
        if (totalExpense == null){
            totalExpense = 0.0;
        }
        Double balance = totalIncome - totalExpense;

        return DashBoardResponse.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .balance(balance)
                .build();
    }
}
