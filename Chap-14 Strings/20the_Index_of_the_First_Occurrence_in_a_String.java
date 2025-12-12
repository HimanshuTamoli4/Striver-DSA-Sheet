
class 20the_Index_of_the_First_Occurrence_in_a_String {
    public int strStr(String haystack, String needle) {
               int n = haystack.length();
            int m = needle.length();
            for(int i=0;i<n-m+1;i++){
                if(haystack.charAt(i)==needle.charAt(0)){
                    String temp = haystack.substring(i, i+m);
                    if(temp.equals(needle)) return i;
                    
                }
            }
            return -1;
    }
}