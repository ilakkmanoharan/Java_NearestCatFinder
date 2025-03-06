


import java.util.ArrayList;

class Query {
    int type;
    int index;

    Query(int type, int index) {
        this.type = type;
        this.index = index;
    }
}

public class NearestCat11IndexedPQ {

    public static int[] answerQueries(ArrayList<Query13> queries, int N) {
        int Q = queries.size();
        int[] result = new int[Q];
        // Use IndexedPriorityQueue with priority based on box index (lower index, higher priority)
       //IndexedPriorityQueue<Integer, Integer> queue = new IndexedPriorityQueue<>(N);
       IndexedPriorityQueue<Integer, Integer> queue = new IndexedPriorityQueue<>(N);
       // IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>(N);

        for (int i = 0; i < Q; i++) {
            Query13 query = queries.get(i);
            if (query.type == 1) {
                // Insert box index into queue with priority (lower index, higher priority)
                queue.insert(query.index - 1, query.index);
                result[query.index - 1] = -2; // Set query, return -2
            } else {
                // Extract minimum element (nearest box with lower index)
                Integer nearestCat = queue.isEmpty() ? -1 : queue.extract_min().getValue();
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

        int[] output = answerQueries(queries, N);

        // Printing output
        for (int i : output) {
            System.out.print(i + " ");
        }
    }
}
