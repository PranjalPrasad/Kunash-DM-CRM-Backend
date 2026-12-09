package com.DM.CRM.util;

import com.DM.CRM.entity.ExperimentVariant;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Suggests the winning variant of an experiment. It is only a suggestion: a person always confirms it.
 * Rule: every variant needs at least MIN_IMPRESSIONS impressions, otherwise there is too little data.
 * When at least two variants have leads, the lowest cost per lead wins. Otherwise the highest click rate wins.
 * A tie gives no suggestion.
 */
public final class WinnerSuggester {

    public static final long MIN_IMPRESSIONS = 100;

    private WinnerSuggester() {
    }

    public static Optional<Long> suggest(List<ExperimentVariant> variants) {
        if (variants == null || variants.size() < 2) {
            return Optional.empty();
        }
        for (ExperimentVariant variant : variants) {
            if (variant.getImpressions() < MIN_IMPRESSIONS) {
                return Optional.empty();
            }
        }
        long withLeads = variants.stream().filter(v -> v.getLeads() > 0).count();
        if (withLeads >= 2) {
            return best(variants, true);
        }
        return best(variants, false);
    }

    private static Optional<Long> best(List<ExperimentVariant> variants, boolean byCostPerLead) {
        ExperimentVariant best = null;
        BigDecimal bestScore = null;
        boolean tie = false;
        for (ExperimentVariant variant : variants) {
            if (byCostPerLead && variant.getLeads() <= 0) {
                continue;
            }
            BigDecimal score = byCostPerLead
                    ? MetricsMath.costPerLead(variant.getSpend(), variant.getLeads())
                    : MetricsMath.ctr(variant.getClicks(), variant.getImpressions());
            if (bestScore == null) {
                best = variant;
                bestScore = score;
                continue;
            }
            int compare = score.compareTo(bestScore);
            boolean better = byCostPerLead ? compare < 0 : compare > 0;
            if (better) {
                best = variant;
                bestScore = score;
                tie = false;
            } else if (compare == 0) {
                tie = true;
            }
        }
        if (best == null || tie) {
            return Optional.empty();
        }
        return Optional.of(best.getId());
    }
}
