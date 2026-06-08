package com.bankingsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.bankingsystem.entity.Customer;
import com.bankingsystem.service.BankService;
import com.bankingsystem.service.CustomerService;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private BankService bankService;

    @GetMapping("/allCustomers")
    public String fetchAllCustomers(Model model)
    {
        model.addAttribute("listCustomer",
                customerService.getAllCustomer());

        return "View_Customers";
    }

    @GetMapping("/addCustomer")
    public String addingCustomerForm(Model model)
    {
        Customer customer = new Customer();

        model.addAttribute("customer", customer);

        model.addAttribute("saraBank",
                bankService.getAllBanks());

        return "New_Customer_Form";
    }

    @PostMapping("/saveCustomer")
    public String savingCustomer(
            @ModelAttribute("customer") Customer customer)
    {
        customerService.saveCustomer(customer);

        return "redirect:/allCustomers";
    }

    @GetMapping("/updateCustomer/{id}")
    public String UpdateCustomerForm(
            @PathVariable Long id,
            Model model)
    {
        Customer customer =
                customerService.CustomerById(id)
                .orElseThrow();

        model.addAttribute("customer2", customer);

        model.addAttribute("listBank",
                bankService.getAllBanks());

        return "Update_Customer_Form";
    }

    @PostMapping("/uCustomer/{id}")
    public String updatedCustomer(
            @PathVariable Long id,
            @ModelAttribute("customer2") Customer customer)
    {
        customer.setId(id);

        customerService.saveCustomer(customer);

        return "redirect:/allCustomers";
    }

    @GetMapping("/deleteCustomer/{id}")
    public String deleteCustomerById(@PathVariable Long id)
    {
        customerService.deleteCustomerData(id);

        return "redirect:/allCustomers";
    }
}