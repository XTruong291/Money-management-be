package com.xtruong.moneymanager.controller;


import com.xtruong.moneymanager.dto.TransactionDTO;
import com.xtruong.moneymanager.entity.Transaction;
import com.xtruong.moneymanager.saervice.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<?> createTransaction(@RequestBody TransactionDTO dto){
        try {
            Transaction savedTransaction = transactionService.createTransaction(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedTransaction);
        }catch (Exception e ){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserTransaction(@PathVariable Long userId){
        List<Transaction> transactions = transactionService.getAllTransaction(userId);
        return ResponseEntity.ok(transactions);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteTransactionById(@PathVariable Long userId){
        try {
            transactionService.deleteTransactionById(userId);
            return ResponseEntity.ok("Xóa giao dịch thành công");
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{userId}")
    public ResponseEntity<?> updateTransaction(@PathVariable Long userId, @RequestBody TransactionDTO request){
        try {
            transactionService.updateTransaction(userId, request);
            return ResponseEntity.ok("Cập nhập giao dịch thành công");
        }catch (Exception e){
            return ResponseEntity.badRequest().body("Lỗi khi cập nhật: " + e.getMessage());
        }
    }

}
