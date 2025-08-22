package com.google.android.gms.internal.measurement;

import I4.w;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.e  reason: case insensitive filesystem */
public final class C0537e implements C0582n {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13515a;

    public C0537e(Boolean bool) {
        boolean booleanValue;
        if (bool == null) {
            booleanValue = false;
        } else {
            booleanValue = bool.booleanValue();
        }
        this.f13515a = booleanValue;
    }

    public final Boolean a() {
        return Boolean.valueOf(this.f13515a);
    }

    public final String b() {
        return Boolean.toString(this.f13515a);
    }

    public final Double c() {
        double d9;
        if (true != this.f13515a) {
            d9 = 0.0d;
        } else {
            d9 = 1.0d;
        }
        return Double.valueOf(d9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0537e) && this.f13515a == ((C0537e) obj).f13515a) {
            return true;
        }
        return false;
    }

    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f13515a).hashCode();
    }

    public final C0582n j(String str, w wVar, ArrayList arrayList) {
        boolean equals = "toString".equals(str);
        boolean z9 = this.f13515a;
        if (equals) {
            return new C0597q(Boolean.toString(z9));
        }
        String bool = Boolean.toString(z9);
        throw new IllegalArgumentException(bool + "." + str + " is not a function.");
    }

    public final C0582n k() {
        return new C0537e(Boolean.valueOf(this.f13515a));
    }

    public final String toString() {
        return String.valueOf(this.f13515a);
    }
}
