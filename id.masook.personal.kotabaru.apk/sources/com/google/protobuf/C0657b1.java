package com.google.protobuf;

import androidx.datastore.preferences.protobuf.Z;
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

/* renamed from: com.google.protobuf.b1  reason: case insensitive filesystem */
public final class C0657b1 extends AbstractMap {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f14481g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f14482a;

    /* renamed from: b  reason: collision with root package name */
    public List f14483b = Collections.emptyList();

    /* renamed from: c  reason: collision with root package name */
    public Map f14484c = Collections.emptyMap();

    /* renamed from: d  reason: collision with root package name */
    public boolean f14485d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Z f14486e;

    /* renamed from: f  reason: collision with root package name */
    public Map f14487f = Collections.emptyMap();

    public C0657b1(int i6) {
        this.f14482a = i6;
    }

    public final int a(Comparable comparable) {
        int i6;
        int size = this.f14483b.size();
        int i9 = size - 1;
        if (i9 >= 0) {
            int compareTo = comparable.compareTo(((C0666e1) this.f14483b.get(i9)).f14494a);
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
            int compareTo2 = comparable.compareTo(((C0666e1) this.f14483b.get(i11)).f14494a);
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
        if (this.f14485d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i6) {
        return (Map.Entry) this.f14483b.get(i6);
    }

    public final void clear() {
        b();
        if (!this.f14483b.isEmpty()) {
            this.f14483b.clear();
        }
        if (!this.f14484c.isEmpty()) {
            this.f14484c.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) >= 0 || this.f14484c.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public final Iterable d() {
        if (this.f14484c.isEmpty()) {
            return C0676i.f14502b;
        }
        return this.f14484c.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f14484c.isEmpty() && !(this.f14484c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f14484c = treeMap;
            this.f14487f = treeMap.descendingMap();
        }
        return (SortedMap) this.f14484c;
    }

    public final Set entrySet() {
        if (this.f14486e == null) {
            this.f14486e = new Z(this, 2);
        }
        return this.f14486e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0657b1)) {
            return super.equals(obj);
        }
        C0657b1 b1Var = (C0657b1) obj;
        int size = size();
        if (size != b1Var.size()) {
            return false;
        }
        int size2 = this.f14483b.size();
        if (size2 != b1Var.f14483b.size()) {
            return ((AbstractSet) entrySet()).equals(b1Var.entrySet());
        }
        for (int i6 = 0; i6 < size2; i6++) {
            if (!c(i6).equals(b1Var.c(i6))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f14484c.equals(b1Var.f14484c);
        }
        return true;
    }

    /* renamed from: f */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((C0666e1) this.f14483b.get(a3)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f14483b.isEmpty();
        int i6 = this.f14482a;
        if (isEmpty && !(this.f14483b instanceof ArrayList)) {
            this.f14483b = new ArrayList(i6);
        }
        int i9 = -(a3 + 1);
        if (i9 >= i6) {
            return e().put(comparable, obj);
        }
        if (this.f14483b.size() == i6) {
            C0666e1 e1Var = (C0666e1) this.f14483b.remove(i6 - 1);
            e().put(e1Var.f14494a, e1Var.f14495b);
        }
        this.f14483b.add(i9, new C0666e1(this, comparable, obj));
        return null;
    }

    public final Object g(int i6) {
        b();
        Object obj = ((C0666e1) this.f14483b.remove(i6)).f14495b;
        if (!this.f14484c.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f14483b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C0666e1(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((C0666e1) this.f14483b.get(a3)).f14495b;
        }
        return this.f14484c.get(comparable);
    }

    public final int hashCode() {
        int size = this.f14483b.size();
        int i6 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i6 += ((C0666e1) this.f14483b.get(i9)).hashCode();
        }
        if (this.f14484c.size() > 0) {
            return i6 + this.f14484c.hashCode();
        }
        return i6;
    }

    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return g(a3);
        }
        if (this.f14484c.isEmpty()) {
            return null;
        }
        return this.f14484c.remove(comparable);
    }

    public final int size() {
        return this.f14484c.size() + this.f14483b.size();
    }
}
