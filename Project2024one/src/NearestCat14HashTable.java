
/*
public class NearestCat14HashTable {

}
*/

import java.util.ArrayList;

class Query14 {
    int type;
    int index;

    Query14(int type, int index) {
        this.type = type;
        this.index = index;
    }
}


public class NearestCat14HashTable {
	
	 public static int[] answerQueries(ArrayList<Query14> queries, int N) {
		    int Q = queries.size();
	        int[] result = new int[Q];
	        int[] currBoxState = new int[N];
	      
	        for (int i = 0; i < N; i++) {
	        	currBoxState[i] = -1;
	        }

	        for (int i = 0; i < Q; i++) {
	        	
	      
	            Query14 query = queries.get(i);
	            if (query.type == 1) {
	                currBoxState[query.index -1] = query.index;
	                result[query.index - 1] = -2; // Set query, return -2
	            } else {
	                int nearestCat = -1;
	                for (int j = Q-1; j >= query.index-1; j--) {
	                    if (currBoxState[j] != -1) {
	                        nearestCat = currBoxState[j];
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
	        ArrayList<Query14> queries = new ArrayList<>();
	        
	        
	        queries.add(new Query14(2, 3));
	        queries.add(new Query14(1, 2));
	        queries.add(new Query14(2, 1));
	        queries.add(new Query14(2, 3));
	        queries.add(new Query14(2, 2));
	        
	        int[] output = answerQueries(queries, N);

	        // Printing output
	        for (int i : output) {
	            System.out.print(i + " ");
	        }

	}

}