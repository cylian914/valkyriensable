package tess.vs.valkyriensable.util;


import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Long2ObjectOpenHashMapListView<K> implements List<K> {
    private Long2ObjectOpenHashMap<K> instance;


    private static Field valueField;
    static {
        try {
            valueField = Long2ObjectOpenHashMap.class.getDeclaredField("value");
            valueField.setAccessible(true);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
    public K[] getValueArray() {
        K[] value;
        try {
            value = (K[])valueField.get(instance);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return value;
    }

    public Long2ObjectOpenHashMapListView(Long2ObjectOpenHashMap<K> instance) {
        this.instance = instance;
    }

    @Override
    public int size() {
        return instance.size();
    }

    @Override
    public boolean isEmpty() {
        return instance.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return instance.containsValue(o);
    }

    @Override
    public @NotNull Iterator<K> iterator() {
        return instance.values().iterator();
    }

    @Override
    public Object @NotNull [] toArray() {
        return instance.values().toArray();
    }

    @Override
    public <T> T @NotNull [] toArray(T @NotNull [] ts) {
        return instance.values().toArray(ts);
    }

    @Override
    public boolean add(K k) {
        return false;
    }

    @Override
    public boolean remove(Object o) {
        return false;
    }

    @Override
    public boolean containsAll(@NotNull Collection<?> collection) {
        return instance.values().containsAll(collection);
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends K> collection) {
        return false;
    }

    @Override
    public boolean addAll(int i, @NotNull Collection<? extends K> collection) {
        return false;
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> collection) {
        return false;
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> collection) {
        return false;
    }

    @Override
    public void clear() {

    }

    @Override
    public K get(int i) {
        if (isEmpty())
            return null;
        Iterator<K> iterator = instance.values().iterator();
        K value = iterator.next();
        while (i > 0) {
            i -= 1;
            if (!iterator.hasNext())
                return null;
            value = iterator.next();
        }
        return value;
    }

    @Override
    public K set(int i, K k) {
        return null;
    }

    @Override
    public void add(int i, K k) {

    }

    @Override
    public K remove(int i) {
        return null;
    }

    @Override
    public int indexOf(Object o) {
        if (isEmpty())
            return -1;
        Iterator<K> iterator = instance.values().iterator();
        int i = 0;
        while (iterator.hasNext()) {
            if (iterator.next() == o)
                return i;
            i += 1;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        return indexOf(o);
    }

    @Override
    public @NotNull ListIterator<K> listIterator() {
        return listIterator(0);
    }

    @Override
    public @NotNull ListIterator<K> listIterator(int i) {
        return new ListIterator<>() {
            int index = i;
            ObjectIterator<K> iterator = Long2ObjectOpenHashMapListView.this.instance.values().iterator();


            @Override
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override
            public K next() {
                index++;
                return iterator.next();
            }

            @Override
            public boolean hasPrevious() {
                return index > 0;
            }

            @Override
            public K previous() {
                index--;
                iterator = Long2ObjectOpenHashMapListView.this.instance.values().iterator();
                iterator.skip(index);
                return iterator.next();
            }

            @Override
            public int nextIndex() {
                return index + 1;
            }

            @Override
            public int previousIndex() {
                return index - 1;
            }

            @Override
            public void remove() {
                iterator.remove();
            }

            @Override
            public void set(K k) {
            }

            @Override
            public void add(K k) {
            }
        };
    }

    //TODO too lazy to do it now
    @Override
    public @NotNull List<K> subList(int i, int i1) {
        return List.of();
    }
}
