package predicate;

@FunctionalInterface
public interface PredicateService<T> {

    boolean checkData(T t);

}
