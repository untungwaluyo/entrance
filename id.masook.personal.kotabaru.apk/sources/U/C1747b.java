package u;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: u.b  reason: case insensitive filesystem */
public final class C1747b implements Set {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f23388a;

    public C1747b(e eVar) {
        this.f23388a = eVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f23388a.clear();
    }

    public final boolean contains(Object obj) {
        return this.f23388a.containsKey(obj);
    }

    public final boolean containsAll(Collection collection) {
        return this.f23388a.k(collection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            e eVar = this.f23388a;
            try {
                if (eVar.f23408c != set.size() || !eVar.k(set)) {
                    return false;
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        e eVar = this.f23388a;
        int i9 = 0;
        for (int i10 = eVar.f23408c - 1; i10 >= 0; i10--) {
            Object f9 = eVar.f(i10);
            if (f9 == null) {
                i6 = 0;
            } else {
                i6 = f9.hashCode();
            }
            i9 += i6;
        }
        return i9;
    }

    public final boolean isEmpty() {
        return this.f23388a.isEmpty();
    }

    public final Iterator iterator() {
        return new C1746a(this.f23388a, 0);
    }

    public final boolean remove(Object obj) {
        e eVar = this.f23388a;
        int d9 = eVar.d(obj);
        if (d9 < 0) {
            return false;
        }
        eVar.h(d9);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        return this.f23388a.l(collection);
    }

    public final boolean retainAll(Collection collection) {
        e eVar = this.f23388a;
        int i6 = eVar.f23408c;
        for (int i9 = i6 - 1; i9 >= 0; i9--) {
            if (!collection.contains(eVar.f(i9))) {
                eVar.h(i9);
            }
        }
        if (i6 != eVar.f23408c) {
            return true;
        }
        return false;
    }

    public final int size() {
        return this.f23388a.f23408c;
    }

    public final Object[] toArray() {
        e eVar = this.f23388a;
        int i6 = eVar.f23408c;
        Object[] objArr = new Object[i6];
        for (int i9 = 0; i9 < i6; i9++) {
            objArr[i9] = eVar.f(i9);
        }
        return objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        e eVar = this.f23388a;
        int i6 = eVar.f23408c;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        }
        for (int i9 = 0; i9 < i6; i9++) {
            objArr[i9] = eVar.f(i9);
        }
        if (objArr.length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
