package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.ExportJobResponse;
import com.DM.CRM.dto.responseDto.MetricsSummaryResponse;
import com.DM.CRM.dto.responseDto.ReportCountResponse;
import com.DM.CRM.dto.responseDto.ReportDayRowResponse;
import com.DM.CRM.dto.responseDto.ReportLeadSummaryResponse;
import com.DM.CRM.dto.responseDto.ReportRowResponse;
import com.DM.CRM.dto.responseDto.ReportScheduleResponse;
import com.DM.CRM.entity.Campaign;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.ExportJob;
import com.DM.CRM.entity.ReportSchedule;
import com.DM.CRM.enums.LeadSource;
import com.DM.CRM.enums.Platform;
import com.DM.CRM.enums.StageKind;
import com.DM.CRM.repository.CampaignRepository;
import com.DM.CRM.repository.ClientRepository;
import com.DM.CRM.util.MetricsMath;
import com.DM.CRM.util.MoneyUtil;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Query rows and entities to responses, written by hand, for Reports and Dashboard.
 * Rows come from ReportQueryRepository (arrays of numbers). Names of clients and campaigns are read with one query per kind.
 */
@Component
public class ReportMapper {

    private final ClientRepository clientRepository;
    private final CampaignRepository campaignRepository;

    public ReportMapper(ClientRepository clientRepository, CampaignRepository campaignRepository) {
        this.clientRepository = clientRepository;
        this.campaignRepository = campaignRepository;
    }

    // ---------------- report tables

    /** Row layout: [spend, impressions, clicks, leads, conversions]. An empty list gives zeros. */
    public MetricsSummaryResponse toSummary(List<Object[]> rows) {
        Object[] row = rows.isEmpty() ? null : rows.get(0);
        BigDecimal spend = row == null ? MoneyUtil.ZERO : money(row[0]);
        long impressions = row == null ? 0 : whole(row[1]);
        long clicks = row == null ? 0 : whole(row[2]);
        long leads = row == null ? 0 : whole(row[3]);
        long conversions = row == null ? 0 : whole(row[4]);
        return new MetricsSummaryResponse(spend, impressions, clicks, leads, conversions,
                MetricsMath.ctr(clicks, impressions),
                MetricsMath.cpc(spend, clicks),
                MetricsMath.costPerLead(spend, leads),
                MetricsMath.conversionRate(conversions, clicks));
    }

    /** Row layout: [clientId, spend, impressions, clicks, leads, conversions]. */
    public List<ReportRowResponse> toClientRows(List<Object[]> rows) {
        Set<Long> ids = new HashSet<>();
        for (Object[] row : rows) {
            ids.add(((Number) row[0]).longValue());
        }
        Map<Long, String> names = clientNames(ids);
        List<ReportRowResponse> result = new ArrayList<>();
        for (Object[] row : rows) {
            Long id = ((Number) row[0]).longValue();
            result.add(tableRow(id, names.get(id), row));
        }
        return result;
    }

    /** Row layout: [campaignId, spend, impressions, clicks, leads, conversions]. */
    public List<ReportRowResponse> toCampaignRows(List<Object[]> rows) {
        Set<Long> ids = new HashSet<>();
        for (Object[] row : rows) {
            ids.add(((Number) row[0]).longValue());
        }
        Map<Long, String> names = new HashMap<>();
        if (!ids.isEmpty()) {
            for (Campaign campaign : campaignRepository.findAllById(ids)) {
                names.put(campaign.getId(), campaign.getName());
            }
        }
        List<ReportRowResponse> result = new ArrayList<>();
        for (Object[] row : rows) {
            Long id = ((Number) row[0]).longValue();
            result.add(tableRow(id, names.get(id), row));
        }
        return result;
    }

    /** Row layout: [platform, spend, impressions, clicks, leads, conversions]. */
    public List<ReportRowResponse> toPlatformRows(List<Object[]> rows) {
        List<ReportRowResponse> result = new ArrayList<>();
        for (Object[] row : rows) {
            result.add(tableRow(null, ((Platform) row[0]).getLabel(), row));
        }
        return result;
    }

    /** Row layout: [date, spend, impressions, reach, clicks, leads, conversions]. */
    public List<ReportDayRowResponse> toDayRows(List<Object[]> rows) {
        List<ReportDayRowResponse> result = new ArrayList<>();
        for (Object[] row : rows) {
            result.add(dayRow((LocalDate) row[0], row));
        }
        return result;
    }

    /** One row for every day from..to. Days without numbers get zeros. For charts that must not have gaps. */
    public List<ReportDayRowResponse> fillGaps(List<ReportDayRowResponse> rows, LocalDate from, LocalDate to) {
        Map<LocalDate, ReportDayRowResponse> byDate = new HashMap<>();
        for (ReportDayRowResponse row : rows) {
            byDate.put(row.date(), row);
        }
        List<ReportDayRowResponse> result = new ArrayList<>();
        for (LocalDate day = from; !day.isAfter(to); day = day.plusDays(1)) {
            ReportDayRowResponse found = byDate.get(day);
            result.add(found != null ? found
                    : new ReportDayRowResponse(day, MoneyUtil.ZERO, 0, 0, 0, 0, 0, MoneyUtil.ZERO, MoneyUtil.ZERO));
        }
        return result;
    }

