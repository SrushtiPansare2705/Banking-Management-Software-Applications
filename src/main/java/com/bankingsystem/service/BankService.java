package com.bankingsystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankingsystem.entity.Bank;
import com.bankingsystem.repository.BankRepository;

@Service
public class BankService {

    @Autowired
    private BankRepository bankRepository;

    public List<Bank> getAllBanks()
    {
        return bankRepository.findAll();
    }

    public Optional<Bank> getBankById(Long id)
    {
        return bankRepository.findById(id);
    }

    public Bank saveBank(Bank bank)
    {
        return bankRepository.save(bank);
    }

    public void deleteById(Long id)
    {
        bankRepository.deleteById(id);
    }
}