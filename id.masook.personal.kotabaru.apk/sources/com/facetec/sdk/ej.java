package com.facetec.sdk;

import android.os.SystemClock;
import java.io.IOException;
import java.io.StringWriter;

public abstract class ej {

    /* renamed from: c  reason: collision with root package name */
    public static int f11142c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11143d;

    public static int n() {
        int i6 = f11143d;
        int i9 = i6 % 5153264;
        f11143d = i6 + 1;
        if (i9 != 0) {
            return f11142c;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f11142c = uptimeMillis;
        return uptimeMillis;
    }

    public long a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final boolean h() {
        return this instanceof eh;
    }

    public final boolean i() {
        return this instanceof eo;
    }

    public final boolean j() {
        return this instanceof el;
    }

    public final boolean l() {
        return this instanceof ek;
    }

    public final el o() {
        if (j()) {
            return (el) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(this)));
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            gr grVar = new gr(stringWriter);
            grVar.e(true);
            fm.a(this, grVar);
            return stringWriter.toString();
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }
}
