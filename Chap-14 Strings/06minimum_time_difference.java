
class 06minimum_time_difference {
    public int findMinDifference(List<String> timePoints) {
        List<Integer> mins = new ArrayList<>();
        for(String time : timePoints ){
            String[] t = time.split(":");
            int hour = Integer.parseInt(t[0]);
            int min = Integer.parseInt(t[1]);
            mins.add(hour*60+min);
        }
        Collections.sort(mins);
        int ans = Integer.MAX_VALUE;
        int n = mins.size();
         for(int i=1;i<n;i++){
             ans = Math.min(ans,mins.get(i)-mins.get(i-1));   
         }
         int val = 24*60-(mins.get(n-1)-mins.get(0));
         ans = Math.min(ans,val);
         return ans;
     }
}