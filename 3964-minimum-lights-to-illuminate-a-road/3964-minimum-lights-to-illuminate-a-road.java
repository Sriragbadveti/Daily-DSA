class Solution {
    public int minLights(int[] lights) {
        //getting many ideas in mind like form 2 ending at i dp but that doesnt make sense.. sort of thinking greedy also for some reason its givign a string greedy ihints to me but i am not able to develop a solution over it..
        //suppose letds take a testcase -> [0,0,1,0,1] -> then min numebr ans would be 1 because we need to install one bulb at index 0... how about we count the nearest position for every 0 element... umm bbut that also doesnt seem to work
        //seems like multiple range updates are being happened so a diff array would be handy over here..
        //mark all the reachable positions usign a difference array
        int n = lights.length;
        int diff[] = new int[n+1];

        //fill the difference array to mark the coverages
        for(int i = 0; i<n ; i++){
            if(lights[i]==0)continue;
            int L = Math.max(0 , i-lights[i]);
            int R = Math.min(n-1 , i+lights[i]);
            diff[L]++;
            diff[R+1]--;
        }

        boolean visible[] = new boolean[n];
        int active = 0;
        for(int i = 0 ; i< n ; i++){
            active += diff[i];
            visible[i] = active>0;
        }

        int ans = 0;
        for(int i = 0 ; i<n ; i++){
            if(!visible[i]){
                ans++;
                i+=2;
            }
        }

        return ans;

    }
}