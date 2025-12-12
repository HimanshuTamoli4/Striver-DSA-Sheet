
class 27Remove_All_Adjacent_Duplicates_in_String_II {
      static class Pair {
        char ch;
        int cnt;
        Pair(char ch, int cnt) {
            this.ch = ch;
            this.cnt = cnt;
        }
      }
    public String removeDuplicates(String s, int k) {
         int n = s.length();
          if (n < k) return s;

        Stack<Pair> stack = new Stack<>();
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            if (stack.isEmpty() || stack.peek().ch != c) {
                stack.push(new Pair(c, 1));
            } else {
                Pair prev = stack.pop();
                stack.push(new Pair(c, prev.cnt + 1));
            }
            if (!stack.isEmpty() && stack.peek().cnt == k) {
                stack.pop();
            }
        }

        StringBuilder ans = new StringBuilder();
        while (!stack.isEmpty()) {
            Pair cur = stack.pop();
            while (cur.cnt-- > 0) {
                ans.append(cur.ch);
            }
        }

        return ans.reverse().toString();
    }
}