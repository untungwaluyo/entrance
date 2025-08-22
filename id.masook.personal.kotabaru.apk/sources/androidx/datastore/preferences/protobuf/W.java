package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public final class W extends AbstractMap {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f7393f = 0;

    /* renamed from: a  reason: collision with root package name */
    public List f7394a;

    /* renamed from: b  reason: collision with root package name */
    public Map f7395b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7396c;

    /* renamed from: d  reason: collision with root package name */
    public volatile Z f7397d;

    /* renamed from: e  reason: collision with root package name */
    public Map f7398e;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractMap, androidx.datastore.preferences.protobuf.W] */
    public static W f() {
        ? abstractMap = new AbstractMap();
        abstractMap.f7394a = Collections.emptyList();
        abstractMap.f7395b = Collections.emptyMap();
        abstractMap.f7398e = Collections.emptyMap();
        return abstractMap;
    }

    public final int a(Comparable comparable) {
        int i6;
        int size = this.f7394a.size();
        int i9 = size - 1;
        if (i9 >= 0) {
            int compareTo = comparable.compareTo(((X) this.f7394a.get(i9)).f7399a);
            if (compareTo > 0) {
                i6 = size + 1;
                return -i6;
            } else if (compareTo == 0) {
                return i9;
            }
        }
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) / 2;
            int compareTo2 = comparable.compareTo(((X) this.f7394a.get(i11)).f7399a);
            if (compareTo2 < 0) {
                i9 = i11 - 1;
            } else if (compareTo2 <= 0) {
                return i11;
            } else {
                i10 = i11 + 1;
            }
        }
        i6 = i10 + 1;
        return -i6;
    }

    public final void b() {
        if (this.f7396c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i6) {
        return (Map.Entry) this.f7394a.get(i6);
    }

    public final void clear() {
        b();
        if (!this.f7394a.isEmpty()) {
            this.f7394a.clear();
        }
        if (!this.f7395b.isEmpty()) {
            this.f7395b.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) >= 0 || this.f7395b.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public final Set d() {
        if (this.f7395b.isEmpty()) {
            return Collections.emptySet();
        }
        return this.f7395b.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f7395b.isEmpty() && !(this.f7395b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f7395b = treeMap;
            this.f7398e = treeMap.descendingMap();
        }
        return (SortedMap) this.f7395b;
    }

    public final Set entrySet() {
        if (this.f7397d == null) {
            this.f7397d = new Z(this, 0);
        }
        return this.f7397d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return super.equals(obj);
        }
        W w7 = (W) obj;
        int size = size();
        if (size != w7.size()) {
            return false;
        }
        int size2 = this.f7394a.size();
        if (size2 != w7.f7394a.size()) {
            return ((AbstractSet) entrySet()).equals(w7.entrySet());
        }
        for (int i6 = 0; i6 < size2; i6++) {
            if (!c(i6).equals(w7.c(i6))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f7395b.equals(w7.f7395b);
        }
        return true;
    }

    /* renamed from: g */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((X) this.f7394a.get(a3)).setValue(obj);
        }
        b();
        if (this.f7394a.isEmpty() && !(this.f7394a instanceof ArrayList)) {
            this.f7394a = new ArrayList(16);
        }
        int i6 = -(a3 + 1);
        if (i6 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f7394a.size() == 16) {
            X x = (X) this.f7394a.remove(15);
            e().put(x.f7399a, x.f7400b);
        }
        this.f7394a.add(i6, new X(this, comparable, obj));
        return null;
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((X) this.f7394a.get(a3)).f7400b;
        }
        return this.f7395b.get(comparable);
    }

    public final Object h(int i6) {
        b();
        Object obj = ((X) this.f7394a.remove(i6)).f7400b;
        if (!this.f7395b.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f7394a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new X(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    public final int hashCode() {
        int size = this.f7394a.size();
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += ((X) this.f7394a.get(i9)).hashCode();
        }
        if (this.f7395b.size() > 0) {
            return i6 + this.f7395b.hashCode();
        }
        return i6;
    }

    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return h(a3);
        }
        if (this.f7395b.isEmpty()) {
            return null;
        }
        return this.f7395b.remove(comparable);
    }

    public final int size() {
        return this.f7395b.size() + this.f7394a.size();
    }
}
