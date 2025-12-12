class 12Valid_Anagrams {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int  mapping[] = new int[256];
        for(char ch: s.toCharArray()){
            mapping[ch]++;
        }
          for(char ch: t.toCharArray()){
            mapping[ch]--;
        }
        for(int count:mapping){
            if(count!=0) return false;
        }
        return true;
    }
}