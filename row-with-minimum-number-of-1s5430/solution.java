import java.util.*;
class Solution {
    int minRow(int mat[][]) {
        // code here
        int n=mat.length;
        int min=Integer.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1){
                    count++;
                    
                }
            }
            if(min>count){
                min=count;
                ans=i+1;
            }
            
            
        }
        return ans;
    }
}