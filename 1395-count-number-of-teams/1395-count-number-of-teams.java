class Solution {
    int lis[][];
    int lds[][];
    public int numTeams(int[] rating) {
        // we can use a standard lis and lds approach for this...

        int n = rating.length;
        lis = new int[n][4];
        lds = new int[n][4];

        //fill the dp arrays
        for(int row[]:lis){
            Arrays.fill(row , -1);

        }

        for(int row[] : lds){
            Arrays.fill(row , -1);
        }
        int ans = 0;

        for(int i = 0; i < n ; i++){
            ans+=lis(rating , i , 3);
            ans+=lds(rating , i , 3);
        }

        return ans;

    }

    public int lis(int rating[] , int index , int length){

        if(length==1)return 1;

        //check memo table
        if(lis[index][length]!=-1)return lis[index][length];
        int count = 0;
        //now start the main loop
        for(int j = 0 ; j<index ; j++){
            if(rating[j]<rating[index]){
                count += lis(rating , j , length-1);
            }
        }

        return lis[index][length] = count;
    }


    public int lds(int rating[] , int index , int length){
        //base case
        if(length == 1 ) return 1;

        //check memo table
        if(lds[index][length]!=-1)return lds[index][length];
        int count = 0;
        //start the main loop to compare all the indexes
        for(int j = 0 ; j<index ; j++){
            if(rating[j]>rating[index]){
                count+=lds(rating , j , length-1);
            }
        }

        return lds[index][length] = count;
    }
}

