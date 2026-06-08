package com.bankingsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.bankingsystem.entity.Bank;
import com.bankingsystem.service.BankService;

@Controller
public class BankController {

    @Autowired
    private BankService bankService;

    @GetMapping("/allBanks")
    public String fetchAllBanks(Model model)
    {
    	//Model =It sends database data to the HTML page.
        model.addAttribute("listBanks", bankService.getAllBanks());
        return "View_Banks";
    }

    @GetMapping("/addBank")
    public String addingBankForm(Model model)
    {
        Bank bank = new Bank();
        model.addAttribute("bank", bank);
        return "New_Bank_Form";
    }

    @PostMapping("/saveBank")
    public String savingBank(@ModelAttribute("bank") Bank bank)
    {
        bankService.saveBank(bank);
        return "redirect:/allBanks";
    }

    @GetMapping("/updateBank/{id}")
    public String updatingBankData(Model model, @PathVariable Long id)
    {
        Bank bank = bankService.getBankById(id)
                .orElseThrow(() -> new RuntimeException("Bank Not Found"));

        model.addAttribute("bank", bank);

        return "Update_Bank_Form";
    }

    @PostMapping("/ubank/{id}")
    public String updatedBank(@PathVariable Long id,
            @ModelAttribute("bank") Bank bank)
    {
        bank.setId(id);

        bankService.saveBank(bank);

        return "redirect:/allBanks";
    }

    @GetMapping("/deleteBank/{id}")
    public String deleteBankId(@PathVariable Long id)
    {
        bankService.deleteById(id);

        return "redirect:/allBanks";
    }
}