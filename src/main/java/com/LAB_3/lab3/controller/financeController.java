package com.LAB_3.lab3.controller;

import com.LAB_3.lab3.service.financeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/finance")
public class financeController {
    private final financeService financeService;

    public financeController(financeService financeService) {
        this.financeService = financeService;
    }

    @GetMapping("/interest")
    public ResponseEntity<?> getInterest(@RequestParam double principal, @RequestParam double rate) {
        // no negative
        if (principal < 0 || rate < 0) {
            return ResponseEntity
                    .badRequest()
                    .body("Principal and rate cannot be negative numbers");
        }

        double interest = financeService.calculateSimpleInterest(principal, rate);
        return ResponseEntity.ok(interest);
    }
}