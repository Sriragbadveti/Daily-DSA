class Solution {
    StringBuilder sb;

    public String replaceDigits(String s) {
        sb = new StringBuilder();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            //skip on even indices
            if (i % 2 == 0){
                sb.append(s.charAt(i));

            }else{
                shift(s.charAt(i), s.charAt(i - 1));
            }
                

            
            
        }
        String result = sb.toString();

        return result;
    }

    public String shift(char digit, char letter) {
        int num = digit - '0';
        char result = (char) (letter + num);
        return sb.append(result).toString();
    }
}
