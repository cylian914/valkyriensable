package tess.vs.valkyriensable.util;

import it.unimi.dsi.fastutil.objects.ObjectCollection;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSpliterator;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;

public class FakeObjectOpenHashSet<T> extends ObjectOpenHashSet<T> {
    public FakeObjectOpenHashSet() {
        super();
    }

    @Override
    public boolean add(T t) {
        return false;
    }

    @Override
    public boolean remove(Object k) {
        return false;
    }

    @Override
    public T get(Object k) {
        return null;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        return false;
    }

    @Override
    public T addOrGet(T t) {
        return t;
    }

    @Override
    public boolean contains(Object k) {
        return false;
    }

    public FakeObjectOpenHashSet(Collection<? extends T> c, float f) {
        super();
    }

    public FakeObjectOpenHashSet(Collection<? extends T> c) {
        super();
    }

    public FakeObjectOpenHashSet(ObjectCollection<? extends T> c, float f) {
        super();
    }

    public FakeObjectOpenHashSet(ObjectCollection<? extends T> c) {
        super();
    }

    public FakeObjectOpenHashSet(Iterator<? extends T> i, float f) {
        super();
    }

    public FakeObjectOpenHashSet(Iterator<? extends T> i) {
        super();
    }

    public FakeObjectOpenHashSet(T[] a, int offset, int length, float f) {
        super();
    }

    public FakeObjectOpenHashSet(T[] a, int offset, int length) {
        super();
    }

    public FakeObjectOpenHashSet(T[] a, float f) {
        super();
    }

    public FakeObjectOpenHashSet(T[] a) {
        super();
    }

    @Override
    public void ensureCapacity(int capacity) {

    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public void forEach(Consumer<? super T> action) {

    }

    @Override
    public boolean trim() {
        return true;
    }

    @Override
    public boolean trim(int n) {
        return true;
    }

    @Override
    protected void rehash(int newN) {
    }

    @Override
    public ObjectOpenHashSet<T> clone() {
        return new FakeObjectOpenHashSet<T>();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FakeObjectOpenHashSet;
    }

    @Override
    public void clear() {

    }
}
