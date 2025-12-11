package com.marcuslogan.toolrental.service;

import java.time.LocalDate;

public class HolidayService {

    public boolean isHoliday(LocalDate date) {
        return isObservedIndependenceDay(date) || isLaborDay(date);
    }

    private boolean isObservedIndependenceDay(LocalDate date) {
        int year = date.getYear();
        LocalDate july4 = LocalDate.of(year, 7, 4);
        LocalDate observedJuly4;
        switch (july4.getDayOfWeek()) {
            case SATURDAY:
                observedJuly4 = july4.minusDays(1);
                break;
            case SUNDAY:
                observedJuly4 = july4.plusDays(1);
                break;
            default:
                observedJuly4 = july4;
        }
        return date.equals(observedJuly4);
    }

    private boolean isLaborDay(LocalDate date) {
        int year = date.getYear();
        LocalDate septemberFirst = LocalDate.of(year, 9, 1);
        int dayOfWeekValue = septemberFirst.getDayOfWeek().getValue();
        int daysToAdd = (8 - dayOfWeekValue) % 7;
        LocalDate laborDay = septemberFirst.plusDays(daysToAdd);
        return date.equals(laborDay);
    }
}
