package com.google.android.gms.internal.measurement;

import I4.w;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.f  reason: case insensitive filesystem */
public final class C0542f implements C0582n {

    /* renamed from: a  reason: collision with root package name */
    public final C0582n f13529a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13530b;

    public C0542f(String str) {
        this.f13529a = C0582n.f13587f0;
        this.f13530b = str;
    }

    public final Boolean a() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final String b() {
        throw new IllegalStateException("Control is not a String");
    }

    public final Double c() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0542f)) {
            return false;
        }
        C0542f fVar = (C0542f) obj;
        if (!this.f13530b.equals(fVar.f13530b) || !this.f13529a.equals(fVar.f13529a)) {
            return false;
        }
        return true;
    }

    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        return this.f13529a.hashCode() + (this.f13530b.hashCode() * 31);
    }

    public final C0582n j(String str, w wVar, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final C0582n k() {
        return new C0542f(this.f13530b, this.f13529a.k());
    }

    public C0542f(String str, C0582n nVar) {
        this.f13529a = nVar;
        this.f13530b = str;
    }
}
