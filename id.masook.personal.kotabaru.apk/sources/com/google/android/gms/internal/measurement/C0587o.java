package com.google.android.gms.internal.measurement;

import I4.w;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.o  reason: case insensitive filesystem */
public final class C0587o implements C0582n {

    /* renamed from: a  reason: collision with root package name */
    public final String f13598a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f13599b;

    public C0587o(String str, ArrayList arrayList) {
        this.f13598a = str;
        ArrayList arrayList2 = new ArrayList();
        this.f13599b = arrayList2;
        arrayList2.addAll(arrayList);
    }

    public final Boolean a() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final String b() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final Double c() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0587o)) {
            return false;
        }
        C0587o oVar = (C0587o) obj;
        String str = this.f13598a;
        if (str == null ? oVar.f13598a == null : str.equals(oVar.f13598a)) {
            return this.f13599b.equals(oVar.f13599b);
        }
        return false;
    }

    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        int i6;
        String str = this.f13598a;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return this.f13599b.hashCode() + (i6 * 31);
    }

    public final C0582n j(String str, w wVar, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final C0582n k() {
        return this;
    }
}
