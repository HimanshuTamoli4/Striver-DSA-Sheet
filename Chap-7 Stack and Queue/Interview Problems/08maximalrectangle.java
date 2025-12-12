class Solution {
     public int largestRectangleArea(int histo[]) {
        Stack < Integer > st = new Stack < > ();
        int maxA = 0;
        int n = histo.length;
        for (int i = 0; i <= n; i++) {
            while (!st.empty() && (i == n || histo[st.peek()] >= histo[i])) {
                int height = histo[st.peek()];
                st.pop();
                int width;
                if (st.empty())
                    width = i;
                else
                    width = i - st.peek() - 1;
                maxA = Math.max(maxA, width * height);
            }
            st.push(i);
        }
        return maxA;
    }
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int pSum[][] = new int[n][m];
        int maxArea = 0;
        for(int j = 0 ; j<m;j++){
            int sum = 0;
            for(int i = 0 ; i<n ; i++){
                sum += 1;
                if(matrix[i][j]=='0') sum = 0;
                pSum[i][j] = sum;
            }
        }
        for(int i = 0;i<n;i++){
            maxArea = Math.max(maxArea,largestRectangleArea(pSum[i]));
        }
        return maxArea;
    }
}