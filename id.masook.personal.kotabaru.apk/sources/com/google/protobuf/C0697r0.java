package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.r0  reason: case insensitive filesystem */
public final class C0697r0 extends C0661d implements C0699s0, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public final List f14553b;

    static {
        new C0697r0();
    }

    public C0697r0(ArrayList arrayList) {
        super(true);
        this.f14553b = arrayList;
    }

    public final void add(int i6, Object obj) {
        a();
        this.f14553b.add(i6, (String) obj);
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        return addAll(this.f14553b.size(), collection);
    }

    public final void clear() {
        a();
        this.f14553b.clear();
        this.modCount++;
    }

    public final Object get(int i6) {
        String str;
        List list = this.f14553b;
        Object obj = list.get(i6);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof C0691o) {
            C0691o oVar = (C0691o) obj;
            str = oVar.m();
            if (oVar.h()) {
                list.set(i6, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, C0690n0.f14517a);
            C0676i iVar = B1.f14347a;
            if (B1.f14347a.X(bArr, 0, bArr.length) == 0) {
                list.set(i6, str);
            }
        }
        return str;
    }

    public final C0688m0 n(int i6) {
        List list = this.f14553b;
        if (i6 >= list.size()) {
            ArrayList arrayList = new ArrayList(i6);
            arrayList.addAll(list);
            return new C0697r0(arrayList);
        }
        throw new IllegalArgumentException();
    }

    public final void o(C0691o oVar) {
        a();
        this.f14553b.add(oVar);
        this.modCount++;
    }

    public final C0699s0 p() {
        if (this.f14488a) {
            return new t1(this);
        }
        return this;
    }

    public final Object remove(int i6) {
        a();
        Object remove = this.f14553b.remove(i6);
        this.modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof C0691o) {
            return ((C0691o) remove).m();
        }
        return new String((byte[]) remove, C0690n0.f14517a);
    }

    public final Object set(int i6, Object obj) {
        a();
        Object obj2 = this.f14553b.set(i6, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof C0691o) {
            return ((C0691o) obj2).m();
        }
        return new String((byte[]) obj2, C0690n0.f14517a);
    }

    public final int size() {
        return this.f14553b.size();
    }

    public final Object w(int i6) {
        return this.f14553b.get(i6);
    }

    public final List y() {
        return Collections.unmodifiableList(this.f14553b);
    }

    public C0697r0() {
        super(false);
        this.f14553b = Collections.emptyList();
    }

    public final boolean addAll(int i6, Collection collection) {
        a();
        if (collection instanceof C0699s0) {
            collection = ((C0699s0) collection).y();
        }
        boolean addAll = this.f14553b.addAll(i6, collection);
        this.modCount++;
        return addAll;
    }

    public C0697r0(int i6) {
        this(new ArrayList(i6));
    }
}
