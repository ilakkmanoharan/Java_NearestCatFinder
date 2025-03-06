
import java.util.ArrayList;
import java.util.Stack;

public class NearestCatFinder4 {

    public static int[] answerQueries4(ArrayList<Query4> queries, int N) {
        Stack<Integer> catIndices = new Stack<>();
        int[] results = new int[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            Query4 query = queries.get(i);
            
            System.out.print("query.index: " + query.index);
            
            int index = query.index - 1; // Adjust for 1-based indexing
            
            System.out.print("index: ");
            System.out.print(index);
            
           
            

            if (query.type == 1) {
                catIndices.push(index);
                System.out.println("catIndices pushed, -2" + index);
                results[i] = -2; // Indicate successful SET operation
            } else {
                while (!catIndices.isEmpty() && catIndices.peek() <= index) {
                	System.out.println("catIndices popped" + index);
                    catIndices.pop(); // Remove irrelevant cat positions
                }
                
                if(catIndices.isEmpty()) {
                	System.out.println("catIndices empty, -1");
                }
                
                System.out.println("catIndices peeked");
                System.out.println("results[i]");
                results[i] = catIndices.isEmpty() ? -1 : catIndices.peek() + 1;
                System.out.println(results[i]);
                
                System.out.println("Stack elements:");
                for (Integer element : catIndices) {
                  System.out.println(element);
                }
            }
        }

        return results;
    }
    
  
        public static void main(String[] args) {
            int N = 5;
            ArrayList<Query4> queries = new ArrayList<>();
            queries.add(new Query4(2, 3));
            queries.add(new Query4(1, 2));
            queries.add(new Query4(2, 1));
            queries.add(new Query4(2, 3));
            queries.add(new Query4(2, 2));

            int[] results = NearestCatFinder4.answerQueries4(queries, N);

            for (int result : results) {
                System.out.println(result);
            }
        }
    
}

class Query4 {
    int type;
    int index;

    public Query4(int type, int index) {
        this.type = type;
        this.index = index;
    }
}