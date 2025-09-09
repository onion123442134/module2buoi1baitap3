import java.util.Scanner;

public class ReadNumberToWords {
    public static String oneDigit(int n) {
        switch (n) {
            case 0:
                return "zero";
            case 1:
                return "one";
            case 2:
                return "two";
            case 3:
                return "three";
            case 4:
                return "four";
            case 5:
                return "five";
            case 6:
                return "six";
            case 7:
                return "seven";
            case 8:
                return "eight";
            case 9:
                return "nine";
        }
        return "";
    }

    public static String teenNumber(int n) {
        switch (n) {
            case 10:
                return "ten";
            case 11:
                return "eleven";
            case 12:
                return "twelve";
            case 13:
                return "thirteen";
            case 14:
                return "fourteen";
            case 15:
                return "fifteen";
            case 16:
                return "sixteen";
            case 17:
                return "seventeen";
            case 18:
                return "eighteen";
            case 19:
                return "nineteen";
        }
        return "";
    }

    public static String tensNumber(int n) {
        switch (n) {
            case 2:
                return "twenty";
            case 3:
                return "thirty";
            case 4:
                return "forty";
            case 5:
                return "fifty";
            case 6:
                return "sixty";
            case 7:
                return "seventy";
            case 8:
                return "eighty";
            case 9:
                return "ninety";
        }
        return "";
    }

    public static String twoDigit(int n) {
        if (n < 10) {
            return oneDigit(n);
        } else if (n < 20) {
            return teenNumber(n);
        } else {
            int tens = n / 10;
            int ones = n % 10;
            if (ones == 0) {
                return tensNumber(tens);
            } else {
                return tensNumber(tens) + " " + oneDigit(ones);
            }
        }
    }

    public static String threeDigit(int n) {
        int hundreds = n / 100;
        int remainder = n % 100;
        String result = oneDigit(hundreds) + " hundred";

        if (remainder != 0) {
            result += " and " + twoDigit(remainder);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên (0 - 999): ");
        int number = sc.nextInt();
        if (number < 0 || number > 999) {
            System.out.println("không thể");
        } else if (number < 10) {
            System.out.println(oneDigit(number));
        } else if (number < 100) {
            System.out.println(twoDigit(number));
        } else {
            System.out.println(threeDigit(number));
        }
    }
}