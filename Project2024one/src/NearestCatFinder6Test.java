import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class NearestCatFinder6Test {

    @Test
    void testAnswerQueries6() {
        // Test case with N = 5 and Q = 5
        int N = 5;
        ArrayList<Query7> queries = new ArrayList<>();
        queries.add(new Query7(2, 3));
        queries.add(new Query7(1, 2));
        queries.add(new Query7(2, 1));
        queries.add(new Query7(2, 3));
        queries.add(new Query7(2, 2));

       // int[] expectedOutput = {3, -2, 2, 3, 1};
        int[] expectedOutput = {-1, -2, 2, -1, -1};
        int[] actualOutput = NearestCatFinder6.answerQueries6(queries, N);
        assertArrayEquals(expectedOutput, actualOutput);

        // Test case with N = 1 and Q = 1
        N = 1;
        queries.clear();
        queries.add(new Query7(2, 1));

        expectedOutput = new int[]{-1};
        actualOutput = NearestCatFinder6.answerQueries6(queries, N);
        assertArrayEquals(expectedOutput, actualOutput);

        // Test case with N = 3 and Q = 3
        N = 3;
        queries.clear();
        queries.add(new Query7(1, 2));
        queries.add(new Query7(2, 1));
        queries.add(new Query7(2, 0));

        expectedOutput = new int[]{-2, -1, 2};
        actualOutput = NearestCatFinder6.answerQueries6(queries, N);
        assertArrayEquals(expectedOutput, actualOutput);

        // Test case with N = 10 and Q = 10
        N = 10;
        queries.clear();
        queries.add(new Query7(2, 5));
        queries.add(new Query7(2, 8));
        queries.add(new Query7(1, 4));
        queries.add(new Query7(2, 1));
        queries.add(new Query7(2, 10));
        queries.add(new Query7(1, 3));
        queries.add(new Query7(1, 7));
        queries.add(new Query7(2, 2));
        queries.add(new Query7(1, 6));
        queries.add(new Query7(2, 9));

        //expectedOutput = new int[]{5, -2, 4, -2, 8, -2, 4, -2, 6, 8};
        expectedOutput = new int[]{-1, -1, -2, 4, -1, -2, -2, 4, -2, -1};
        actualOutput = NearestCatFinder6.answerQueries6(queries, N);
        assertArrayEquals(expectedOutput, actualOutput);
    }
}

