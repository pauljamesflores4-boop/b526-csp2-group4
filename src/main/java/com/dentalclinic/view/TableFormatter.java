
package com.dentalclinic.view;

import java.util.ArrayList;
import java.util.List;

public class TableFormatter {

    public static class ConsoleColors {

        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";

        private ConsoleColors() {
        }
    }

    private TableFormatter() {
    }

    public static void printTable(
            String title,
            String[] headers,
            List<String[]> rows,
            int[] widths) {

        System.out.println();

        printBlueLine("=".repeat(getTableWidth(widths)));
        printBlueLine(center(title, getTableWidth(widths)));
        printBlueLine("=".repeat(getTableWidth(widths)));

        printBorder(widths);
        printHeaderRow(headers, widths);
        printBorder(widths);

        if (rows == null || rows.isEmpty()) {

            System.out.println(
                    ConsoleColors.WHITE
                            + center("No records found.", getTableWidth(widths))
                            + ConsoleColors.RESET
            );

        } else {

            for (String[] row : rows) {
                printRow(row, widths);
            }
        }

        printBorder(widths);

        System.out.println(
                ConsoleColors.WHITE
                        + "Total Records: "
                        + (rows == null ? 0 : rows.size())
                        + ConsoleColors.RESET
        );

        System.out.println();
    }

    private static void printBorder(int[] widths) {

        System.out.print(ConsoleColors.BLUE + "+");

        for (int width : widths) {
            System.out.print("-".repeat(width + 2));
            System.out.print("+");
        }

        System.out.println(ConsoleColors.RESET);
    }

    private static void printHeaderRow(
            String[] values,
            int[] widths) {

        printFormattedRow(values, widths, true);
    }

    private static void printRow(
            String[] values,
            int[] widths) {

        printFormattedRow(values, widths, false);
    }

    private static void printFormattedRow(
            String[] values,
            int[] widths,
            boolean header) {

        List<List<String>> wrappedColumns = new ArrayList<>();
        int maxLines = 1;

        for (int i = 0; i < widths.length; i++) {

            String value = i < values.length && values[i] != null
                    ? values[i]
                    : "";

            List<String> lines = wrapText(value, widths[i]);

            wrappedColumns.add(lines);
            maxLines = Math.max(maxLines, lines.size());
        }

        String color = header
                ? ConsoleColors.BLUE
                : ConsoleColors.WHITE;

        for (int line = 0; line < maxLines; line++) {

            System.out.print(color + "|");

            for (int column = 0; column < widths.length; column++) {

                List<String> lines = wrappedColumns.get(column);

                String value = line < lines.size()
                        ? lines.get(line)
                        : "";

                System.out.printf(
                        " %-" + widths[column] + "s |",
                        value
                );
            }

            System.out.println(ConsoleColors.RESET);
        }
    }

    private static List<String> wrapText(
            String text,
            int width) {

        List<String> lines = new ArrayList<>();

        if (text == null || text.isEmpty()) {
            lines.add("");
            return lines;
        }

        String[] words = text.trim().split("\\s+");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {

            if (currentLine.length() == 0) {

                while (word.length() > width) {
                    lines.add(word.substring(0, width));
                    word = word.substring(width);
                }

                currentLine.append(word);

            } else if (currentLine.length() + 1 + word.length() <= width) {

                currentLine.append(" ").append(word);

            } else {

                lines.add(currentLine.toString());
                currentLine.setLength(0);

                while (word.length() > width) {
                    lines.add(word.substring(0, width));
                    word = word.substring(width);
                }

                currentLine.append(word);
            }
        }

        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }

        return lines;
    }

    private static void printBlueLine(String text) {

        System.out.println(
                ConsoleColors.BLUE + text + ConsoleColors.RESET
        );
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