    /** byKind rows: [stageKind, count]. bySource rows: [source, count]. */
    public ReportLeadSummaryResponse toLeadSummary(List<Object[]> byKind, List<Object[]> bySource) {
        long open = 0;
        long won = 0;
        long lost = 0;
        for (Object[] row : byKind) {
            StageKind kind = (StageKind) row[0];
            long count = whole(row[1]);
            if (kind == StageKind.OPEN) {
                open += count;
            } else if (kind == StageKind.WON) {
                won += count;
            } else {
                lost += count;
            }
        }
        List<ReportCountResponse> sources = new ArrayList<>();
        for (Object[] row : bySource) {
            sources.add(new ReportCountResponse(((LeadSource) row[0]).getLabel(), whole(row[1])));
        }
        return new ReportLeadSummaryResponse(open + won + lost, open, won, lost, sources);
    }

    // ---------------- schedules and exports

    public ReportScheduleResponse toScheduleResponse(ReportSchedule schedule) {
        return toScheduleResponses(List.of(schedule)).get(0);
    }

    public List<ReportScheduleResponse> toScheduleResponses(List<ReportSchedule> schedules) {
        Set<Long> clientIds = new HashSet<>();
        for (ReportSchedule schedule : schedules) {
            clientIds.add(schedule.getClientId());
        }
        Map<Long, String> names = clientNames(clientIds);
        List<ReportScheduleResponse> result = new ArrayList<>();
        for (ReportSchedule schedule : schedules) {
            result.add(new ReportScheduleResponse(
                    schedule.getId(),
                    schedule.getClientId(),
                    names.get(schedule.getClientId()),
                    schedule.getName(),
                    schedule.getFrequency(),
                    schedule.getFrequency().getLabel(),
                    schedule.getDayOfWeek(),
                    schedule.getDayOfMonth(),
                    schedule.getRange(),
                    schedule.getRange().getLabel(),
                    schedule.getFormat(),
                    schedule.getRecipients(),
                    schedule.isActive(),
                    schedule.getNextRunOn(),
                    schedule.getLastRunAt(),
                    schedule.getCreatedAt()));
        }
        return result;
    }

    public List<ExportJobResponse> toExportResponses(List<ExportJob> jobs) {
        Set<Long> clientIds = new HashSet<>();
        for (ExportJob job : jobs) {
            if (job.getClientId() != null) {
                clientIds.add(job.getClientId());
            }
        }
        Map<Long, String> names = clientNames(clientIds);
        List<ExportJobResponse> result = new ArrayList<>();
        for (ExportJob job : jobs) {
            result.add(new ExportJobResponse(
                    job.getId(),
                    job.getClientId(),
                    job.getClientId() == null ? null : names.get(job.getClientId()),
                    job.getCampaignId(),
                    job.getReportType(),
                    job.getFormat(),
                    job.getPeriodFrom(),
                    job.getPeriodTo(),
                    job.getFileName(),
                    job.getFileSize(),
                    job.getRowCount(),
                    job.getCreatedAt()));
        }
        return result;
    }

    // ---------------- helpers

    /** Names of the clients in one query. Public so the services can name the client of a report. */
    public Map<Long, String> clientNames(Collection<Long> ids) {
        Map<Long, String> names = new HashMap<>();
        if (ids.isEmpty()) {
            return names;
        }
        for (Client client : clientRepository.findAllById(ids)) {
            names.put(client.getId(), client.getName());
        }
        return names;
    }

    private ReportRowResponse tableRow(Long id, String name, Object[] row) {
        BigDecimal spend = money(row[1]);
        long impressions = whole(row[2]);
        long clicks = whole(row[3]);
        long leads = whole(row[4]);
        long conversions = whole(row[5]);
        return new ReportRowResponse(id, name, spend, impressions, clicks, leads, conversions,
                MetricsMath.ctr(clicks, impressions),
                MetricsMath.cpc(spend, clicks),
                MetricsMath.costPerLead(spend, leads),
                MetricsMath.conversionRate(conversions, clicks));
    }

    private ReportDayRowResponse dayRow(LocalDate date, Object[] row) {
        BigDecimal spend = money(row[1]);
        long impressions = whole(row[2]);
        long reach = whole(row[3]);
        long clicks = whole(row[4]);
        long leads = whole(row[5]);
        return new ReportDayRowResponse(date, spend, impressions, reach, clicks, leads, whole(row[6]),
                MetricsMath.ctr(clicks, impressions),
                MetricsMath.costPerLead(spend, leads));
    }

    private static BigDecimal money(Object value) {
        if (value == null) {
            return MoneyUtil.ZERO;
        }
        return MoneyUtil.round(value instanceof BigDecimal decimal ? decimal : new BigDecimal(value.toString()));
    }

    private static long whole(Object value) {
        return value == null ? 0 : ((Number) value).longValue();
    }
}
