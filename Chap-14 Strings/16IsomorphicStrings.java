
class 16IsomorphicStrings {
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
    public boolean isIsomorphic(String s, String t) {
            if (normalize(s).equals(normalize(t))) {
             return true;
            }
            return false;
    }
}