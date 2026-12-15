import java.util.*;
class Solution {
    int minRow(int mat[][]) {
        // code here
        int n=mat.length;
        HashMap<Integer,Integer> hmap=new HashMap<>();
        int count=0;
        for(int i=0;i<n;i++){
            hmap.put(i,count);
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1){
                    hmap.put(i,hmap.get(i)+1);
                }
            }
        }
        int min=Integer.MAX_VALUE;
        int minkey=0;
        for(HashMap.Entry<Integer,Integer> entry:hmap.entrySet()){
            if(min>entry.getValue()){
                min=entry.getValue();
                minkey=entry.getKey();
            }
        }
        
        return minkey+1;
    }
};