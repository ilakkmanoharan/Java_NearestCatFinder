
/*
public class NearestCat13CatPositions {

}

*/


import java.util.ArrayList;

class Query13 {
    int type;
    int index;

    Query13(int type, int index) {
        this.type = type;
        this.index = index;
    }
}


public class NearestCat13CatPositions {
	
	 public static int[] answerQueries13(ArrayList<Query13> queries, int N) {
		    int Q = queries.size();
	        int[] result = new int[Q];
	        int[] currBoxState = new int[N];
	     // New data structure to store cat positions (can be an array or a hash table)
	        ArrayList<Integer> catPositions = new ArrayList<>();
	      
	        for (int i = 0; i < N; i++) {
	        	currBoxState[i] = -1;
	        }

	        for (int i = 0; i < Q; i++) {
	        	
	      
	            Query13 query = queries.get(i);
	            if (query.type == 1) {
	                currBoxState[query.index -1] = query.index;
	                catPositions.add(query.index - 1); // Add cat position to the list
	                result[query.index - 1] = -2; // Set query, return -2
	            } else {
	                int nearestCat = -1;
	             // Iterate through cat positions to find nearest cat
	                for (int catPosition : catPositions) {
	                    if (catPosition >= query.index - 1) {
	                        nearestCat = currBoxState[catPosition];
	                        break;
	                    }
	                }
	                result[i] = nearestCat;
	            }
	        }
	        return result;
	    }

	public static void main(String[] args) {
		    int N = 5;
	        ArrayList<Query13> queries = new ArrayList<>();
	        
	        
	        queries.add(new Query13(2, 3));
	        queries.add(new Query13(1, 2));
	        queries.add(new Query13(2, 1));
	        queries.add(new Query13(2, 3));
	        queries.add(new Query13(2, 2));
	        
	        int[] output = answerQueries13(queries, N);

	        // Printing output
	        for (int i : output) {
	            System.out.print(i + " ");
	        }

	}

}

