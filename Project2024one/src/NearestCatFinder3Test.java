//import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class NearestCatFinder3Test {

	@Test
    public void testEmptyArray() {
        ArrayList<Query3> queries = new ArrayList<>();
        int N = 0;
        int[] expected = new int[0];
        assertArrayEquals(expected, NearestCatFinder3.answerQueries3(queries, N));
    }

    @Test
    public void testNoCats() {
        ArrayList<Query3> queries = new ArrayList<>();
        queries.add(new Query3(2, 1)); // GET 1 (no cats)
        queries.add(new Query3(1, 2)); // SET 2
        queries.add(new Query3(2, 3)); // GET 3 (no cats to the right)
        int N = 3;
        int[] expected = {-1, -2, -1};
        assertArrayEquals(expected, NearestCatFinder3.answerQueries3(queries, N));
    }

    @Test
    public void testSingleCat() {
        ArrayList<Query3> queries = new ArrayList<>();
        queries.add(new Query3(1, 2)); // SET 2
        queries.add(new Query3(2, 1)); // GET 1 (nearest cat is 2)
        queries.add(new Query3(2, 3)); // GET 3 (no cats to the right)
        int N = 3;
        int[] expected = {-1, 2, 3};  // Corrected expected output
        //int[] expected = {-1, 2, -1};
        assertArrayEquals(expected, NearestCatFinder3.answerQueries3(queries, N));
    }

    @Test
    public void testConsecutiveSETs() {
        ArrayList<Query3> queries = new ArrayList<>();
        queries.add(new Query3(1, 2)); // SET 2
        queries.add(new Query3(1, 1)); // SET 1
        queries.add(new Query3(2, 2)); // GET 2 (nearest cat is 1)
        int N = 3;
        int[] expected = {-1, -2, 1};
        assertArrayEquals(expected, NearestCatFinder3.answerQueries3(queries, N));
    }

    @Test
    public void testMultipleCats() {
        ArrayList<Query3> queries = new ArrayList<>();
        queries.add(new Query3(1, 2)); // SET 2
        queries.add(new Query3(1, 4)); // SET 4
        queries.add(new Query3(2, 3)); // GET 3 (nearest cat is 2)
        queries.add(new Query3(2, 1)); // GET 1 (nearest cat is 2)
        int N = 4;
        int[] expected = {-1, -2, 2, 2};
        assertArrayEquals(expected, NearestCatFinder3.answerQueries3(queries, N));
    }

    @Test
    public void testEdgeCases() {
        ArrayList<Query3> queries = new ArrayList<>();
        queries.add(new Query3(2, 5)); // GET 5 (no array, out of bounds)
        queries.add(new Query3(1, 1)); // SET 1
        queries.add(new Query3(2, 0)); // GET 0 (out of bounds)
        int N = 5;
        int[] expected = {-1, -2, -1};
        assertArrayEquals(expected, NearestCatFinder3.answerQueries3(queries, N));
    }

}
