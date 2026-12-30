
class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        //okay this looks like a topo sort/kahn's algo question
        //i am thinking how to transform this into a graph so that i can perform some operations on it..
        //one thing which i am able to think is as soon as the indegree of a ingredient array gets to 0  that means we can make that particular recipe and add it to the ans array of strings
        //i guess first we can loop through the ingredients and calc their indegrees 
        
        //we're gonna have to reverse the procedure of inserting 0 indeg into the queue because here the recipes also might become ingredients going ahead in the futute so lets insert supplies first and then work our way out through it..
        //since we are dealing witha lot of strings hashmaps come handy over here so we'll maintain 2 hashmaps one fore creatigna. graph i.e adj for doing something like ingreduent -> recipe and another one hashmap indeg for how many recipes are dependant on this ingredient

        Map<String , List<String>> adj = new HashMap<>();
        Map<String , Integer> indegree = new HashMap<>();

        //now build the graph
        for(int i = 0 ; i<recipes.length ; i++){
            //remember our graph would lool smtg like ingredients -> recipe
            //so...
            String recipe = recipes[i];
            for(String ingredient : ingredients.get(i)){
                //map the formation
                adj.computeIfAbsent(ingredient , k -> new ArrayList<>()).add(recipe);
                //map the indegree
                indegree.put(recipe , indegree.getOrDefault(recipe ,0)+1);

            }
        }

        Queue<String> queue = new LinkedList<>();
        //now insert all the supplies into the queue
        for(String supply : supplies){
            queue.offer(supply);
        }

        List<String> ans = new ArrayList<>();

        while(!queue.isEmpty()){
            
            String item = queue.poll();
            for(String recipe : adj.getOrDefault(item , new ArrayList<>())){

                indegree.put(
                    recipe,
                    indegree.get(recipe) - 1
                );

                if (indegree.get(recipe) == 0) {

                    ans.add(recipe);

                    // Newly created recipe becomes available
                    queue.offer(recipe);
                }
            }
        }

        return ans;

    }
}
