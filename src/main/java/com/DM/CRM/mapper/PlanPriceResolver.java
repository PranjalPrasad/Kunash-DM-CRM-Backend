package com.DM.CRM.mapper;

import com.DM.CRM.entity.PlanPrice;
import com.DM.CRM.exception.NotFoundException;
import com.DM.CRM.repository.PlanPriceRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Finds the price of a plan on a given date. The newest price that has already started wins.
 * A date before the first price (a back-dated client start) uses the first price.
 * Invoices (Step 15) call this too, so every module reads prices the same way.
 */
@Component
public class PlanPriceResolver {

    private final PlanPriceRepository priceRepository;

    public PlanPriceResolver(PlanPriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    public PlanPrice priceAt(Long planId, LocalDate date) {
        return priceRepository.findFirstByPlanIdAndEffectiveFromLessThanEqualOrderByEffectiveFromDesc(planId, date)
                .or(() -> priceRepository.findFirstByPlanIdOrderByEffectiveFromAsc(planId))
                .orElseThrow(() -> new NotFoundException("This plan has no price"));
    }

    /** The next price change that starts after the given date. */
    public Optional<PlanPrice> upcomingAfter(Long planId, LocalDate date) {
        return priceRepository.findFirstByPlanIdAndEffectiveFromGreaterThanOrderByEffectiveFromAsc(planId, date);
    }
}
