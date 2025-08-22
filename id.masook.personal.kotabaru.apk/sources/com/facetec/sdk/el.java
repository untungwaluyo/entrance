package com.facetec.sdk;

import android.os.SystemClock;
import java.math.BigInteger;
import java.util.Objects;

public final class el extends ej {

    /* renamed from: b  reason: collision with root package name */
    public static int f11145b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11146e;

    /* renamed from: a  reason: collision with root package name */
    private final Object f11147a;

    public el(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f11147a = bool;
    }

    public static int r() {
        int i6 = f11145b;
        int i9 = i6 % 9513308;
        f11145b = i6 + 1;
        if (i9 != 0) {
            return f11146e;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f11146e = uptimeMillis;
        return uptimeMillis;
    }

    public final long a() {
        return m() ? b().longValue() : Long.parseLong(c());
    }

    public final Number b() {
        Object obj = this.f11147a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new fg((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final String c() {
        Object obj = this.f11147a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m()) {
            return b().toString();
        }
        if (f()) {
            return ((Boolean) this.f11147a).toString();
        }
        StringBuilder sb = new StringBuilder("Unexpected value type: ");
        sb.append(this.f11147a.getClass());
        throw new AssertionError(sb.toString());
    }

    public final int d() {
        if (m()) {
            return b().intValue();
        }
        return Integer.parseInt(c());
    }

    public final double e() {
        if (m()) {
            return b().doubleValue();
        }
        return Double.parseDouble(c());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || el.class != obj.getClass()) {
            return false;
        }
        el elVar = (el) obj;
        if (this.f11147a == null) {
            if (elVar.f11147a == null) {
                return true;
            }
            return false;
        } else if (!a(this) || !a(elVar)) {
            Object obj2 = this.f11147a;
            if (!(obj2 instanceof Number) || !(elVar.f11147a instanceof Number)) {
                return obj2.equals(elVar.f11147a);
            }
            double doubleValue = b().doubleValue();
            double doubleValue2 = elVar.b().doubleValue();
            if (doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2))) {
                return true;
            }
            return false;
        } else if (b().longValue() == elVar.b().longValue()) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean f() {
        return this.f11147a instanceof Boolean;
    }

    public final boolean g() {
        if (f()) {
            return ((Boolean) this.f11147a).booleanValue();
        }
        return Boolean.parseBoolean(c());
    }

    public final int hashCode() {
        long doubleToLongBits;
        if (this.f11147a == null) {
            return 31;
        }
        if (a(this)) {
            doubleToLongBits = b().longValue();
        } else {
            Object obj = this.f11147a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(b().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public final boolean k() {
        return this.f11147a instanceof String;
    }

    public final boolean m() {
        return this.f11147a instanceof Number;
    }

    private static boolean a(el elVar) {
        Object obj = elVar.f11147a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return true;
        }
        return false;
    }

    public el(Number number) {
        Objects.requireNonNull(number);
        this.f11147a = number;
    }

    public el(String str) {
        Objects.requireNonNull(str);
        this.f11147a = str;
    }
}
