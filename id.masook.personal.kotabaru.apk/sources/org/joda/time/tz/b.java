package org.joda.time.tz;

import android.support.v4.media.session.h;
import java.util.Arrays;
import org.joda.time.chrono.ISOChronology;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final char f21625a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21626b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21627c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21628d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f21629e;

    /* renamed from: f  reason: collision with root package name */
    public final int f21630f;

    public b(char c9, int i6, int i9, int i10, boolean z9, int i11) {
        if (c9 == 'u' || c9 == 'w' || c9 == 's') {
            this.f21625a = c9;
            this.f21626b = i6;
            this.f21627c = i9;
            this.f21628d = i10;
            this.f21629e = z9;
            this.f21630f = i11;
            return;
        }
        throw new IllegalArgumentException("Unknown mode: " + c9);
    }

    public final long a(ISOChronology iSOChronology, long j) {
        int i6 = this.f21627c;
        if (i6 >= 0) {
            return iSOChronology.f21470y.I(i6, j);
        }
        return iSOChronology.f21470y.a(i6, iSOChronology.f21441D.a(1, iSOChronology.f21470y.I(1, j)));
    }

    public final long b(ISOChronology iSOChronology, long j) {
        try {
            return a(iSOChronology, j);
        } catch (IllegalArgumentException e9) {
            if (this.f21626b == 2 && this.f21627c == 29) {
                while (!iSOChronology.f21442E.z(j)) {
                    j = iSOChronology.f21442E.a(1, j);
                }
                return a(iSOChronology, j);
            }
            throw e9;
        }
    }

    public final long c(ISOChronology iSOChronology, long j) {
        try {
            return a(iSOChronology, j);
        } catch (IllegalArgumentException e9) {
            if (this.f21626b == 2 && this.f21627c == 29) {
                while (!iSOChronology.f21442E.z(j)) {
                    j = iSOChronology.f21442E.a(-1, j);
                }
                return a(iSOChronology, j);
            }
            throw e9;
        }
    }

    public final long d(ISOChronology iSOChronology, long j) {
        int c9 = this.f21628d - iSOChronology.x.c(j);
        if (c9 == 0) {
            return j;
        }
        if (this.f21629e) {
            if (c9 < 0) {
                c9 += 7;
            }
        } else if (c9 > 0) {
            c9 -= 7;
        }
        return iSOChronology.x.a(c9, j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        r5 = (org.joda.time.tz.b) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof org.joda.time.tz.b
            r2 = 0
            if (r1 == 0) goto L_0x0032
            org.joda.time.tz.b r5 = (org.joda.time.tz.b) r5
            char r1 = r5.f21625a
            char r3 = r4.f21625a
            if (r3 != r1) goto L_0x0030
            int r1 = r4.f21626b
            int r3 = r5.f21626b
            if (r1 != r3) goto L_0x0030
            int r1 = r4.f21627c
            int r3 = r5.f21627c
            if (r1 != r3) goto L_0x0030
            int r1 = r4.f21628d
            int r3 = r5.f21628d
            if (r1 != r3) goto L_0x0030
            boolean r1 = r4.f21629e
            boolean r3 = r5.f21629e
            if (r1 != r3) goto L_0x0030
            int r1 = r4.f21630f
            int r5 = r5.f21630f
            if (r1 != r5) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r0 = 0
        L_0x0031:
            return r0
        L_0x0032:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.tz.b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Character.valueOf(this.f21625a), Integer.valueOf(this.f21626b), Integer.valueOf(this.f21627c), Integer.valueOf(this.f21628d), Boolean.valueOf(this.f21629e), Integer.valueOf(this.f21630f)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[OfYear]\nMode: ");
        sb.append(this.f21625a);
        sb.append("\nMonthOfYear: ");
        sb.append(this.f21626b);
        sb.append("\nDayOfMonth: ");
        sb.append(this.f21627c);
        sb.append("\nDayOfWeek: ");
        sb.append(this.f21628d);
        sb.append("\nAdvanceDayOfWeek: ");
        sb.append(this.f21629e);
        sb.append("\nMillisOfDay: ");
        return h.o(sb, this.f21630f, 10);
    }
}
