package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public abstract class T1 extends AbstractList implements C0585n2 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13344a;

    public T1(boolean z9) {
        this.f13344a = z9;
    }

    public final boolean a() {
        return this.f13344a;
    }

    public final boolean addAll(int i6, Collection collection) {
        c();
        return super.addAll(i6, collection);
    }

    public final void b() {
        if (this.f13344a) {
            this.f13344a = false;
        }
    }

    public final void c() {
        if (!this.f13344a) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        c();
        super.clear();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i6 = 0; i6 < size; i6++) {
            if (!get(i6).equals(list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i9 = 0; i9 < size; i9++) {
            i6 = (i6 * 31) + get(i9).hashCode();
        }
        return i6;
    }

    public abstract Object remove(int i6);

    public final boolean remove(Object obj) {
        c();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        c();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        c();
        return super.retainAll(collection);
    }

    public boolean addAll(Collection collection) {
        c();
        return super.addAll(collection);
    }
}
