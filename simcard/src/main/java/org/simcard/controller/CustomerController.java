package org.simcard.controller;

import jakarta.validation.Valid;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.simcard.dto.CustomerDto;
import org.simcard.service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public String customers(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customers";
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("customer", new CustomerDto());
        return "add-customer";
    }

    @PostMapping("/save")
    public String saveCustomer(@Valid  @ModelAttribute CustomerDto customerDto) {
        customerService.save(customerDto);
        return "redirect:/customers";
        }

    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteById(id);
        return "redirect:/customers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        CustomerDto customer = customerService.findById(id);
        model.addAttribute("customer", customer);
        return "add-customer";
    }
}
