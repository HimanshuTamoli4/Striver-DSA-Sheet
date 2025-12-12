public class 18Super_egg_drop {
    
}


class Solution {
    public int superEggDrop(int k, int n) {
        int dp[][] = new int[k+1][n+1];
        for(int e = 1;e<=k;e++){
            for(int f=1;f<=n;f++){
                if(e==1){
                    dp[e][f] = f;
                }
                else if(f==1){
                 dp[e][f] = 1 ;   
                }
                else{
                    int min = Integer.MAX_VALUE;
                    for(int mj =f-1 ,pj=0; mj>=0 && pj<f ; mj-- ,pj++){
                        int v1 = dp[e][mj]; // egg survives 
                        int v2 = dp[e-1][pj]; // egg breaks 
                        int val = Math.max(v1,v2);
                        min = Math.min(min,val);
                    }
                  dp[e][f] = min +1 ;  
                }
            }
        }
        return dp[k][n];
    }
}