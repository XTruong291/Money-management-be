package com.xtruong.moneymanager.saervice;


import com.xtruong.moneymanager.dto.TransactionDTO;
import com.xtruong.moneymanager.entity.Category;
import com.xtruong.moneymanager.entity.Transaction;
import com.xtruong.moneymanager.entity.User;
import com.xtruong.moneymanager.repository.CategoryRepository;
import com.xtruong.moneymanager.repository.TransactionRepository;
import com.xtruong.moneymanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;


    //add transaction
    public Transaction createTransaction(TransactionDTO dto){

        User user = userRepository.findById(dto.getUserId()).orElseThrow(()->new RuntimeException("Khong thay user"));

        Category category = categoryRepository.findById(dto.getCategoryId()).orElseThrow(()->new RuntimeException("khong thay category"));

        Transaction newTransaction = new Transaction();
        newTransaction.setUser(user);
        newTransaction.setCategory(category);
        newTransaction.setAmount(dto.getAmount());
        newTransaction.setTransactionDate(dto.getTransactionDate());
        newTransaction.setNote(dto.getNote());

        return transactionRepository.save(newTransaction);
    }

    //get all transaction of one user
    public List<Transaction> getAllTransaction(Long userId){
        return transactionRepository.findByUserIdOrderByTransactionDateDesc(userId);
    }

    public void deleteTransactionById(Long id){

        if (!transactionRepository.existsById(id)){
            throw new RuntimeException("Không tìm thấy giao dịch với ID: "+ id);
        }
        transactionRepository.deleteById(id);
    }

    public void updateTransaction(Long id , TransactionDTO dto){
        Transaction existTransaction = transactionRepository.findById(id).orElseThrow(()-> new RuntimeException("Không thấy giao dịch"));

        existTransaction.setAmount(dto.getAmount());
        existTransaction.setNote(dto.getNote());
        existTransaction.setTransactionDate(dto.getTransactionDate());

        transactionRepository.save(existTransaction);
    }

}
