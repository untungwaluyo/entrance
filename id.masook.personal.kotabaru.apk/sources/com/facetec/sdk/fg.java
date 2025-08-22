package com.facetec.sdk;

import android.os.SystemClock;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.math.BigDecimal;

public final class fg extends Number {

    /* renamed from: b  reason: collision with root package name */
    public static int f11290b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11291e;

    /* renamed from: d  reason: collision with root package name */
    private final String f11292d;

    public fg(String str) {
        this.f11292d = str;
    }

    public static int a() {
        int i6 = f11291e;
        int i9 = i6 % 7951131;
        f11291e = i6 + 1;
        if (i9 != 0) {
            return f11290b;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f11290b = elapsedRealtime;
        return elapsedRealtime;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new BigDecimal(this.f11292d);
    }

    public final double doubleValue() {
        return Double.parseDouble(this.f11292d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg)) {
            return false;
        }
        String str = this.f11292d;
        String str2 = ((fg) obj).f11292d;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public final float floatValue() {
        return Float.parseFloat(this.f11292d);
    }

    public final int hashCode() {
        return this.f11292d.hashCode();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        return (int) java.lang.Long.parseLong(r2.f11292d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        return new java.math.BigDecimal(r2.f11292d).intValue();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0007 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int intValue() {
        /*
            r2 = this;
            java.lang.String r0 = r2.f11292d     // Catch:{ NumberFormatException -> 0x0007 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0007 }
            return r0
        L_0x0007:
            java.lang.String r0 = r2.f11292d     // Catch:{ NumberFormatException -> 0x000f }
            long r0 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x000f }
            int r1 = (int) r0
            return r1
        L_0x000f:
            java.math.BigDecimal r0 = new java.math.BigDecimal
            java.lang.String r1 = r2.f11292d
            r0.<init>(r1)
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fg.intValue():int");
    }

    public final long longValue() {
        try {
            return Long.parseLong(this.f11292d);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f11292d).longValue();
        }
    }

    public final String toString() {
        return this.f11292d;
    }
}
