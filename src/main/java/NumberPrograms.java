public class NumberPrograms {


    public static void main(String[] args) {
        revNumber(1234567);
        isPolindrom(123);
        isArmstrongNumber(153);
        isPrimeNumber(5);
        fibbinaciSeries(10);
        factorialNumberOf(10);
        sumOfDidit(12345);
        countOfDigits(987654321);
        largestNumberNumInDigit(129345);
        swapNumbers(20, 50);
        findEvenOdd(17);

    }

    public static void revNumber(int num) {
        int revNum = 0;
        while (num > 0) {
            revNum = revNum * 10 + num % 10;
            num /= 10;
        }
        System.out.println("After reverse number : " + revNum);
    }

    public static void isPolindrom(int num) {
        int orgNum = num;
        int revNum = 0;
        while (num > 0) {
            revNum = revNum * 10 + num % 10;
            num /= 10;
        }
        if (orgNum == revNum) System.out.println("its a polindrom number : " + orgNum);
        else System.out.println("its 'not' a polindrom number : " + orgNum);
    }

    public static void isArmstrongNumber(int num) {
        int sum = 0;
        int orgNumb = num;
        while (num > 0) {
            int rem = num % 10;
            sum += rem * rem * rem;
            num /= 10;
        }
        if (sum == orgNumb) System.out.println("its a 'Armstrong' number : " + orgNumb);
        else System.out.println("its 'not' a 'Armstrong' number : " + orgNumb);
    }

    public static void isPrimeNumber(int num) {
        if (num <= 1) {
            System.out.println("its 'not' a prime number : " + num);
            return;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                System.out.println("its not a PRIME NUMBER : " + num);
                return;
            }
        }
        System.out.println("its a prime number : " + num);
    }

    public static void fibbinaciSeries(int num) {
        int a = 0;
        int b = 1;
        for (int i = 2; i < num; i++) {
            int c = a + b;
            System.out.print(c + ", ");
            a = b;
            b = c;
        }
        System.out.println();
    }

    public static void factorialNumberOf(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        System.out.println("factorial number : " + fact);
    }

    public static void sumOfDidit(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println("sum of digits : " + sum);
    }

    public static void countOfDigits(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        System.out.println("count of Digits : " + count);
    }

    public static void largestNumberNumInDigit(int num) {
        int max = 0;
        while (num > 0) {
            int rem = num % 10;
            if (rem > max) {
                max = rem;
            }
            num /= 10;
        }
        System.out.println("Max num in Digit : " + max);
    }

    public static void swapNumbers(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a : " + a + " b :" + b);
    }

    public static void findEvenOdd(int num) {
        if (num % 2 == 0) System.out.println("even : " + num);
        else System.out.println("odd : " + num);
    }


}
