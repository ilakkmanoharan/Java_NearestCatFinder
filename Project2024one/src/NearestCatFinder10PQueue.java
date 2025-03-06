
import java.util.ArrayList;
import java.util.PriorityQueue;

class Query10 {
    int type;
    int index;

    Query10(int type, int index) {
        this.type = type;
        this.index = index;
    }
}


public class NearestCatFinder10PQueue {
	
	 public static int[] answerQueries10(ArrayList<Query10> queries, int N) {
		    int Q = queries.size();
	        int[] result = new int[Q];
	        PriorityQueue<Integer> occupiedBoxes = new PriorityQueue<>();
	      
	        for (int i = 0; i < Q; i++) {
	        	
	            Query10 query = queries.get(i);
	            if (query.type == 1) {
	                occupiedBoxes.add(query.index); // Push box index (0-based)
	                result[query.index - 1] = -2; // Set query, return -2
	            } else {
	                int nearestCat = -1;
	                while (!occupiedBoxes.isEmpty() && nearestCat == -1) {
	                    int potentialCatBox = occupiedBoxes.peek(); // Smaller index comes out first
	                    if (potentialCatBox >= 0) { // Check if box is empty (avoid negative values)
	                        nearestCat = potentialCatBox;
	                    }
	                }
	                result[i] = nearestCat;
	            }
	        }
	        return result;
	    }

	public static void main(String[] args) {
		    int N = 5;
	        ArrayList<Query10> queries = new ArrayList<>();
	        
	        
	        queries.add(new Query10(2, 3));
	        queries.add(new Query10(1, 2));
	        queries.add(new Query10(2, 1));
	        queries.add(new Query10(2, 3));
        queries.add(new Query10(2, 2));
	        
	        int[] output = answerQueries10(queries, N);

	        // Printing output
	        for (int i : output) {
	            System.out.print(i + " ");
	        }

	}

}