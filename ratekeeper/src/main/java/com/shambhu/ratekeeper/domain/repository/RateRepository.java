package com.shambhu.ratekeeper.domain.repository;

import com.shambhu.ratekeeper.domain.entity.Item;
import com.shambhu.ratekeeper.domain.entity.Rate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RateRepository extends JpaRepository<Rate, Long> {
    Optional<Rate> findTopByItemOrderByRateDateDesc(Item item);
    boolean existsByItemAndRateDate(Item item, LocalDate rateDate);
    List<Rate> findByItemIdAndRateDateBetween(Long itemId, LocalDate from,
                                              LocalDate to);
    List<Rate> findByRateDate(LocalDate date);
    @Query("select r from Rate r where r.item.id in :itemIds and r.rateDate= :date")
            List<Rate> findAllForItemsOnDate(@Param("itemIds") List<Long> itemIds,
            @Param("date") LocalDate date);
}

