


class 10Find_and_Replace_Pattern {
 private String normalize(String s) {
        int[] map = new int[256];
        Arrays.fill(map, -1);
        int next = 'a';
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (map[ch] == -1) {
                map[ch] = next++;
            }
            sb.append((char) map[ch]);
        }
        return sb.toString();
    }

    public List<String> findAndReplacePattern(String[] words, String pattern) {
        String target = normalize(pattern);
        List<String> ans = new ArrayList<>();
        for (String w : words) {
            if (normalize(w).equals(target)) {
                ans.add(w);
            }
        }
        return ans;
    }
}