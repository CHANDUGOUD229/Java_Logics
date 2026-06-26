import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StringOperations {
    public static void main(String[] args) {
        //Array


        revString("chandra");
        revEachWord("krishiv chandra");
        isPolindrom("Tech Mojo");
        isPolindrom("madam");
        removeDuplicate("qqqqqqqqqwwwwweeeeertt");
        dupCharsCount("Tech Mojo Technologies");
        firstNonRepChar("chandra  shekhar chirra");
        countVowelsCon("pragmatic play testing");
        maxMinValuesInArray(new int[]{34, 5454, 6, 6, 777, 6, 77, 65, 5456});
        extractNumber("your order id is 12345432");
        extractString("your order id is 12345432");
        isAnagramString("testing", "gestin");
        swapStrings("chandra", "krish");

    }

    public static void revString(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        System.out.println("After reverse String : " + rev);
    }

    public static void revEachWord(String str) {
        String[] words = str.split(" ");
        String revString = "";
        for (String word : words) {
            String reWord = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reWord += word.charAt(i);
            }
            revString += reWord + " ";
        }
        System.out.println("after each word reverse : " + revString);
    }

    public static void isPolindrom(String str) {
        String rev = "";
        String orgString = str;
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        if (orgString.equals(rev)) System.out.println("its a polindrome String : " + orgString);
        else System.out.println("its not a polidrome : " + orgString);
    }

    public static void removeDuplicate(String str) {
        Set<Character> set = new LinkedHashSet<>();
        for (char c : str.toCharArray()) {
            set.add(c);
        }
        System.out.println(set.toString());
    }

    public static void dupCharsCount(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() <= 1 && entry.getKey() != ' ') {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }

    public static void firstNonRepChar(String str) {
        for (char c : str.toCharArray()) {
            if (str.indexOf(c) == str.lastIndexOf(c)) {
                System.out.println("First Non rep char : " + c);
                break;
            }
        }
    }

    public static void countVowelsCon(String str) {
        int vowelCount = 0;
        int consCount = 0;
        for (char c : str.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                vowelCount++;
            else consCount++;
        }
        System.out.println("vowels Count : " + vowelCount);
        System.out.println("Cons Count : " + consCount);

    }

    public static void extractNumber(String str) {
        int id = Integer.parseInt(str.replaceAll("[^0-9]", ""));
        System.out.println("number : " + id);
    }

    public static void extractString(String str) {
        String str1 = str.replaceAll("[^a-zA-Z]", " ");
        System.out.println("string only : " + str1);
    }

    public static void isAnagramString(String a, String b) {
        char[] c1 = a.toCharArray();
        char[] c2 = b.toCharArray();
        if (c1.length != c2.length) {
            System.out.println("its not a anagram String : " + a);
            return;
        }
        Arrays.sort(c1);
        Arrays.sort(c2);
        if (Arrays.equals(c1, c2)) System.out.println("its a anagram string : " + a);
        else System.out.println("its not a anagram string : " + a);

    }

    public static void swapStrings(String a, String b) {
        a = a + b;
        b = a.substring(0, a.length() - b.length());
        a = a.substring(b.length());
        System.out.println(a + " " + b);
    }


    //Arrays
    public static void maxMinValuesInArray(int[] a) {
        int max = a[0];
        int min = a[0];
        for (int n : a) {
            if (n > max) {
                max = n;
            } else if (n < min) {
                min = n;
            }
        }
        System.out.println("max value in array : " + max + " min value in array : " + min);
    }


}