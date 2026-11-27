package com.douglas.utils;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.douglas.enums.MesFiscalType;
import com.douglas.manager.user.DefaultUserManager;
import com.douglas.repository.InvoiceCycleRepository;

@Component
public class DateUtils {

    public static final DateTimeFormatter ddMMyyyy = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public static final DateTimeFormatter yyyyMMdd = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    LocalDate startPeriodDate = null;
    LocalDate endPeriodDate = null;

    private final InvoiceCycleRepository invoiceCycleRepository;
    private final DefaultUserManager defaultUserManager;

    DateUtils(InvoiceCycleRepository invoiceCycleRepository, DefaultUserManager defaultUserManager) {
        this.invoiceCycleRepository = invoiceCycleRepository;
        this.defaultUserManager = defaultUserManager;
    }

    public LocalDate currentDate() {
        LocalDate data = LocalDate.now();

        return data;
    }

    public static String dateConverterDMY(int day, int month, int year) {

        String date = LocalDate.of(year, month, day).format(ddMMyyyy);

        return date;
    }

    public List<LocalDate> startEndDate() {
        Integer openingDay = invoiceCycleRepository.findByUser(defaultUserManager.getLoggedUser()).get(0)
                .getOpeningDay();

        LocalDate currentDate = currentDate();

        if (currentDate.getDayOfMonth() < openingDay) {
            startPeriodDate = LocalDate.of(currentDate.getYear(), currentDate.getMonth().minus(1), openingDay);
        } else {
            startPeriodDate = LocalDate.of(currentDate.getYear(), currentDate.getMonth(), openingDay);
        }

        endPeriodDate = startPeriodDate.plusMonths(1);

        List<LocalDate> list = new ArrayList<>();

        list.add(startPeriodDate);
        list.add(endPeriodDate);

        return list;
    }

    public Boolean isBetween(LocalDate date) {
        List<LocalDate> dateList = startEndDate();

        if (date.isBefore(dateList.get(1)) && date.isAfter(dateList.get(0))) {

            return true;
        }

        return false;
    }

    public List<Integer> fiscalDate() {

        List<Integer> monthAndYear = new ArrayList<>();

        LocalDate date = LocalDate.now();

        Integer openingDay = invoiceCycleRepository.findByUser_Id(defaultUserManager.getLoggedUserid()).getFirst()
                .getOpeningDay();

        if (date.getDayOfMonth() >= openingDay) {
            monthAndYear.add(date.getMonthValue());
        } else if (date.getDayOfMonth() < openingDay) {
            monthAndYear.add(date.getMonth().minus(1).getValue());
        }

        if (date.getMonth()==Month.JANUARY && date.getDayOfMonth() < openingDay) {
            monthAndYear.add(date.getYear()-1);
        }else
            monthAndYear.add(date.getYear());

        return monthAndYear;
    }

    public MesFiscalType currentFiscalMonth(){

        LocalDate date = LocalDate.now();
        Integer fiscalMonth = null;

        if (date.getDayOfMonth()<13) {
            fiscalMonth = date.getMonthValue()-1;
        }else{
            fiscalMonth = date.getMonthValue();
        }

        return MesFiscalType.fromId(fiscalMonth);
    }

    public Integer currentFiscalYear(){

        LocalDate date = LocalDate.now();

        if (date.getMonthValue() == 1 && date.getDayOfMonth() < 13) {
            return date.getYear()-1;
        }else{
            return date.getYear();
        }

    }

}
