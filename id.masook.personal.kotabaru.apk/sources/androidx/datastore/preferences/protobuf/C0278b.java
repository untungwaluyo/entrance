package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: androidx.datastore.preferences.protobuf.b  reason: case insensitive filesystem */
public abstract class C0278b extends AbstractList implements C0297v {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7409a;

    public final void a() {
        if (!this.f7409a) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean addAll(Collection collection) {
        a();
        return super.addAll(collection);
    }

    public final void clear() {
        a();
        super.clear();
    }

    public final boolean equals(Object obj) {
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

    public final int hashCode() {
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

    public final boolean addAll(int i6, Collection collection) {
        a();
        return super.addAll(i6, collection);
    }
}
