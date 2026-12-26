class Solution {
    public int countVowelPermutation(int n) {
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        long count = 0;
        long[][] dp = new long[5][n+1];
        for(long[] row : dp){
            Arrays.fill(row, -1);
        }
        for(char ch : vowels){
            count = (count +  solve(ch, n-1, dp)) % 1000000007;
        }

        return (int)(count);
    }
    public long solve(int ch, int remaining, long[][] dp){
        if(remaining == 0){
            return 1;
        }

        int index = 0;
        if(ch == 'a') index = 0;
        else if(ch == 'e') index = 1;
        else if(ch == 'i') index = 2;
        else if(ch == 'o') index = 3;
        else if(ch == 'u') index = 4;

        if(dp[index][remaining] != -1) return dp[index][remaining];

        long count = 0;
        switch(ch){
            case 'a':
                count += solve('e', remaining - 1, dp);
                break;
            
            case 'e':
                count += solve('a', remaining -1, dp);
                count += solve('i', remaining-1, dp);
                break;

            case 'i':
                count += solve('a', remaining-1, dp);
                count += solve('e', remaining-1, dp);
                count += solve('o', remaining-1, dp);
                count += solve('u', remaining-1, dp);
                break;

            case 'o':
                count += solve('i', remaining-1, dp);
                count += solve('u', remaining-1, dp);
                break;

            case'u':
                count += solve('a', remaining-1, dp);
                break;
        }
        return dp[index][remaining] = count % 1000000007;
    }
}