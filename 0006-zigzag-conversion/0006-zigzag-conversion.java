class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1){
            return s;
        }
        String rows[] = new String[numRows];
        for(int i=0;i<numRows;i++){
            rows[i] = "";
        }
        int row = 0;
        boolean goingDown = true;
        for(int i=0;i<s.length();i++){
            rows[row] += s.charAt(i);
            if(row == 0){
                goingDown = true;
            }else if(row == numRows-1){
                goingDown = false;
            }

            if(goingDown){
            row++;
            }else{
                row--;
        }
        }
        
        String ans = "";
        for(String r:rows){
            ans+= r;
        }
        return ans;
    }
}