package programming.FirstClassFuncions.interfaces;

/** Functional interface for no-arg function (Supplier is a standard interface in Java) */
@FunctionalInterface
public interface NoArgFunction<R> {
    R apply();
}
