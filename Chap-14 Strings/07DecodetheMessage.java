


class 07DecodetheMessage {
    public String decodeMessage(String key, String message) {
              char[] mapping = new char[256];
        char next = 'a';
        for (char ch : key.toCharArray()) {
            if (ch != ' ' && mapping[ch] == 0) {
                mapping[ch] = next++;
            }
        }
        StringBuilder ans = new StringBuilder();
        for (char ch : message.toCharArray()) {
            if (ch == ' ') {
                ans.append(' ');
            } else {
                ans.append(mapping[ch]);
            }
        }
        return ans.toString();
    }
}