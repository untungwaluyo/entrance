package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.Z;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public final class K2 extends AbstractMap {

    /* renamed from: a  reason: collision with root package name */
    public Object[] f13268a;

    /* renamed from: b  reason: collision with root package name */
    public int f13269b;

    /* renamed from: c  reason: collision with root package name */
    public Map f13270c = Collections.emptyMap();

    /* renamed from: d  reason: collision with root package name */
    public boolean f13271d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Z f13272e;

    /* renamed from: f  reason: collision with root package name */
    public Map f13273f = Collections.emptyMap();

    public final L2 a(int i6) {
        if (i6 < this.f13269b) {
            return (L2) this.f13268a[i6];
        }
        throw new ArrayIndexOutOfBoundsException(i6);
    }

    public final Set b() {
        if (this.f13270c.isEmpty()) {
            return Collections.emptySet();
        }
        return this.f13270c.entrySet();
    }

    /* renamed from: c */
    public final Object put(Comparable comparable, Object obj) {
        f();
        int e9 = e(comparable);
        if (e9 >= 0) {
            return ((L2) this.f13268a[e9]).setValue(obj);
        }
        f();
        if (this.f13268a == null) {
            this.f13268a = new Object[16];
        }
        int i6 = -(e9 + 1);
        if (i6 >= 16) {
            return g().put(comparable, obj);
        }
        if (this.f13269b == 16) {
            L2 l22 = (L2) this.f13268a[15];
            this.f13269b = 15;
            g().put(l22.f13276a, l22.f13277b);
        }
        Object[] objArr = this.f13268a;
        int length = objArr.length;
        System.arraycopy(objArr, i6, objArr, i6 + 1, 15 - i6);
        this.f13268a[i6] = new L2(this, comparable, obj);
        this.f13269b++;
        return null;
    }

    public final void clear() {
        f();
        if (this.f13269b != 0) {
            this.f13268a = null;
            this.f13269b = 0;
        }
        if (!this.f13270c.isEmpty()) {
            this.f13270c.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (e(comparable) >= 0 || this.f13270c.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public final Object d(int i6) {
        f();
        Object[] objArr = this.f13268a;
        Object obj = ((L2) objArr[i6]).f13277b;
        System.arraycopy(objArr, i6 + 1, objArr, i6, (this.f13269b - i6) - 1);
        this.f13269b--;
        if (!this.f13270c.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            Object[] objArr2 = this.f13268a;
            int i9 = this.f13269b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i9] = new L2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f13269b++;
            it.remove();
        }
        return obj;
    }

    public final int e(Comparable comparable) {
        int i6 = this.f13269b;
        int i9 = i6 - 1;
        int i10 = 0;
        if (i9 >= 0) {
            int compareTo = comparable.compareTo(((L2) this.f13268a[i9]).f13276a);
            if (compareTo > 0) {
                return -(i6 + 1);
            }
            if (compareTo == 0) {
                return i9;
            }
        }
        while (i10 <= i9) {
            int i11 = (i10 + i9) / 2;
            int compareTo2 = comparable.compareTo(((L2) this.f13268a[i11]).f13276a);
            if (compareTo2 < 0) {
                i9 = i11 - 1;
            } else if (compareTo2 <= 0) {
                return i11;
            } else {
                i10 = i11 + 1;
            }
        }
        return -(i10 + 1);
    }

    public final Set entrySet() {
        if (this.f13272e == null) {
            this.f13272e = new Z(this, 1);
        }
        return this.f13272e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K2)) {
            return super.equals(obj);
        }
        K2 k2 = (K2) obj;
        int size = size();
        if (size != k2.size()) {
            return false;
        }
        int i6 = this.f13269b;
        if (i6 != k2.f13269b) {
            return entrySet().equals(k2.entrySet());
        }
        for (int i9 = 0; i9 < i6; i9++) {
            if (!a(i9).equals(k2.a(i9))) {
                return false;
            }
        }
        if (i6 != size) {
            return this.f13270c.equals(k2.f13270c);
        }
        return true;
    }

    public final void f() {
        if (this.f13271d) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap g() {
        f();
        if (this.f13270c.isEmpty() && !(this.f13270c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f13270c = treeMap;
            this.f13273f = treeMap.descendingMap();
        }
        return (SortedMap) this.f13270c;
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e9 = e(comparable);
        if (e9 >= 0) {
            return ((L2) this.f13268a[e9]).f13277b;
        }
        return this.f13270c.get(comparable);
    }

    public final int hashCode() {
        int i6 = this.f13269b;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 += this.f13268a[i10].hashCode();
        }
        if (this.f13270c.size() > 0) {
            return this.f13270c.hashCode() + i9;
        }
        return i9;
    }

    public final Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int e9 = e(comparable);
        if (e9 >= 0) {
            return d(e9);
        }
        if (this.f13270c.isEmpty()) {
            return null;
        }
        return this.f13270c.remove(comparable);
    }

    public final int size() {
        return this.f13270c.size() + this.f13269b;
    }
}
