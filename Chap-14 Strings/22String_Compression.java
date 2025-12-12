
import java.io.*;
import java.util.*;

public class 22String_Compression {

    // compression1 → remove consecutive duplicates
    public static String compression1(String str) {
        String s = "" + str.charAt(0);

        for (int i = 1; i < str.length(); i++) {
            char curr = str.charAt(i);
            char prev = str.charAt(i - 1);

            if (curr != prev) {
                s += curr;
            }
        }
        return s;
    }

    // compression2 → compress with counts
    public static String compression2(String str) {
        String s = "" + str.charAt(0);
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            char curr = str.charAt(i);
            char prev = str.charAt(i - 1);

            if (curr == prev) {
                count++;
            } else {
                if (count > 1) {
                    s += count;
                }
                s += curr;
                count = 1;
            }
        }

        // handle last accumulated count
        if (count > 1) {
            s += count;
        }

        return s;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String str = scn.next();

        System.out.println(compression1(str));
        System.out.println(compression2(str));
    }
}
