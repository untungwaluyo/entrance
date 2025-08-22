package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.d  reason: case insensitive filesystem */
public abstract class C0661d extends AbstractList implements C0688m0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14488a;

    public C0661d(boolean z9) {
        this.f14488a = z9;
    }

    public final void a() {
        if (!this.f14488a) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean add(Object obj) {
        a();
        return super.add(obj);
    }

    public boolean addAll(Collection collection) {
        a();
        return super.addAll(collection);
    }

    public final boolean b() {
        return this.f14488a;
    }

    public void clear() {
        a();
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
        a();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        a();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        a();
        return super.retainAll(collection);
    }

    public boolean addAll(int i6, Collection collection) {
        a();
        return super.addAll(i6, collection);
    }
}
