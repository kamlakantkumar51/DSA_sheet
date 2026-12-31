import java.util.*;
class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        int dp[][] = new int[m][n];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        solve(m-1,n-1,str1,str2,dp);
        StringBuilder ans = new StringBuilder();
        int i = m-1;
        int j = n-1;
        while(i >= 0 && j >= 0){
            if(str1.charAt(i) == str2.charAt(j)){
                ans.append(str1.charAt(i));
                i--;
                j--;
            }else{
                int up = (i > 0)?dp[i-1][j]:0;
                int left = (j > 0)?dp[i][j-1]:0;
                if(up >= left){
                    ans.append(str1.charAt(i));
                    i--;
                }else{
                    ans.append(str2.charAt(j));
                    j--;
                }
            }
        }
        while(i >= 0){
            ans.append(str1.charAt(i--));
        }
        while(j >= 0){
            ans.append(str2.charAt(j--));
        }
        return ans.reverse().toString();
    }
    private int solve(int i,int j,String s1,String s2,int dp[][]){
        if(i < 0 || j < 0){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        if(s1.charAt(i) == s2.charAt(j)){
            return dp[i][j] = 1+solve(i-1,j-1,s1,s2,dp);
        }
        return dp[i][j] = Math.max(solve(i-1,j,s1,s2,dp),solve(i,j-1,s1,s2,dp));
    }
}