package com.LAB_3.lab3.service;

import org.springframework.stereotype.Service;

@Service
public class financeService {
    // simple percent calculator
    public double calculateSimpleInterest(double principal, double rate) {
        return (principal * rate) / 100;
    }
}