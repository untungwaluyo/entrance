package io.sentry;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: io.sentry.g  reason: case insensitive filesystem */
public final class C1206g extends AbstractCollection implements Queue, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final transient Object[] f18953a;

    /* renamed from: b  reason: collision with root package name */
    public transient int f18954b = 0;

    /* renamed from: c  reason: collision with root package name */
    public transient int f18955c = 0;

    /* renamed from: d  reason: collision with root package name */
    public transient boolean f18956d = false;

    /* renamed from: e  reason: collision with root package name */
    public final int f18957e;

    public C1206g(int i6) {
        if (i6 > 0) {
            Object[] objArr = new Object[i6];
            this.f18953a = objArr;
            this.f18957e = objArr.length;
            return;
        }
        throw new IllegalArgumentException("The size must be greater than 0");
    }

    public final boolean add(Object obj) {
        if (obj != null) {
            int size = size();
            int i6 = this.f18957e;
            if (size == i6) {
                remove();
            }
            int i9 = this.f18955c;
            int i10 = i9 + 1;
            this.f18955c = i10;
            this.f18953a[i9] = obj;
            if (i10 >= i6) {
                this.f18955c = 0;
            }
            if (this.f18955c == this.f18954b) {
                this.f18956d = true;
            }
            return true;
        }
        throw new NullPointerException("Attempted to add null object to queue");
    }

    public final void clear() {
        this.f18956d = false;
        this.f18954b = 0;
        this.f18955c = 0;
        Arrays.fill(this.f18953a, (Object) null);
    }

    public final Object element() {
        if (!isEmpty()) {
            return peek();
        }
        throw new NoSuchElementException("queue is empty");
    }

    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new C1202f(this);
    }

    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }

    public final Object peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f18953a[this.f18954b];
    }

    public final Object poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    public final Object remove() {
        if (!isEmpty()) {
            int i6 = this.f18954b;
            Object[] objArr = this.f18953a;
            Object obj = objArr[i6];
            if (obj != null) {
                int i9 = i6 + 1;
                this.f18954b = i9;
                objArr[i6] = null;
                if (i9 >= this.f18957e) {
                    this.f18954b = 0;
                }
                this.f18956d = false;
            }
            return obj;
        }
        throw new NoSuchElementException("queue is empty");
    }

    public final int size() {
        int i6 = this.f18955c;
        int i9 = this.f18954b;
        int i10 = this.f18957e;
        if (i6 < i9) {
            return (i10 - i9) + i6;
        }
        if (i6 != i9) {
            return i6 - i9;
        }
        if (this.f18956d) {
            return i10;
        }
        return 0;
    }
}
