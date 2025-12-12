
class 09CustomSortString {
    public String customSortString(String order, String s) {
                int[] freq = new int[256];
        for (char c : s.toCharArray()) freq[c]++;

        StringBuilder res = new StringBuilder();

        // place characters that appear in 'order' first, in the given order
        for (char c : order.toCharArray()) {
            while (freq[c] > 0) {
                res.append(c);
                freq[c]--;
            }
        }

        // append remaining characters (lowercase per problem constraints)
        for (char c = 'a'; c <= 'z'; c++) {
            while (freq[c] > 0) {
                res.append(c);
                freq[c]--;
            }
        }
        return res.toString();
    }
}