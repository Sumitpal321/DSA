class Solution {
    public int vowelConsonantScore(String s) {
        int v = 0;
        int c = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if("aeiou".contains(String.valueOf(ch))){
                v++;
            }
            else if(Character.isLetter(ch)){
                c++;
            }
        }
        int score = 0;
        if(c>0){
            score = v/c;
        }
        return score;
    }
}