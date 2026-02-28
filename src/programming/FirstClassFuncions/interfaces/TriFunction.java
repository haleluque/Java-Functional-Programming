package programming.FirstClassFuncions.interfaces;

/** Functional interface for 3 parameters (Java does not include TriFunction) */
@FunctionalInterface
public interface TriFunction<A, B, C, R> {
    R apply(A a, B b, C c);
}
