class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
       
        int dist[] = new int[n];
        Arrays.fill(dist , Integer.MAX_VALUE);
        dist[src] = 0;

        

        //now start the main bellman-ford algorithm
        for(int i = 0 ; i<=k ; i++){
            int temp [] = Arrays.copyOf(dist , dist.length);
            //loop over the available flights
            for(int flight[] : flights){
                int u = flight[0];
                int v = flight[1];
                int w = flight[2];

                //relaxation logic
                if( dist[u]!= Integer.MAX_VALUE && dist[u] + w < temp[v]){
                    temp[v] = dist[u]+w;
                }
            }

            dist = temp;
        }

  return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];

        
    }
}