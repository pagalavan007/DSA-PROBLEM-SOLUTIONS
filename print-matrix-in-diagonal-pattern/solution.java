class Solution {
    public List<Integer> matrixDiagonally(int[][] mat) {

       List<Integer> result=new ArrayList<>();
       int row=mat.length;
       int col=mat[0].length;
       for(int d=0;d<row+col-1;d++){
           int start=Math.max(0,d-col+1);
           int end=Math.min(row-1,d);
           if(d%2==0){
               for(int i=end;i>=start;i--){
                   int j=d-i;
                   result.add(mat[i][j]);
                   
               }
           }
            else{
                for(int i=start;i<=end;i++){
                    int j=d-i;
                    result.add(mat[i][j]);
                }
            }
           }
       
       return result;
    }
}
