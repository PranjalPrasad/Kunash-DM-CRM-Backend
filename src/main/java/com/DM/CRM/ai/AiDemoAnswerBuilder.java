package com.DM.CRM.ai;

import com.DM.CRM.dto.responseDto.MetricsSummaryResponse;
import com.DM.CRM.util.IndianNumberFormat;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Locale;

/**
 * The answer in demo mode (app.provider.ai=demo): no AI is called. It is a plain summary of the numbers (totals,
 * biggest spend, most leads, lowest cost per lead), so the screen is useful before the Gemini key arrives.
 * It does not try to answer the question, and it says so.
 */
@Component
public class AiDemoAnswerBuilder {

    public String build(AiContext context) {
        StringBuilder out = new StringBuilder();
        out.append("AI is switched off (demo mode), so this is a summary of the numbers, not an answer to your question.\n");
        out.append(context.scopeLabel()).append(", ").append(context.from()).append(" to ").append(context.to()).append(":\n");
        MetricsSummaryResponse t = context.totals();
        if (context.campaigns().isEmpty() && t.spend().signum() == 0) {
            out.append("There are no numbers saved for this period.");
            return out.toString();
        }
        out.append("Spend ").append(rs(t.spend())).append(", ").append(count(t.leads())).append(" leads, cost per lead ")
                .append(rs(t.costPerLead())).append(", CTR ").append(t.ctr()).append("%.\n");

        AiCampaignLine topSpend = null;
        AiCampaignLine topLeads = null;
        AiCampaignLine cheapest = null;
        for (AiCampaignLine line : context.campaigns()) {
            if (topSpend == null || line.spend().compareTo(topSpend.spend()) > 0) {
                topSpend = line;
            }
            if (line.leads() > 0 && (topLeads == null || line.leads() > topLeads.leads())) {
                topLeads = line;
            }
            if (line.leads() > 0 && (cheapest == null || line.costPerLead().compareTo(cheapest.costPerLead()) < 0)) {
                cheapest = line;
            }
        }
        if (topSpend != null) {
            out.append("Highest spend: ").append(AiPromptBuilder.clean(topSpend.name(), 80)).append(" (").append(rs(topSpend.spend())).append(").\n");
        }
        if (topLeads != null) {
            out.append("Most leads: ").append(AiPromptBuilder.clean(topLeads.name(), 80)).append(" (").append(count(topLeads.leads())).append(").\n");
        }
        if (cheapest != null) {
            out.append("Lowest cost per lead: ").append(AiPromptBuilder.clean(cheapest.name(), 80)).append(" (").append(rs(cheapest.costPerLead())).append(").");
        }
        return out.toString().trim();
    }

    private static String rs(BigDecimal amount) {
        return "Rs. " + IndianNumberFormat.money(amount);
    }

    private static String count(long value) {
        return String.format(Locale.ENGLISH, "%,d", value);
    }
}