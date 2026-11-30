package tess.vs.valkyriensable.util;


import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public record WrapListWithChecked<BASE, T extends BASE>(Function<Object, Boolean> checker, List<T> l) {
    @SuppressWarnings("UNCHECKED_CAST")
    public T cast(Object value) {
        if (checker.apply(value))
            return (T) value;
        return null;
    }

    public int size() {
        return l.size();
    }

    public boolean add(BASE value) {
        T casted = cast(value);
        if (casted == null)
            return false;
        return l.add(casted);
    }

    public boolean add(int index, BASE value) {
        T casted = cast(value);
        if (casted == null)
            return false;
        l.add(index, casted);
        return true;
    }

    public BASE set(int index, BASE value) {
        T casted = cast(value);
        if (casted == null)
            return null;
        return l.set(index, casted);
    }
}
