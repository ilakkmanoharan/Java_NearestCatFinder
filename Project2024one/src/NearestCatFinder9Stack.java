import java.util.ArrayList;
import java.util.Stack;

class Query9 {
    int type;
    int index;

    Query9(int type, int index) {
        this.type = type;
        this.index = index;
    }
}


public class NearestCatFinder9Stack {
	
	 public static int[] answerQueries9(ArrayList<Query9> queries, int N) {
		    int Q = queries.size();
	        int[] result = new int[Q];
	        Stack<Integer> occupiedBoxes = new Stack<>();
	      
	        for (int i = 0; i < Q; i++) {
	        	
	            Query9 query = queries.get(i);
	            if (query.type == 1) {
	                occupiedBoxes.push(query.index); // Push box index (0-based)
	                result[query.index - 1] = -2; // Set query, return -2
	            } else {
	                int nearestCat = -1;
	                while (!occupiedBoxes.isEmpty() && nearestCat == -1) {
	                    int potentialCatBox = occupiedBoxes.pop();
	                    if (potentialCatBox != -1) { // Check if box is empty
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
	        ArrayList<Query9> queries = new ArrayList<>();
	        
	        
	        queries.add(new Query9(2, 3));
	        queries.add(new Query9(1, 2));
	        queries.add(new Query9(2, 1));
	        queries.add(new Query9(2, 3));
	        queries.add(new Query9(2, 2));
	        
	        int[] output = answerQueries9(queries, N);

	        // Printing output
	        for (int i : output) {
	            System.out.print(i + " ");
	        }

	}

}
