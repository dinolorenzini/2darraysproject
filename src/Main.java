import java.util.Scanner;

public class Main {
    //Row: Price per year | Column: RAM capacities
    public static int[] years = {2020, 2021, 2022, 2023, 2024, 2025, 2026}; // x
    public static String[] capacities = {"2GB", "4GB", "8GB", "16GB", "32GB", "64GB", "128GB", "256GB"}; // y
    public static int[] capacityGb = {2, 4, 8, 16, 32, 64, 128, 256};
    public static int[][] ramPrices = {
            //2020  2021  2022  2023  2024  2025  2026
            {  12,   12,   10,    9,    8,    8,   15 },  // 2GB
            {  20,   22,   18,   14,   12,   12,   40 },  // 4GB
            {  32,   38,   28,   22,   20,   20,   70 },  // 8GB
            {  60,   70,   55,   60,   55,   55,  220 },  // 16GB
            { 100,  135,  100,  120,   95,  100,  450 },  // 32GB
            { 210,  260,  165,  280,  200,  190,  950 },  // 64GB
            { 450,  550,  380,  500,  380,  330, 3400 },  // 128GB
            {1200, 1300, 1000, 1000,  850,  800, 7000 }   // 256GB
    };
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("RAM Prices - Data Analysis\n\"help\" for command list.");
        while (ramPrices[1][2] != 3) {
            System.out.print("> ");
            cmd(in.nextLine());
        }
    }

    /**
     * A helper for inputted commands.
     * @param cmd The inputted command
     */
    public static void cmd(String cmd) {
        String helpString = "RAM Prices commands\n" +
                "help - Prints all commands you can use in this app\n" +
                "credits - Shows credits for this application (added for fun)\n" +
                "table - Prints out all RAM price data the application has\n" +
                "aiboom - Prints out the years that each RAM price increased the most, and when\n" +
                "value - Prints out the price per gigabyte for RAM, per year\n";
        

        switch (cmd) {
            case "table":
                showData();
                break;
            case "help":
                System.out.println(helpString);
                break;
            case "aiboom":
                aiboom();
                break;
            case "value":
                value();
                break;
            case "credits":
                System.out.println("Developed & Designed by Dino Lorenzini");
                break;
            default:
                System.out.println("Sorry, I don't understand that command. Use the help command to see all available commands.");
                break;
                

        }
    }

    /**
     * Helper command for charts
     * A helper command, so not counted towards total method count.
     */
    public static void modelChartHelper(String ramPrices) {
        // init vars
        int max = 0;
        int pipe = max + 3;
        // find maximum string for our pipe
        for (String ram : capacities) {
            if (max < ram.length()) {
                max = ram.length();
                pipe = max + 3;
            }
        }
        
        System.out.print(ramPrices); // print out ram prices
        // now need to print out the amount of spaces to the pipe (pipe - carModel.length)
        for (int i = 0; i < (pipe - ramPrices.length()); i++) {
            System.out.print(" ");
        }
        System.out.print("| ");

    }
    /**
     * Shows data in a table-based format
     * The `table` command
     */
    public static void showData() {
        int colLen = 8;
        System.out.println("RAM     | 2020    | 2021   | 2022   | 2023   | 2024   | 2025   | 2026   |");
        // show x axis
        for (int r = 0; r < ramPrices.length; r++) {
            modelChartHelper(capacities[r]);
            for (int c = 0; c < ramPrices[r].length; c++) {
                // Print cell, then add spaces to seperate
                String cell = " $" + ramPrices[r][c];
                int cellLen = cell.length();
                System.out.print(cell);
                for (int i = 0; i < colLen - cellLen; i++) {
                    System.out.print(" ");
                }
                System.out.print("|");
            }
            System.out.println();
        }
    }

    /**
     * Shows the biggest changes in RAM Prices, and which year.
     * The aiboom command
     */
    public static void aiboom() {
        int change = 0;
        int col = 0;
        for (int r = 0; r < ramPrices.length; r++) {
            modelChartHelper(capacities[r]); // Prints our capacities
            for (int c = 1; c < ramPrices[r].length; c++) {
                int diff = ramPrices[r][c] - ramPrices[r][c - 1];
                // We need to show the largest change
                if (diff > change) {
                    change = diff;
                    col = c;
                }
            }
            System.out.println("Increased $" + change + " in " + years[col]);
            change = 0;
            col = 0;
        }
    }

    /**
     * Show Price per gigabyte for each year
     * Command: value
    */
    public static void value() {
        int colLen = 8;
        System.out.println("Price/GB| 2020    | 2021   | 2022   | 2023   | 2024   | 2025   | 2026   |");
        // show x axis
        for (int r = 0; r < ramPrices.length; r++) {
            modelChartHelper(capacities[r]);
            for (int c = 0; c < ramPrices[r].length; c++) {
                // Print cell, then add spaces to seperate
                String cell = " $" + (ramPrices[r][c] / capacityGb[r]) + "/gb";
                int cellLen = cell.length();
                System.out.print(cell);
                for (int i = 0; i < colLen - cellLen; i++) {
                    System.out.print(" ");
                }
                System.out.print("|");
            }
            System.out.println();
        }
    }



}
