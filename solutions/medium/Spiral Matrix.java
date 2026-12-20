// Title: Spiral Matrix
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/spiral-matrix/


            if (rowbeg <= rowend) {

                
                for (int j = colend; j >= colbeg; j--) {
                    ans.add(matrix[rowend][j]);
                }
                rowend--;  
            }

            // Check if any columns are remaining
            // Prevents duplicate elements in a single-column matrix

            if (colbeg <= colend) {

              
                for (int j = rowend; j >= rowbeg; j--) {
                    ans.add(matrix[j][colbeg]);
                }
                colbeg++;  
            }
        }

        return ans;
    }
}

            // Prevents duplicate elements in a single-row matrix
