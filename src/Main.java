public class Main {
    public static void main(String[] args) {
        // example 2d arrays provided free of charge by google gemini
        int[][] intArray = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        double[][] doubleArray = {
                {1.3, 2.4, 3.0},
                {4.7, 5.1, 6.8},
                {7.2, 8.9, 9.5}
        };
        String[][] stringArray = {
                {"Apple", "Banana", "Cherry"},
                {"Dog", "Elephant", "Fox"},
                {"Red", "Green", "Blue"}
        };

        System.out.println(one(intArray, 2));
        System.out.println(two(intArray, 2));
        System.out.println(three(doubleArray));
        System.out.println(four(stringArray));
        five(intArray); // no return
        six(stringArray);
        seven(stringArray, "#");
        System.out.println(isValidIndex(intArray, 2, 1));
        System.out.println(nine(intArray));
        ten(intArray);
        System.out.println(eleven(stringArray));
        System.out.println(twelve(intArray));
    }
    /**
     * 1) Write a method that takes a 2D array of integers and an integer as parameters. The method
     * should return the sum of the specified row number.
     */
    public static int one(int[][] arr, int row) {
        int sum = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                sum += arr[i][j];
            }
        }
        return sum;
    }
    /**
     * 2) Write a method that takes a 2D array of integers and an integer as parameters. The method
     * should return how many odd numbers are contained in the specified column number.
     */
    public static int two(int[][] arr, int x) {
        int odds = 0;
        for (int[] ints : arr) {
            if (ints[x] % 2 == 1)
                odds++;

        }
        return odds;
    }

    /**
     * 3) Write a method that calculates the number of elements in a 2D array of doubles. You can assume
     * that all of the rows have the same number of elements. The method should return an integer.
     */
    public static int three(double[][] arr) {
        return arr.length * arr[0].length;
    }

    /**
     * 4) Write a method that checks to see if a 2D array of Strings is square, meaning that it has the
     * same number of columns as it does rows. The method should return true if it is square.
     */
    public static boolean four(String[][] arr) {
        int square = arr.length * arr[0].length;
        int real = 0;
        for (String[] rows : arr) {
            for (String str : rows) {
                real++;
            }
        }
        return square == real;
    }

    /**
     * 5) Create a method that takes a 2D array of integers as an argument and makes each element a random
     * integer containing the numbers 1 through 10, inclusive. The method should not return anything.
     */
    public static void five(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = (int)((Math.random() * 10) + 1) ;
            }
        }
    }

    /**
     * 6) Create a method that takes a 2D array of Strings as an argument and makes every element in the third
     * column the word “frogurt”. The method should not return anything.
     */
    public static void six(String[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            // i = rows, so lets just edit columns directly
            arr[i][2] = "frogurt";
        }
    }

    /**
     * 7) Create a method that gives every other column in a 2D array of Strings the value “#”. The array and
     * the symbol should be passed in as arguments into the method (The symbol doesn’t necessarily have to
     * be the “#” it can be any String. Assume the columns are of even length. The method should not return
     * anything.
     */
    public static void seven(String[][] arr, String symbol) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j += 2) {
                arr[i][j] = symbol;
            }
        }
    }

    /**
     * 8) Create a method called isValidIndex that takes a 2D array of integers, a row, and a column. It
     * should return true if the row and column exist in the array, otherwise it should return false.
     */
    public static boolean isValidIndex(int[][] arr, int row, int column) {
        if (row >= arr.length && column >= arr[0].length) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * 9) Write a method that takes a 2D array of integers as an argument and returns the sum of the
     * values in the 4 “corners” of the array.
     */
    public static int nine(int[][] arr) {
        int cornerSum = 0;
        cornerSum += arr[0][0];
        cornerSum += arr[arr.length - 1][arr[0].length - 1];
        cornerSum += arr[arr.length - 1][0];
        cornerSum += arr[0][arr[0].length - 1];
        return cornerSum;
    }

    /**
     * 10) Write a method that prints out the middle row of a 2D array of integers. Separate each element
     * with a space. (Assume the array will have an odd number of rows)
     */
    public static void ten(int[][] arr) {
        int middleRow = arr.length / 2;
        for (int j = 0; j < arr[0].length; j++) {
            System.out.print(arr[middleRow][j] + " ");
        }
    }

    /**
     * 11) Write a method that returns true, only if every element in a 2D array of Strings has the word “banana”.
     */
    public static boolean eleven(String[][] arr) {
        boolean banana = true;
        for (String[] rows : arr) {
            for (String col : rows) {
                if (col.contains("banana")) {
                    banana = false;
                }
            }
        }
        return banana;
    }

    /**
     * 12) Write a method that takes a 2D array of integers which adds up the entries in the bottom*left
     * to top*right diagonal. The method should return the sum of these values. (For this method,
     * assume the array is square.)
     */
    public static int twelve(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (i + j == arr.length - 1) {
                    sum += arr[i][j];
                }
            }
        }
        return sum;
    }
}