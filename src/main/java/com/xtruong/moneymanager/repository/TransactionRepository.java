package com.xtruong.moneymanager.repository;


import com.xtruong.moneymanager.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    //get all transaction from one user
    List<Transaction> findByUserId(Long userId);

    //get transaction from one user in month
    List<Transaction> findByUserIdOrderByTransactionDateDesc(Long userId);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.category.type = 'INCOME'")
    Double sumIncomeByUserId(@Param("userId") Long userId);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.category.type = 'EXPENSE'")
    Double sumExpenseByUserId(@Param("userId") Long userId);
}
