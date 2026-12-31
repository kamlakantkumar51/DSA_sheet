class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();

        int dp[][] = new int[m][n];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,0,s,t,dp);
    }
    private int solve(int i,int j,String s,String t,int dp[][]){
        if(j == t.length())return 1;
        if(i == s.length())return 0;
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        if(s.charAt(i) == t.charAt(j)){
            return dp[i][j] = solve(i+1,j,s,t,dp)+solve(i+1,j+1,s,t,dp);
        }
        else{
            return dp[i][j] = solve(i+1,j,s,t,dp);
        }
    }
}