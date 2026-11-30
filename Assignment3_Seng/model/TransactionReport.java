//FR-06
//Rental and Sales Reports

package model;

import java.time.LocalDate;
import java.util.Map;

public class TransactionReport {

    private static LocalDate convertDate(Date date) {
        if (date == null) {
            return null;
        }

        return LocalDate.of(
            date.getYear(),
            date.getMonth(),
            date.getDay()
        );
    }

    // Checks whether a rental agreement is still active.
    private static boolean isAgreementActive(RentalAgreement agreement) {
        if (agreement == null) {
            return false;
        }

        LocalDate endDate = convertDate(
            agreement.getContractEndDate()
        );

        // An agreement without an end date is treated as active.
        if (endDate == null) {
            return true;
        }

        return !endDate.isBefore(LocalDate.now());
    }

    public static String transactionReport(RealEstateCompany company) {

        if (company == null) {
            return "Company information is unavailable.";
        }

        StringBuilder report = new StringBuilder();

        report.append("*** TRANSACTION REPORT ***\n\n");

        Map<String, RentalAgreement> agreements =
            company.getRentalAgreement();

        if (agreements == null || agreements.isEmpty()) {

            report.append(
                "No rental transactions have been recorded.\n"
            );

        } else {

            report.append("Total rental transactions: ")
                  .append(agreements.size())
                  .append("\n\n");

            for (Map.Entry<String, RentalAgreement> entry
                    : agreements.entrySet()) {

                RentalAgreement agreement = entry.getValue();

                if (agreement == null) {
                    continue;
                }

                report.append("------------------------------\n");

                report.append("Agreement ID: ")
                      .append(entry.getKey())
                      .append("\n");

                report.append("Tenant ID: ")
                      .append(agreement.getTenantID())
                      .append("\n");

                report.append("Contract End Date: ")
                      .append(agreement.getContractEndDate())
                      .append("\n");

                report.append("Status: ")
                      .append(
                          isAgreementActive(agreement)
                              ? "Active"
                              : "Expired"
                      )
                      .append("\n");
            }
        }

        report.append("\n------------------------------\n");

        report.append(
            "Completed sales are not included because the company "
            + "does not currently store completed sales in a collection.\n"
        );

        report.append("------------------------------\n");

        return report.toString();
    }
}
