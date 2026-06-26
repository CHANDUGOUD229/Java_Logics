import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Set;

public class ArraysOperation {

    public static void main(String[] args) {
        findMaxNumberInArray(new int[]{8, 97, 65, 44, 33, 55, 667, 34, 544, 54});
        findSmallNumberInArray(new int[]{97, 65, 44, 33, 55, 667, 34, 544, 54});
        reverseArray(new int[]{97, 65, 44, 33, 55, 667, 34, 544, 54});
        sortAnArray(new int[]{97, 65, 44, 33, 55, 667, 34, 544, 54});
        findSumOfArray(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9});
        avgOfAnArray(new int[]{1, 2, 3, 4, 5, 6, 8, 9, 20});
        findDupElementInAnArray(new int[]{1, 2, 3, 2, 5, 1});
        removeDuplicateFromArray(new int[]{1, 2, 3, 2, 5, 1, 5});
        findMissingNumber(new int[]{1, 2, 3, 4, 7, 6, 8});
        findSecondLardValue(new int[]{1, 2, 3, 4, 7, 6, 8});
        findThirdLargeValue(new int[]{1, 2, 3, 4, 7, 6, 8, 34, 43, 54});
        commonElementsInAnArray(new int[]{1, 2, 3, 4, 7, 6, 8, 34, 43, 54}, new int[]{1, 2, 3, 4, 7, 6, 8});
        System.out.println("==============>>>>>USING STREAMS CONCEPTS<<<<<<<<=====================");
        maxArray(new int[]{1, 2, 3, 4, 7, 6, 8});
        minArray(new int[]{1, 2, 3, 4, 7, 6, 8});
        sortArray(new int[]{97, 65, 44, 33, 55, 667, 34, 544, 54});
        evenArray(new int[]{1, 2, 3, 4, 7, 6, 8});
        oddArray(new int[]{97, 65, 44, 33, 55, 667, 34, 544, 54});
        sumOfArray(new int[]{97, 65, 44, 33, 55, 667, 34, 544, 54});





    }

    public static void findMaxNumberInArray(int[] arr) {
        int max = arr[0];
        for (int a : arr) {
            if (a > max) {
                max = a;
            }
        }
        System.out.println("Max Number in Array : " + max);
    }

    public static void findSmallNumberInArray(int[] arr) {
        int min = arr[0];
        for (int a : arr) {
            if (a < min) {
                min = a;
            }
        }
        System.out.println("min value in Array : " + min);
    }

    public static void reverseArray(int[] arr) {
        Arrays.sort(arr);
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println();
    }

    public static void sortAnArray(int[] arr) {
        Arrays.sort(arr);
        for (int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();
    }

    public static void findSumOfArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("sum of an array: " + sum);
    }

    public static void avgOfAnArray(int[] arr) {
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double avg = (double) sum / n;
        System.out.println("Avarage of an array : " + avg);


    }

    public static void findDupElementInAnArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1 + i; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                }
            }
        }
        System.out.println();

    }

    public static void removeDuplicateFromArray(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int a : arr) {
            set.add(a);
        }
        System.out.println("unique list: " + set);
    }

    public static void findMissingNumber(int[] arr) {
        int n = arr.length + 1;
        int length = n * (n + 1) / 2;
        int sum = 0;
        for (int a : arr) {
            sum += a;
        }
        int miss = length - sum;
        System.out.println("Missing number : " + miss);
    }

    public static void findSecondLardValue(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        System.out.println("second highest value : " + second);
    }

    public static void findThirdLargeValue(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                third = second;
                second = first;
                first = num;
            } else if (num > second && num != first) {
                third = second;
                second = num;
            } else if (num > third && num != second && num != first) {
                third = num;
            }
        }
        System.out.println("third highest value : " + third);
    }

    public static void commonElementsInAnArray(int[] arr, int[] arrr) {
        for (int i : arr) {
            for (int j : arrr) {
                if (i == j) {
                    System.out.print(i + " ");
                }
            }
        }
        System.out.println();
    }

    //Array operations by using Streams concepts

    public static void maxArray(int[] arr) {
        int max = Arrays.stream(arr)
                .max()
                .getAsInt();
        System.out.println("Max of Array : " + max);
    }

    public static void minArray(int[] arr) {
        int min = Arrays.stream(arr)
                .min()
                .getAsInt();
        System.out.println("Max of Array : " + min);
    }

    public static void sortArray(int[] arr) {
        System.out.println("Sorted Array");
        Arrays.stream(arr).sorted().forEach(System.out::println);
    }

    public static void evenArray(int[] arr) {
        System.out.println("event numbers from array");
        Arrays.stream(arr).filter(n -> n % 2 == 0).forEach(System.out::println);
    }

    public static void oddArray(int[] arr) {
        System.out.println("odd numbers in Array");
        Arrays.stream(arr).filter(n -> n % 2 != 0).forEach(System.out::println);
    }

    public static void sumOfArray(int[] arr) {
        int sum=Arrays.stream(arr).max().getAsInt();
        System.out.println("sum of array : "+sum);
    }

}
