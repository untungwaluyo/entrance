package u;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: u.d  reason: case insensitive filesystem */
public final class C1749d implements Collection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f23393a;

    public C1749d(e eVar) {
        this.f23393a = eVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f23393a.clear();
    }

    public final boolean contains(Object obj) {
        if (this.f23393a.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        return this.f23393a.isEmpty();
    }

    public final Iterator iterator() {
        return new C1746a(this.f23393a, 1);
    }

    public final boolean remove(Object obj) {
        e eVar = this.f23393a;
        int a3 = eVar.a(obj);
        if (a3 < 0) {
            return false;
        }
        eVar.h(a3);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        e eVar = this.f23393a;
        int i6 = eVar.f23408c;
        int i9 = 0;
        boolean z9 = false;
        while (i9 < i6) {
            if (collection.contains(eVar.j(i9))) {
                eVar.h(i9);
                i9--;
                i6--;
                z9 = true;
            }
            i9++;
        }
        return z9;
    }

    public final boolean retainAll(Collection collection) {
        e eVar = this.f23393a;
        int i6 = eVar.f23408c;
        int i9 = 0;
        boolean z9 = false;
        while (i9 < i6) {
            if (!collection.contains(eVar.j(i9))) {
                eVar.h(i9);
                i9--;
                i6--;
                z9 = true;
            }
            i9++;
        }
        return z9;
    }

    public final int size() {
        return this.f23393a.f23408c;
    }

    public final Object[] toArray() {
        e eVar = this.f23393a;
        int i6 = eVar.f23408c;
        Object[] objArr = new Object[i6];
        for (int i9 = 0; i9 < i6; i9++) {
            objArr[i9] = eVar.j(i9);
        }
        return objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        e eVar = this.f23393a;
        int i6 = eVar.f23408c;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        }
        for (int i9 = 0; i9 < i6; i9++) {
            objArr[i9] = eVar.j(i9);
        }
        if (objArr.length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
