package com.shambhu.ratekeeper.controller;

import com.shambhu.ratekeeper.dto.RateDTO;
import com.shambhu.ratekeeper.dto.RateRequest;
import com.shambhu.ratekeeper.service.RateService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rates") @RequiredArgsConstructor
public class RateController {

    private final RateService rateService;

    @PostMapping
    public RateDTO add(@RequestBody RateRequest req, @AuthenticationPrincipal
        User user){
        return rateService.addOrUpdate(req, user.getUsername());
    }

    @GetMapping("/history")
    public List<RateDTO> history(@RequestParam Long itemId,
                                 @RequestParam @DateTimeFormat(iso =
                                         DateTimeFormat.ISO.DATE) LocalDate from,
                                 @RequestParam @DateTimeFormat(iso =
                                         DateTimeFormat.ISO.DATE) LocalDate to){
        return rateService.history(itemId, from, to);
    }

    @GetMapping("/date/{date}")
    public List<RateDTO> onDate(@PathVariable @DateTimeFormat(iso =
            DateTimeFormat.ISO.DATE) LocalDate date){
        return rateService.onDate(date);
    }
    
    @GetMapping("/latest")
    public List<RateDTO> latest(){ return rateService.latestPerItem(); }
}

