package org.simcard.controller;

import lombok.RequiredArgsConstructor;
import org.simcard.model.Status;
import org.simcard.repository.SaleRepository;
import org.simcard.service.SaleService;
import org.simcard.service.SimcardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sale")
@RequiredArgsConstructor
public class SaleController {
    private final SaleService saleService;
    private final SimcardService simcardService;

    @GetMapping
    public String sale(Model model) {
        model.addAttribute("available_simcards", simcardService.findByStatus(Status.AVAILABLE));
        return "sale";
    }

}
