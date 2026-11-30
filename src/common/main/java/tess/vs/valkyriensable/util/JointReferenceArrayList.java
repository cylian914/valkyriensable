package tess.vs.valkyriensable.util;

import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

public class JointReferenceArrayList<K> extends ReferenceArrayList<K> {
    private WrapListWithChecked<K, ?>[] wrapped;

    @SafeVarargs
    public JointReferenceArrayList(WrapListWithChecked<K, ?>... wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public boolean isEmpty() {
        for (WrapListWithChecked<K, ?> list : wrapped) {
            if (!list.l().isEmpty())
                return false;
        }
        return true;
    }

    @Override
    public int size() {
        int size = 0;
        for (WrapListWithChecked<K, ?> list : wrapped) {
            size += list.size();
        }
        return size;
    }

    @Override
    public boolean add(K k) {
        for (WrapListWithChecked<K, ?> list : wrapped) {
            if (list.add(k))
                return true;
        }
        return false;
    }


    @Override
    public void add(int index, K k) {
        for (WrapListWithChecked<K, ?> list : wrapped) {
            if (list.add(index, k))
                return;
        }
        return;
    }

    @Override
    public K get(int index) {
        for (WrapListWithChecked<K, ?> list : wrapped) {
            if (index >= list.size())
                index -= list.size();
            else
                return list.l().get(index);
        }
        return null;
    }

    @Override
    public K getLast() {
        return wrapped[wrapped.length - 1].l().getLast();
    }

    @Override
    public K getFirst() {
        return wrapped[0].l().getFirst();
    }

    @Override
    public boolean remove(Object k) {
        for (WrapListWithChecked<K, ?> list: wrapped) {
            if (list.cast(k) != null)
                return list.l().remove(k);
        }
        return false;
    }

    @Override
    public K set(int index, K k) {
        for (WrapListWithChecked<K, ?> list : wrapped) {
            if (index >= list.size())
                index -= list.size();
            else
                return list.set(index, k);
        }
        return null;
    }

    @Override
    public ObjectListIterator<K> iterator() {
        return super.iterator();
    }

    @Override
    public ObjectListIterator<K> listIterator(int index) {
        return new ObjectListIterator<>() {
            int pos = index;
            int last = -1;

            @Override
            public K previous() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                } else {
                    return JointReferenceArrayList.this.get(this.last = --this.pos);
                }
            }

            @Override
            public boolean hasPrevious() {
                return this.pos > 0;
            }

            @Override
            public int nextIndex() {
                return this.pos;
            }

            @Override
            public int previousIndex() {
                return this.pos - 1;
            }

            @Override
            public boolean hasNext() {
                return this.pos < JointReferenceArrayList.this.size();
            }

            @Override
            public K next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                } else {
                    return JointReferenceArrayList.this.get(this.last = this.pos++);
                }
            }

            @Override
            public void add(K k) {
                JointReferenceArrayList.this.add(this.pos++, k);
                this.last = -1;
            }

            public void set(K k) {
                if (this.last == -1) {
                    throw new IllegalStateException();
                } else {
                    JointReferenceArrayList.this.set(this.last, k);
                }
            }

            public void remove() {
                if (this.last == -1) {
                    throw new IllegalStateException();
                } else {
                    JointReferenceArrayList.this.remove(this.last);
                    if (this.last < this.pos) {
                        --this.pos;
                    }

                    this.last = -1;
                }
            }

            public void forEachRemaining(Consumer<? super K> action) {
                while(this.pos < JointReferenceArrayList.this.size()) {
                    action.accept(JointReferenceArrayList.this.get(this.last = this.pos++));
                }

            }

            public int back(int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                } else {
                    int remaining = JointReferenceArrayList.this.size() - this.pos;
                    if (n < remaining) {
                        this.pos -= n;
                    } else {
                        n = remaining;
                        this.pos = 0;
                    }

                    this.last = this.pos;
                    return n;
                }
            }

            public int skip(int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                } else {
                    int remaining = JointReferenceArrayList.this.size() - this.pos;
                    if (n < remaining) {
                        this.pos += n;
                    } else {
                        n = remaining;
                        this.pos = JointReferenceArrayList.this.size();
                    }

                    this.last = this.pos - 1;
                    return n;
                }
            }
        };
    }
}
