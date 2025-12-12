
class 24Roman_to_Integer {
    public int romanToInt(String s) {
                int n = s.length();
        int total = 0;

        for (int i = 0; i < n; i++) {
            int curr = value(s.charAt(i));
            // If the next value is larger, this is a subtractive pair (e.g., IV, IX, XL, XC, CD, CM)
            if (i + 1 < n && curr < value(s.charAt(i + 1))) {
                total -= curr;
            } else {
                total += curr;
            }
        }
        return total;
    }

    private int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default:  return 0; // Input is guaranteed valid on LeetCode; this is just a fallback.
        }
    }
    
}