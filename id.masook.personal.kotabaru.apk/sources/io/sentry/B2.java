package io.sentry;

import io.sentry.util.a;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;

public final class B2 implements Queue, Collection, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Queue f17978a;

    /* renamed from: b  reason: collision with root package name */
    public final a f17979b = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r1v1, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public B2(Queue queue) {
        this.f17978a = queue;
    }

    public final boolean add(Object obj) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean add = this.f17978a.add(obj);
            a3.close();
            return add;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean addAll(Collection collection) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean addAll = this.f17978a.addAll(collection);
            a3.close();
            return addAll;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void clear() {
        C1245q a3 = this.f17979b.a();
        try {
            this.f17978a.clear();
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean contains(Object obj) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean contains = this.f17978a.contains(obj);
            a3.close();
            return contains;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean containsAll(Collection collection) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean containsAll = this.f17978a.containsAll(collection);
            a3.close();
            return containsAll;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object element() {
        C1245q a3 = this.f17979b.a();
        try {
            Object element = this.f17978a.element();
            a3.close();
            return element;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        C1245q a3 = this.f17979b.a();
        try {
            boolean equals = this.f17978a.equals(obj);
            a3.close();
            return equals;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final int hashCode() {
        C1245q a3 = this.f17979b.a();
        try {
            int hashCode = this.f17978a.hashCode();
            a3.close();
            return hashCode;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean isEmpty() {
        C1245q a3 = this.f17979b.a();
        try {
            boolean isEmpty = this.f17978a.isEmpty();
            a3.close();
            return isEmpty;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Iterator iterator() {
        return this.f17978a.iterator();
    }

    public final boolean offer(Object obj) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean offer = this.f17978a.offer(obj);
            a3.close();
            return offer;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object peek() {
        C1245q a3 = this.f17979b.a();
        try {
            Object peek = this.f17978a.peek();
            a3.close();
            return peek;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object poll() {
        C1245q a3 = this.f17979b.a();
        try {
            Object poll = this.f17978a.poll();
            a3.close();
            return poll;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object remove() {
        C1245q a3 = this.f17979b.a();
        try {
            Object remove = this.f17978a.remove();
            a3.close();
            return remove;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean removeAll(Collection collection) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean removeAll = this.f17978a.removeAll(collection);
            a3.close();
            return removeAll;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean retainAll(Collection collection) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean retainAll = this.f17978a.retainAll(collection);
            a3.close();
            return retainAll;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final int size() {
        C1245q a3 = this.f17979b.a();
        try {
            int size = this.f17978a.size();
            a3.close();
            return size;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object[] toArray() {
        C1245q a3 = this.f17979b.a();
        try {
            Object[] array = this.f17978a.toArray();
            a3.close();
            return array;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final String toString() {
        C1245q a3 = this.f17979b.a();
        try {
            String obj = this.f17978a.toString();
            a3.close();
            return obj;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean remove(Object obj) {
        C1245q a3 = this.f17979b.a();
        try {
            boolean remove = this.f17978a.remove(obj);
            a3.close();
            return remove;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object[] toArray(Object[] objArr) {
        C1245q a3 = this.f17979b.a();
        try {
            Object[] array = this.f17978a.toArray(objArr);
            a3.close();
            return array;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
