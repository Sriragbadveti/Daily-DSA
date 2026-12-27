class Solution {
    public long countVowels(String word) {
        //we can simple solve this question using contribution technique using the formula (i+1)*(n-1) and sum them up only if the current character is a vowel

        long ans = 0;
        int n = word.length();
        for(int i = 0 ; i<word.length() ; i++){
            char ch = word.charAt(i);

            if("aeiou".indexOf(ch)!=-1){
                long left = i+1;
                long right = n-i;

                long contri = left*right;
                ans+=contri;
            }
        }

        return ans;
    }
}