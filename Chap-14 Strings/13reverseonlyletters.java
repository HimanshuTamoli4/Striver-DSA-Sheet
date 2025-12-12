
class 13reverseonlyletters {
    public String reverseOnlyLetters(String s) {
        char[] chars = s.toCharArray(); // 1. Convert to a mutable char array
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Move left pointer to the next letter
            while (left < right && !Character.isLetter(chars[left])) {
                left++;
            }
            // Move right pointer to the next letter
            while (left < right && !Character.isLetter(chars[right])) {
                right--;
            }

            // Swap the letters
            if (left < right) {
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
                left++;
                right--;
            }
        }

        return new String(chars); // 2. Convert back to a String
    }
}