package org.simcard.controller;



import lombok.RequiredArgsConstructor;
import org.simcard.dto.SimcardDto;
import org.simcard.service.SimcardService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/simcards")
@RequiredArgsConstructor
public class SimcardController {

    private final SimcardService service;

    @PostMapping
    public ResponseEntity create(@RequestBody SimcardDto dto) {
        return (ResponseEntity) ResponseEntity.ok();
    }

    @GetMapping
    public ResponseEntity<List<SimcardDto>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
