package com.xtruong.moneymanager.controller;

import com.xtruong.moneymanager.dto.DashBoardResponse;
import com.xtruong.moneymanager.saervice.DashBoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashBoardController {
    private final DashBoardService dashBoardService;

    @GetMapping("/{userId}")
    public ResponseEntity<DashBoardResponse> getSumary(@PathVariable Long userId){
        DashBoardResponse sumary = dashBoardService.getDashBoardSumary(userId);
        return ResponseEntity.ok(sumary);
    }
}
