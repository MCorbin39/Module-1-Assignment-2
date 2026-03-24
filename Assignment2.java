import java.util.Scanner;

public class Exercise06_31 {

    // Return true if number is valid
    public static boolean isValid(long number) {
        return (getSize(number) >= 13 && getSize(number) <= 16) &&
               (prefixMatched(number, 4) || prefixMatched(number, 5) ||
                prefixMatched(number, 37) || prefixMatched(number, 6)) &&
               ((sumOfDoubleEvenPlace(number) + sumOfOddPlace(number)) % 10 == 0);
    }

    // Result from step #2
    public static int sumOfDoubleEvenPlace(long number) {
        int sum = 0;
        number /= 10; // start from second digit from right

        while (number > 0) {
            int digit = (int)(number % 10);
            sum += getDigit(digit * 2);
            number /= 100; // move two digits left
        }

        return sum;
    }

    // Return number if single digit, otherwise return the sum
    public static int getDigit(int number) {
        if (number < 10)
            return number;
        else
            return number / 10 + number % 10;
    }

    // Return the sum of odd-place digits
    public static int sumOfOddPlace(long number) {
        int sum = 0;

        while (number > 0) {
            sum += (int)(number % 10);
            number /= 100; // Skip one digit each time
        }

        return sum;
    }

    // Return true if the number d is a prefix for number
    public static boolean prefixMatched(long number, int d) {
        return getPrefix(number, getSize(d)) == d;
    }

    // Return the number of digits in d
    public static int getSize(long d) {
        int count = 0;
        while (d > 0) {
            count++;
            d /= 10;
        }
        return count;
    }

    // Return the first k digits from number
    public static long getPrefix(long number, int k) {
        int size = getSize(number);
        if (size > k) {
            for (int i = 0; i < size - k; i++) {
                number /= 10;
            }
        }
        return number;
    }
    // Main method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a credit card number: ");
        long number = input.nextLong();

        if (isValid(number))
            System.out.println(number + " is valid");
        else
            System.out.println(number + " is invalid");
    }
}