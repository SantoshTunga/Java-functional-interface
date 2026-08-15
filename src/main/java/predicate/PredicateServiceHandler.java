package predicate;

import java.util.List;
import java.util.Objects;

public class PredicateServiceHandler {

    public static void testPredicate() {
        // actual java  Predicate

        List<Integer> data = List.of(1, 2, 3, 4, 5, 6, -1, 7, 8, 9);
        // 1. Matches exactly (Integer)
        PredicateService<Integer> predicateEven = (t) -> t % 2 == 0;

        data.stream().filter(predicateEven::checkData).
                forEach(x -> IO.println(" even data " + x));

        // 2. Match Number
        PredicateService<Number> predicateNonZero = t -> t.intValue() > 0;

        data.stream().filter(predicateNonZero::checkData).
                forEach(x -> IO.println(" Non zero data " + x));

        // 3. Object match
        PredicateService<Number> predicateNotnull = Objects::nonNull;

        data.stream().filter(predicateNotnull::checkData).
                forEach(x -> IO.println(" Not null data " + x));


    }

    public static void main() {
        testPredicate();
    }
}
