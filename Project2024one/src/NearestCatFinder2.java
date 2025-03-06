import java.util.ArrayList;
import java.util.Stack;

public class NearestCatFinder2 {
	
	
		 
		 
		 public static int[] answerQueries2(ArrayList<Query2> queries, int N) {
			    int[] results = new int[queries.size()];
			    Stack<Integer> catIndices = new Stack<>(); // Use Stack for efficient nearest neighbor search

			    for (int i = 0; i < queries.size(); i++) {
			        Query2 query = queries.get(i);
			        int index = query.index - 1; // Adjust for 1-based indexing

			        if (query.type == 1) {
			            catIndices.push(index); // Add "Cat" index on SET operation
			            results[i] = -2; // Indicate successful SET
			        } else {
			            // Remove irrelevant "Cat" positions strictly before queried index
			            while (!catIndices.isEmpty() && catIndices.peek() < index) {
			                catIndices.pop();
			            }
			            results[i] = catIndices.isEmpty() ? -1 : catIndices.peek() + 1; // Find nearest "Cat" (or -1 if none)
			        }
			    }

			    return results;
			}
		 
		 public static void main(String[] args) {
			 int N = 5;
	         ArrayList<Query2> queries = new ArrayList<>();
	         queries.add(new Query2(2, 3));
	         queries.add(new Query2(1, 2));
	         queries.add(new Query2(2, 1));
	         queries.add(new Query2(2, 3));
	         queries.add(new Query2(2, 2));

	         int[] results = NearestCatFinder2.answerQueries2(queries, N);

	         for (int result : results) {
	             System.out.println(result);
	         }

		}
		 
	 
	}

	class Query2 {
	    int type;
	    int index;

	    public Query2(int type, int index) {
	        this.type = type;
	        this.index = index;
	    }

	

}
