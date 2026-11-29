package com.example.backend.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Body for POST /booking/{email}/{id}. `month` is 0-based, as sent by the JS frontend. */
@Getter
@Setter
@NoArgsConstructor
public class BookingRequest {
    private DatePart st;
    private DatePart en;
    private Integer nights;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class DatePart {
        private int date;
        private int month;
        private int year;

        /** dd-MM-yyyy, converting the 0-based month. */
        public String format() {
            return String.format("%02d-%02d-%d", date, month + 1, year);
        }
    }
}
