package tess.vs.valkyriensable.util;

import java.util.Objects;

@FunctionalInterface
public interface TriConsumer<T1, T2, T3> {
    void accept(T1 var1, T2 var2, T3 var3);

    default TriConsumer<T1, T2, T3> andThen(TriConsumer<? super T1, ? super T2, ? super T3> after) {
        Objects.requireNonNull(after);
        return (var1, var2, var3) -> {
            this.accept(var1, var2, var3);
            after.accept(var1, var2, var3);
        };
    }
}
