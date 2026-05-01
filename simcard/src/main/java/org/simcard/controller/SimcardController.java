package org.simcard.controller;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.simcard.dto.CustomerDto;
import org.simcard.dto.SimcardDto;
import org.simcard.model.Status;
import org.simcard.service.SimcardService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/simcards")
@RequiredArgsConstructor
public class SimcardController {

    private final SimcardService simcardservice;

    @GetMapping
    public String simcards(Model model) {
        model.addAttribute("simcards", simcardservice.findAll());
        return "simcards";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("simcard", new SimcardDto());
        return "add-simcard";
    }

    @PostMapping("/save")
    public String saveSimCard(@Valid @ModelAttribute SimcardDto simcardDto , BindingResult result) {
//        if (result.hasErrors()) {
//            return "add-simcard";
//        }
        simcardDto.setStatus(Status.AVAILABLE);
        simcardservice.save(simcardDto);
        return "redirect:/simcards";
    }

    @GetMapping("/delete/{id}")
    public String deleteSimcard(@PathVariable Long id) {
        simcardservice.deleteById(id);
        return "redirect:/simcards";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        SimcardDto simcard = simcardservice.findById(id);
        model.addAttribute("simcard", simcard);
        return "add-simcard";
    }

   }
