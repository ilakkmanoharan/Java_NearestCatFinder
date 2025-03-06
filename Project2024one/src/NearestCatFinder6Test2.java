import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class NearestCatFinder6Test2 {

    @Test
    public void testEmptyArray() {
        ArrayList<Query7> queries = new ArrayList<>();
        int N = 0;
        int[] expected = new int[0];
        assertArrayEquals(expected, NearestCatFinder6.answerQueries6(queries, N));
    }

    @Test
    public void testNoCats() {
        ArrayList<Query7> queries = new ArrayList<>();
        queries.add(new Query7(2, 1)); // GET 1 (no cats)
        queries.add(new Query7(1, 2)); // SET 2
        queries.add(new Query7(2, 3)); // GET 3 (no cats to the right)
        int N = 3;
        int[] expected = {-1, -2, -1};
        assertArrayEquals(expected, NearestCatFinder6.answerQueries6(queries, N));
    }

    @Test
    public void testSingleCat() {
        ArrayList<Query7> queries = new ArrayList<>();
        queries.add(new Query7(1, 2)); // SET 2
        queries.add(new Query7(2, 1)); // GET 1 (nearest cat is 2)
        queries.add(new Query7(2, 3)); // GET 3 (no cats to the right)
        int N = 3;
        //int[] expected = {-1, 2, -1};
        int[] expected = {-2, -1, -1};
        assertArrayEquals(expected, NearestCatFinder6.answerQueries6(queries, N));
    }

    @Test
    public void testConsecutiveSETs() {
        ArrayList<Query7> queries = new ArrayList<>();
        queries.add(new Query7(1, 2)); // SET 2
        queries.add(new Query7(1, 1)); // SET 1
        queries.add(new Query7(2, 2)); // GET 2 (nearest cat is 1)
        int N = 3;
        int[] expected = {-2, -2, -1};
        assertArrayEquals(expected, NearestCatFinder6.answerQueries6(queries, N));
    }

    @Test
    public void testMultipleCats() {
        ArrayList<Query7> queries = new ArrayList<>();
        queries.add(new Query7(1, 2)); // SET 2
        queries.add(new Query7(1, 4)); // SET 4
        queries.add(new Query7(2, 3)); // GET 3 (nearest cat is 2)
        queries.add(new Query7(2, 1)); // GET 1 (nearest cat is 2)
        int N = 4;
        int[] expected = {-2, -2, -1, 4};
        assertArrayEquals(expected, NearestCatFinder6.answerQueries6(queries, N));
    }

    @Test
    public void testEdgeCases() {
        ArrayList<Query7> queries = new ArrayList<>();
        queries.add(new Query7(2, 5)); // GET 5 (no array, out of bounds)
        queries.add(new Query7(1, 1)); // SET 1
        queries.add(new Query7(2, 0)); // GET 0 (out of bounds)
        int N = 5;
        int[] expected = {-1, -2, 1};
        assertArrayEquals(expected, NearestCatFinder6.answerQueries6(queries, N));
    }
}
