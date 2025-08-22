package com.google.android.gms.internal.measurement;

import I4.w;
import android.support.v4.media.session.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.k  reason: case insensitive filesystem */
public class C0567k implements C0582n, C0562j {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f13568a = new HashMap();

    public final Boolean a() {
        return Boolean.TRUE;
    }

    public final String b() {
        return "[object Object]";
    }

    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0567k)) {
            return false;
        }
        return this.f13568a.equals(((C0567k) obj).f13568a);
    }

    public final Iterator f() {
        return new C0557i(this.f13568a.keySet().iterator());
    }

    public final C0582n g(String str) {
        HashMap hashMap = this.f13568a;
        if (hashMap.containsKey(str)) {
            return (C0582n) hashMap.get(str);
        }
        return C0582n.f13587f0;
    }

    public final boolean h(String str) {
        return this.f13568a.containsKey(str);
    }

    public final int hashCode() {
        return this.f13568a.hashCode();
    }

    public final void i(String str, C0582n nVar) {
        HashMap hashMap = this.f13568a;
        if (nVar == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, nVar);
        }
    }

    public C0582n j(String str, w wVar, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C0597q(toString());
        }
        return h.B(this, new C0597q(str), wVar, arrayList);
    }

    public final C0582n k() {
        C0567k kVar = new C0567k();
        for (Map.Entry entry : this.f13568a.entrySet()) {
            boolean z9 = entry.getValue() instanceof C0562j;
            HashMap hashMap = kVar.f13568a;
            if (z9) {
                hashMap.put((String) entry.getKey(), (C0582n) entry.getValue());
            } else {
                hashMap.put((String) entry.getKey(), ((C0582n) entry.getValue()).k());
            }
        }
        return kVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap hashMap = this.f13568a;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb.append(String.format("%s: %s,", new Object[]{str, hashMap.get(str)}));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
