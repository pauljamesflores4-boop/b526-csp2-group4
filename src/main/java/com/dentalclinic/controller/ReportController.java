package com.dentalclinic.controller;

import com.dentalclinic.service.ReportService;
import com.dentalclinic.view.ReportView;
import java.time.LocalDate;
import java.time.YearMonth;


public class ReportController {

    private final ReportService reportService;
    private final ReportView reportView;

    public ReportController(
            ReportService reportService,
            ReportView reportView) {

        this.reportService = reportService;
        this.reportView = reportView;
    }

    public void manageReports() {
        int choice;

        do {
            reportView.displayReportMenu();
            choice = reportView.getMenuChoice();

            switch (choice) {
                case 1:
                    displayDailyAppointments();
                    break;
                case 2:
                    displayMonthlyAppointments();
                    break;
                case 3:
                    displayTotalPatients();
                    break;
                case 4:
                    displayTotalRevenue();
                    break;
                case 5:
                    displayTotalUnpaidBalance();
                    break;
                case 6:
                    displayMostUsedServices();
                    break;
                case 0:
                    break;

                default:
                    reportView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }

        } while (choice != 0);
    }

    private void displayDailyAppointments() {
        LocalDate date = reportView.getReportDate();

        if (date == null) {
            reportView.displayErrorMessage(
                    "Invalid report date."
            );
            return;
        }
        reportView.displayAppointmentReport(
                reportService.getDailyAppointments(date)
        );
    }
    private void displayMonthlyAppointments() {
        YearMonth month = reportView.getReportMonth();

        if (month == null) {
            reportView.displayErrorMessage(
                    "Invalid report month."
            );
            return;
        }
        reportView.displayAppointmentReport(
                reportService.getMonthlyAppointments(month)
        );
    }

    private void displayTotalPatients() {
        int totalPatients = reportService.getTotalPatients();

        reportView.displayTotalPatients(totalPatients);
    }
    private void displayTotalRevenue() {
        LocalDate[] dateRange = reportView.getDateRange();

        if (dateRange == null) {
            reportView.displayErrorMessage(
                    "Invalid date range."
            );
            return;
        }
        reportView.displayRevenueReport(
                reportService.getTotalRevenue(
                        dateRange[0],
                        dateRange[1]
                )
        );
    }

    private void displayTotalUnpaidBalance() {
        reportView.displayFinancialSummary(
                LocalDate.now(),
                reportService.getTotalInvoicedAmount(),
                reportService.getTotalPaymentsReceived(),
                reportService.getTotalUnpaidBalance()
        );
    }

    private void displayMostUsedServices() {
        reportView.displayMostUsedServices(
                reportService.getMostUsedDentalServices()
        );
    }
}
