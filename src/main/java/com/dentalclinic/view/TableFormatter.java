
package com.dentalclinic.view;

import java.util.List;

public class TableFormatter {

    private TableFormatter() {
        // Utility class
    }

    public static void printTable(
            String title,
            String[] headers,
            List<String[]> rows,
            int[] widths) {

        System.out.println();
        System.out.println("=".repeat(getTableWidth(widths)));
        System.out.println(center(title, getTableWidth(widths)));
        System.out.println("=".repeat(getTableWidth(widths)));

        printBorder(widths);
        printRow(headers, widths);
        printBorder(widths);

        if (rows == null || rows.isEmpty()) {
            System.out.println(center("No records found.", getTableWidth(widths)));
        } else {
            for (String[] row : rows) {
                printRow(row, widths);
            }
        }

        printBorder(widths);
        System.out.println("Total Records: "
                + (rows == null ? 0 : rows.size()));
        System.out.println();
    }

    private static void printBorder(int[] widths) {
        System.out.print("+");
        for (int width : widths) {
            System.out.print("-".repeat(width + 2));
            System.out.print("+");
        }
        System.out.println();
    }

    private static void printRow(String[] values, int[] widths) {
        System.out.print("|");

        for (int i = 0; i < widths.length; i++) {
            String value = i < values.length && values[i] != null
                    ? values[i]
                    : "";

            if (value.length() > widths[i]) {
                value = value.substring(0, widths[i] - 3) + "...";
            }

            System.out.printf(" %-" + widths[i] + "s |", value);
        }

        System.out.println();
    }

    private static String center(String text, int width) {
        if (text.length() >= width) {
            return text;
        }

        int left = (width - text.length()) / 2;
        return " ".repeat(left) + text;
    }

    private static int getTableWidth(int[] widths) {
        int total = 1;

        for (int width : widths) {
            total += width + 3;
        }

        return total;
    }
}
