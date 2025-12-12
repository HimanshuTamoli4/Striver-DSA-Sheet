
import java.util.*;

public class 01Intro {

    // Calculate string length manually
    static int findLength(char[] ch, int size) {
        int index = 0;
        while (index < size && ch[index] != '\0') {
            index++;
        }
        return index;
    }

    // Reverse character array
    static void reverseString(char[] ch, int n) {
        int i = 0;
        int j = n - 1;

        while (i <= j) {
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
    }

    // Convert lowercase chars to uppercase
    static void convertToUpperCase(char[] ch, int n) {
        int index = 0;
        while (index < n && ch[index] != '\0') {
            if (ch[index] >= 'a' && ch[index] <= 'z') {
                ch[index] = (char)(ch[index] - 'a' + 'A');
            }
            index++;
        }
    }

        static void convertToLowerCase(char[] ch, int n) {
        int index = 0;
        while (index < n && ch[index] != '\0') {
            if (ch[index] >= 'A' && ch[index] <= 'Z') {
                ch[index] = (char)(ch[index] - 'A' + 'a');
            }
            index++;
        }
    }

    // Replace '@' with space
    static void replaceCharacter(char[] ch, int n) {
        int index = 0;
        while (index < n && ch[index] != '\0') {
            if (ch[index] == '@') {
                ch[index] = ' ';
            }
            index++;
        }
    }

    // Check palindrome
    static boolean checkPalindrome(char[] ch, int n) {
        int i = 0;
        int j = n - 1;

        while (i <= j) {
            if (ch[i] == ch[j]) {
                i++;
                j--;
            } else {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {

        // Equivalent of: string desc = "this is a car, big daddy of all suvs";
        String desc = "this is a car, big daddy of all suvs";

        // Equivalent of: cout << desc.substr(19, 5);
        System.out.println(desc.substring(19, 19 + 5));



        // -----------------------------
        // Example usage of char[] methods
        // -----------------------------
        Scanner sc = new Scanner(System.in);

        // Read a line of text into char array
        // String input = sc.nextLine();
        // char[] ch = Arrays.copyOf(input.toCharArray(), 100);

        // int len = findLength(ch, 100);
        // boolean isPal = checkPalindrome(ch, len);
        
        // if(isPal)
        //     System.out.println("Valid Palindrome");
        // else
        //     System.out.println("Invalid Palindrome");

        // replaceCharacter(ch, 100);
        // convertToUpperCase(ch, 100);
        // reverseString(ch, len);

        sc.close();
    }
}
