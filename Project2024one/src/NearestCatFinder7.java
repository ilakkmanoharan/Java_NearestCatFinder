
import java.util.ArrayList;

class Query7 {
    int type;
    int index;

    Query7(int type, int index) {
        this.type = type;
        this.index = index;
    }
}

public class NearestCatFinder7 {

    public static int[] answerQueries7(ArrayList<Query7> queries, int N) {
        int[] result = new int[queries.size()];
        System.out.print("The value of N================ " + N + "\n");
        int[] nearestCatIndex = new int[N + 1];
        //int[] nearestCatIndex = new int[N];
        
        // Initialize nearestCatIndex with -1 (no cat found)
        for (int i = 0; i <= N; i++) {
        	
        	System.out.print("The value of i in the first 111111 for loop i ================ " + i + "\n");
        //for (int i = 0; i < N; i++) {
            nearestCatIndex[i] = -1;
        }

        for (int i = queries.size() - 1; i >= 0; i--) {
        	
        	System.out.print("The value of i in the second 222222 for loop i ================ " + i + "\n");
        //for (int i = 0; i < queries.size(); i++) {
            Query7 query = queries.get(i);
            if (query.type == 1) {
                nearestCatIndex[query.index] = query.index;
            	//nearestCatIndex[i] = query.indexnum;
                result[i] = -2; // Set query, return -2
            } else {
                int nearestCat = -1;
                for (int j = query.index; j <= N; j++) {
                //for (int j = query.indexnum; j < N; j++) {
                	
                //for (int j = i; j < N; j++) {
                	
                	System.out.println("here s the query.indexnum which is j  " + j);
                    if (nearestCatIndex[j] != -1) {
                        nearestCat = nearestCatIndex[j];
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
        //int Q = 5;
        ArrayList<Query7> queries = new ArrayList<>();
        
        
        queries.add(new Query7(2, 3));
        queries.add(new Query7(1, 2));
        queries.add(new Query7(2, 1));
        queries.add(new Query7(2, 3));
        queries.add(new Query7(2, 2));
        
        
        // Test case with N = 3 and Q = 3
       //int N = 3;
        //queries.clear();
        /*
        queries.add(new Query6(1, 2));
        queries.add(new Query6(2, 1));
        queries.add(new Query6(2, 0));
        */
       
        /*
       //int  N = 10;
        //queries.clear();
        queries.add(new Query6(2, 5));
        queries.add(new Query6(2, 8));
        queries.add(new Query6(1, 4));
        queries.add(new Query6(2, 1));
        queries.add(new Query6(2, 10));
        queries.add(new Query6(1, 3));
        queries.add(new Query6(1, 7));
        queries.add(new Query6(2, 2));
        queries.add(new Query6(1, 6));
        queries.add(new Query6(2, 9));
        */
        
        //ArrayList<Query6> queries = new ArrayList<>();
        /*
        queries.add(new Query6(1, 2)); // SET 2
        queries.add(new Query6(2, 1)); // GET 1 (nearest cat is 2)
        queries.add(new Query6(2, 3)); // GET 3 (no cats to the right)
        int N = 3;
*/
        /*
        queries.add(new Query6(1, 2)); // SET 2
        queries.add(new Query6(1, 1)); // SET 1
        queries.add(new Query6(2, 2)); // GET 2 (nearest cat is 1)
        int N = 3;
        */
        
        /*
        queries.add(new Query6(2, 5)); // GET 5 (no array, out of bounds)
        queries.add(new Query6(1, 1)); // SET 1
        queries.add(new Query6(2, 0)); // GET 0 (out of bounds)
        int N = 5;
        */
        /*
        queries.add(new Query6(1, 2)); // SET 2
        queries.add(new Query6(1, 4)); // SET 4
        queries.add(new Query6(2, 3)); // GET 3 (nearest cat is 2)
        queries.add(new Query6(2, 1)); // GET 1 (nearest cat is 2)
        int N = 4;
        */
        int[] output = answerQueries7(queries, N);

        // Printing output
        for (int i : output) {
            System.out.print(i + " ");
        }
    }
}

