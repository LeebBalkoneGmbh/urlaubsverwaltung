package org.synyx.urlaubsverwaltung.absence;

import org.springframework.hateoas.RepresentationModel;
import org.synyx.urlaubsverwaltung.application.vacationtype.VacationCategory;
import org.synyx.urlaubsverwaltung.period.DayLength;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import static java.time.format.DateTimeFormatter.ofPattern;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.synyx.urlaubsverwaltung.absence.AbsenceDto.AbsenceType.COMPANY_CLOSURE;
import static org.synyx.urlaubsverwaltung.absence.AbsenceDto.AbsenceType.NO_WORKDAY;
import static org.synyx.urlaubsverwaltung.absence.AbsenceDto.AbsenceType.PUBLIC_HOLIDAY;
import static org.synyx.urlaubsverwaltung.absence.AbsenceDto.AbsenceType.SICK_NOTE;
import static org.synyx.urlaubsverwaltung.absence.AbsenceDto.AbsenceType.VACATION;
import static org.synyx.urlaubsverwaltung.api.RestApiDateFormat.DATE_PATTERN;

/**
 * Represents an absence for a day.
 */
public class AbsenceDto extends RepresentationModel<AbsenceDto> {

    public enum AbsenceType {
        VACATION,
        SICK_NOTE,
        NO_WORKDAY,
        PUBLIC_HOLIDAY,
        COMPANY_CLOSURE
    }

    private final String date;
    private final AbsenceType absenceType;
    private final Long id;
    private final String status;
    private final String absent;
    private final double absentNumeric;
    private final String category;
    private final Long typeId;
<<<<<<< Upstream, based on main
    private final String from;
    private final String to;
=======
    private final String endDateTime;
    private final String startDateTime;
    private final String reason;
>>>>>>> 34689d2 feat: add exact timestamp and reason to absence via api

    AbsenceDto(LocalDate date, DayLength dayLength, AbsencePeriod.RecordInfo recordInfo) {
        this.date = date.format(ofPattern(DATE_PATTERN));
        this.absenceType = toAbsenceTypes(recordInfo.getAbsenceType());
        this.id = recordInfo.getId().orElse(null);
        this.status = recordInfo.getStatus().name();
        this.absent = dayLength.name();
        this.absentNumeric = dayLength.getDuration().doubleValue();
        this.category = recordInfo.getCategory().orElse(null);
        this.typeId = recordInfo.getTypeId().orElse(null);
<<<<<<< Upstream, based on main
        this.from = recordInfo.getPeriod().map(period -> period.startDate().format(ofPattern(DATE_PATTERN))).orElse(null);
        this.to = recordInfo.getPeriod().map(period -> period.endDate().format(ofPattern(DATE_PATTERN))).orElse(null);
=======
        this.endDateTime = null;
        this.startDateTime = null;
        this.reason = null;

        if (VacationCategory.OVERTIME.name().equals(category) && id != null) {
            this.add(linkTo(methodOn(OvertimeAbsenceApiController.class).overtimeAbsence(recordInfo.getPerson().getId(), id)).withRel("overtime"));
        }
    }
    
    AbsenceDto(LocalDate date, DayLength dayLength, AbsencePeriod.RecordInfo recordInfo, ZonedDateTime startDateTime, ZonedDateTime endDateTime, String reason) {
        this.date = date.format(ofPattern(DATE_PATTERN));
        this.absenceType = toAbsenceTypes(recordInfo.getAbsenceType());
        this.id = recordInfo.getId().orElse(null);
        this.status = recordInfo.getStatus().name();
        this.absent = dayLength.name();
        this.absentNumeric = dayLength.getDuration().doubleValue();
        this.category = recordInfo.getCategory().orElse(null);
        this.typeId = recordInfo.getTypeId().orElse(null);
        this.endDateTime = endDateTime != null ? endDateTime.format(DateTimeFormatter.ISO_DATE_TIME) : null;
        this.startDateTime = startDateTime != null ? startDateTime.format(DateTimeFormatter.ISO_DATE_TIME) : null;
        this.reason = reason;
>>>>>>> 34689d2 feat: add exact timestamp and reason to absence via api

        if (VacationCategory.OVERTIME.name().equals(category) && id != null) {
            this.add(linkTo(methodOn(OvertimeAbsenceApiController.class).overtimeAbsence(recordInfo.getPerson().getId(), id)).withRel("overtime"));
        }
    }

    private AbsenceDto.AbsenceType toAbsenceTypes(AbsencePeriod.AbsenceType genericAbsenceType) {
        return switch (genericAbsenceType) {
            case VACATION -> VACATION;
            case SICK -> SICK_NOTE;
            case NO_WORKDAY -> NO_WORKDAY;
            case PUBLIC_HOLIDAY -> PUBLIC_HOLIDAY;
            case COMPANY_CLOSURE -> COMPANY_CLOSURE;
        };
    }

    public String getDate() {
        return date;
    }

    public AbsenceType getAbsenceType() {
        return absenceType;
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getAbsent() {
        return absent;
    }

    public double getAbsentNumeric() {
        return absentNumeric;
    }

    public String getCategory() {
        return category;
    }

    public Long getTypeId() {
        return typeId;
    }

<<<<<<< Upstream, based on main
    /**
     * @return the first day of the whole vacation or sick note, not only of the requested days
     */
    public String getFrom() {
        return from;
    }

    /**
     * @return the last day of the whole vacation or sick note, not only of the requested days
     */
    public String getTo() {
        return to;
=======
    public String getEndDateTime() {
        return endDateTime;
    }

    public String getStartDateTime() {
        return startDateTime;
    }

    public String getReason() {
        return reason;
>>>>>>> 34689d2 feat: add exact timestamp and reason to absence via api
    }
}
