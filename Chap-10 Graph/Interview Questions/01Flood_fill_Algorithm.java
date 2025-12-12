public class 01Flood_fill_Algorithm {
    
private void dfs(int row, int col, int[][] ans, int[][] image, int newColor, 
                     int[] delRow, int[] delCol, int iniColor) {
        // Color the current pixel with the new color
        ans[row][col] = newColor;
        int n = image.length;
        int m = image[0].length;

        // Explore all 4 neighbors (up, right, down, left)
        for (int i = 0; i < 4; i++) {
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];

            // Check for valid coordinates and same initial color
            // Also ensure the pixel is not already colored with newColor
            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                image[nrow][ncol] == iniColor && ans[nrow][ncol] != newColor) {
                dfs(nrow, ncol, ans, image, newColor, delRow, delCol, iniColor);
            }
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int iniColor = image[sr][sc]; // Get initial color of starting pixel
        int[][] ans = new int[image.length][image[0].length];

        // Copy original image to ans
        for (int i = 0; i < image.length; i++) {
            ans[i] = Arrays.copyOf(image[i], image[i].length);
        }

        // Delta arrays to explore 4 directions
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        // Start DFS
        dfs(sr, sc, ans, image, newColor, delRow, delCol, iniColor);
        return ans;
    }

    public static void main(String[] args) {
        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };

        Solution obj = new Solution();
        int[][] ans = obj.floodFill(image, 1, 1, 2);

        // Print the result
        for (int[] row : ans) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }
    }
}

