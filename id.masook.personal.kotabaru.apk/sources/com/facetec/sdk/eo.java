package com.facetec.sdk;

import android.os.SystemClock;
import java.util.Map;
import java.util.Set;

public final class eo extends ej {

    /* renamed from: a  reason: collision with root package name */
    public static int f11150a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11151b;

    /* renamed from: e  reason: collision with root package name */
    private final fh<String, ej> f11152e = new fh<>((byte) 0);

    public static int k() {
        int i6 = f11151b;
        int i9 = i6 % 6353281;
        f11151b = i6 + 1;
        if (i9 != 0) {
            return f11150a;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f11150a = uptimeMillis;
        return uptimeMillis;
    }

    public final void b(String str, String str2) {
        ej ejVar;
        if (str2 == null) {
            ejVar = ek.f11144b;
        } else {
            ejVar = new el(str2);
        }
        d(str, ejVar);
    }

    public final void d(String str, ej ejVar) {
        fh<String, ej> fhVar = this.f11152e;
        if (ejVar == null) {
            ejVar = ek.f11144b;
        }
        fhVar.put(str, ejVar);
    }

    public final void e(String str, Number number) {
        ej ejVar;
        if (number == null) {
            ejVar = ek.f11144b;
        } else {
            ejVar = new el(number);
        }
        d(str, ejVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eo) || !((eo) obj).f11152e.equals(this.f11152e)) {
            return false;
        }
        return true;
    }

    public final Set<Map.Entry<String, ej>> f() {
        return this.f11152e.entrySet();
    }

    public final int hashCode() {
        return this.f11152e.hashCode();
    }
}
