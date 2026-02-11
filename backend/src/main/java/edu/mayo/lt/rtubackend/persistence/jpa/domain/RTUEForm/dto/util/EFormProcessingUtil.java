package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util;


import lombok.extern.slf4j.Slf4j;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

@Slf4j
public final class EFormProcessingUtil {

    public static boolean convertToBoolean(String boolKey) {
        if (boolKey != null)
            if ("yes".equalsIgnoreCase(boolKey)) {
                return true;
            } else if ("no".equalsIgnoreCase(boolKey)) {
                return false;
            } else
                return Boolean.parseBoolean(boolKey); // Java 5 only
        else
            return false;
    }

    public static Date parseDate(String dateStr) {
        DateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        try {
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            log.debug("Date parsing failed ({})", e.getMessage());
            return null;
        }
    }

    public static Instant parseDateToInstant(String dateStr) {
        if (dateStr == null) {
            log.debug("Date parsing failed (input is null)");
            return null;
        }
        DateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        try {
            Date date = sdf.parse(dateStr);
            return date.toInstant();
        } catch (ParseException e) {
            log.debug("Date parsing failed ({})", e.getMessage());
            return null;
        }
    }

}
