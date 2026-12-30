class Solution {
    public int maxRepOpt1(String text) {
        // a very constrctuive yet complex problem which involves alot of constructiveness rather than pure problem solving ability..
        //firstly store all the frequencies of the char in hashmap
        //secodnly comes the crux of the problem...
        //there can only be 2 cases
        //case 1 : we find a continuous segment of lenth of a particular char and it keeps on going -> in that case just find ki uska length kitna hai and ans mai max of yaa tho the length we encountered +1 yaa fir total count of that char lagado
        //case 2 : if we have many seperators or encountered on seperatpr start a seperate loop again after j and keep incrementing it.. then combine left and right. and check and take the max...

        Map<Character , Integer >freq = new HashMap<>();
        //store all the freqs in the map
        int n = text.length();
        for(int k = 0 ; k<n ; k++){
            char ch = text.charAt(k);
            freq.put(ch , freq.getOrDefault(ch , 0)+1);
        }


        //now construct the crux of the problem as the base is set...

        int i = 0 ;
        int ans = 0;
        while(i<n){

            char ch = text.charAt(i);
            int j = i;
            while(j<n && text.charAt(j) == ch){
                j++;
            }

            //when it breaks take the length
            int length = j-i;
            int count = freq.get(ch);
           ans = Math.max(ans, Math.min(length + 1, count));


            //now comes case 2 if we have encountered a seperator

            int nextChar = j+1;
            //also keep a track of the right segment as well
            int right = 0;
            while(nextChar<n && text.charAt(nextChar) == ch){
                nextChar++;
                right++;
            }

            if(right>0){
                int combinedLength = length+right+1;
                ans = Math.max(ans , Math.min(combinedLength , count));
            }

            i=j;

        }
        return ans;
    }
}