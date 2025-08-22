package com.facetec.sdk;

import android.os.Process;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

public final class fo<E> extends ey<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final ex f11360c = new ex() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11363a;

        /* renamed from: b  reason: collision with root package name */
        public static int f11364b;

        public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
            Type a3 = gjVar.a();
            if (!(a3 instanceof GenericArrayType) && (!(a3 instanceof Class) || !((Class) a3).isArray())) {
                return null;
            }
            Type b9 = fd.b(a3);
            return new fo(eaVar, eaVar.d(gj.d(b9)), fd.c(b9));
        }

        public static int a() {
            int i6 = f11364b;
            int i9 = i6 % 5046532;
            f11364b = i6 + 1;
            if (i9 != 0) {
                return f11363a;
            }
            int myPid = Process.myPid();
            f11363a = myPid;
            return myPid;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final ey<E> f11361a;

    /* renamed from: d  reason: collision with root package name */
    private final Class<E> f11362d;

    public fo(ea eaVar, ey<E> eyVar, Class<E> cls) {
        this.f11361a = new fy(eaVar, eyVar, cls);
        this.f11362d = cls;
    }

    public final Object b(gm gmVar) {
        if (gmVar.h() == gi.NULL) {
            gmVar.m();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        gmVar.a();
        while (gmVar.d()) {
            arrayList.add(this.f11361a.b(gmVar));
        }
        gmVar.e();
        int size = arrayList.size();
        if (!this.f11362d.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance(this.f11362d, size));
        }
        Object newInstance = Array.newInstance(this.f11362d, size);
        for (int i6 = 0; i6 < size; i6++) {
            Array.set(newInstance, i6, arrayList.get(i6));
        }
        return newInstance;
    }

    public final void b(gr grVar, Object obj) {
        if (obj == null) {
            grVar.f();
            return;
        }
        grVar.e();
        int length = Array.getLength(obj);
        for (int i6 = 0; i6 < length; i6++) {
            this.f11361a.b(grVar, Array.get(obj, i6));
        }
        grVar.a();
    }
}
