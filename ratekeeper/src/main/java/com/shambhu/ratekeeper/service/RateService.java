package com.shambhu.ratekeeper.service;

import com.shambhu.ratekeeper.domain.entity.Item;
import com.shambhu.ratekeeper.domain.entity.Rate;
import com.shambhu.ratekeeper.dto.*;
import com.shambhu.ratekeeper.domain.repository.RateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.*;
@Service
@RequiredArgsConstructor
public class RateService {

    private final RateRepository rateRepo;
    private final ItemService itemService;


    @Transactional
    public RateDTO addOrUpdate(RateRequest req, String username){
        Item item = itemService.getById(req.getItemId());
        Optional<Rate> existing =
                rateRepo.findByItemIdAndRateDateBetween(item.getId(), req.getDate(),
                        req.getDate()).stream().findFirst();
        Rate r = existing.orElseGet(() ->
                Rate.builder().item(item).rateDate(req.getDate()).build());
        r.setRate(req.getRate());
        r.setSource(req.getSource());
        r.setNotes(req.getNotes());
        r.setAddedBy(username);
        Rate saved = rateRepo.save(r);
        return toDTO(saved);
    }


    public List<RateDTO> history(Long itemId, LocalDate from, LocalDate to){
        return rateRepo.findByItemIdAndRateDateBetween(itemId, from,
                to).stream().map(this::toDTO).toList();
    }


    public List<RateDTO> onDate(LocalDate date){
        return rateRepo.findByRateDate(date).stream().map(this::toDTO).toList();
    }


    public List<RateDTO> latestPerItem(){
        List<Item> items = new ArrayList<>();
// simple fetch through ItemService
// (could inject ItemRepository directly or expose a list method)
// Using reflection to reuse list()
        return itemService.list().stream().map(dto ->
                        itemService.getById(dto.getId()))
                .map(item -> rateRepo.findTopByItemOrderByRateDateDesc(item).orElse(null))
                .filter(Objects::nonNull).map(this::toDTO).toList();
    }

    private RateDTO toDTO(Rate r){
        return RateDTO.builder()
                .id(r.getId())
                .itemId(r.getItem().getId())
                .itemName(r.getItem().getName())
                .date(r.getRateDate())
                .rate(r.getRate())
                .source(r.getSource())
                .notes(r.getNotes())
                .addedBy(r.getAddedBy())
                .build();
    }
}

