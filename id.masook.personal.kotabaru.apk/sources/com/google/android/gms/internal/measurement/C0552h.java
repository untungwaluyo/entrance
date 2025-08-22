package com.google.android.gms.internal.measurement;

import I4.w;
import android.support.v4.media.session.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.h  reason: case insensitive filesystem */
public abstract class C0552h implements C0582n, C0562j {

    /* renamed from: a  reason: collision with root package name */
    public final String f13546a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f13547b = new HashMap();

    public C0552h(String str) {
        this.f13546a = str;
    }

    public final Boolean a() {
        return Boolean.TRUE;
    }

    public final String b() {
        return this.f13546a;
    }

    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    public abstract C0582n d(w wVar, List list);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0552h)) {
            return false;
        }
        C0552h hVar = (C0552h) obj;
        String str = this.f13546a;
        if (str != null) {
            return str.equals(hVar.f13546a);
        }
        return false;
    }

    public final Iterator f() {
        return new C0557i(this.f13547b.keySet().iterator());
    }

    public final C0582n g(String str) {
        HashMap hashMap = this.f13547b;
        if (hashMap.containsKey(str)) {
            return (C0582n) hashMap.get(str);
        }
        return C0582n.f13587f0;
    }

    public final boolean h(String str) {
        return this.f13547b.containsKey(str);
    }

    public final int hashCode() {
        String str = this.f13546a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void i(String str, C0582n nVar) {
        HashMap hashMap = this.f13547b;
        if (nVar == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, nVar);
        }
    }

    public final C0582n j(String str, w wVar, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C0597q(this.f13546a);
        }
        return h.B(this, new C0597q(str), wVar, arrayList);
    }

    public C0582n k() {
        return this;
    }
}
