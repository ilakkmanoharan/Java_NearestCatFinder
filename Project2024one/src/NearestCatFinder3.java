
import java.util.ArrayList;

public class NearestCatFinder3 {
	
	/*
	
	public static int[] answerQueries2(ArrayList<Query2> queries, int N) {
	    int[] results = new int[queries.size()];
	    FenwickTree ft = new FenwickTree(N); // Initialize Fenwick Tree of size N

	    for (int i = 0; i < queries.size(); i++) {
	        Query2 query = queries.get(i);
	        int index = query.index - 1; // Adjust for 1-based indexing

	        if (query.type == 1) {
	            ft.update(index, 1); // Mark "Cat" at the index in Fenwick Tree
	            results[i] = -2; // Indicate successful SET
	        } else {
	            int nearestCatIndex = binarySearch(ft, 0, index); // Find nearest "Cat" using binary search
	            results[i] = nearestCatIndex == -1 ? -1 : nearestCatIndex + 1; // Adjust for 1-based indexing
	        }
	    }

	    return results;
	}

	private static int binarySearch(FenwickTree ft, int low, int high) {
	    while (low <= high) {
	        int mid = (low + high) / 2;
	        if (ft.query(mid) > 0) {
	            high = mid;
	        } else {
	            low = mid + 1;
	        }
	    }
	    return low == high + 1 ? -1 : low; // No "Cat" if low > high + 1
	}

	// Existing FenwickTree class implementation (unchanged)

*/
	
	
    public static int[] answerQueries3(ArrayList<Query3> queries, int N) {
        int[] results = new int[queries.size()];
        FenwickTree ft = new FenwickTree(N); // Initialize Fenwick Tree of size N

        for (int i = 0; i < queries.size(); i++) {
            Query3 query = queries.get(i);
            int index = query.index - 1; // Adjust for 1-based indexing

            if (query.type == 1) {
                ft.update(index, 1); // Mark "Cat" at the index in Fenwick Tree
                results[i] = -2; // Indicate successful SET
            } else {
                int nearestCat = ft.query(index); // Find total "Cats" to the left
                results[i] = nearestCat > 0 ? nearestCat + 1 : -1; // Check and adjust for nearest "Cat"
            }
        }

        return results;
    }
    
   
    
    public static void main(String[] args) {
		 int N = 5;
        ArrayList<Query3> queries = new ArrayList<>();
        queries.add(new Query3(2, 3));
        queries.add(new Query3(1, 2));
        queries.add(new Query3(2, 1));
        queries.add(new Query3(2, 3));
        queries.add(new Query3(2, 2));

        int[] results = NearestCatFinder3.answerQueries3(queries, N);

        for (int result : results) {
            System.out.println(result);
        }

	}
}

class FenwickTree {
    private int[] tree;

    public FenwickTree(int n) {
        tree = new int[n + 1]; // Size N+1 for 1-based indexing
    }

    public void update(int index, int value) {
        while (index < tree.length) {
            tree[index] += value;
            index += lowBit(index);
        }
    }

    public int query(int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= lowBit(index);
        }
        return sum;
    }

    private int lowBit(int x) {
        return x & -x;
    }
}

class Query3 {
    int type;
    int index;

    public Query3(int type, int index) {
        this.type = type;
        this.index = index;
    }
}
