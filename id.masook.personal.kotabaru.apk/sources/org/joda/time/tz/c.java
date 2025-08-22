package org.joda.time.tz;

import N8.b;
import java.io.DataInput;
import java.util.Arrays;
import org.joda.time.chrono.ISOChronology;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final b f21631a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21632b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21633c;

    public c(b bVar, String str, int i6) {
        this.f21631a = bVar;
        this.f21632b = str;
        this.f21633c = i6;
    }

    public static c c(DataInput dataInput) {
        return new c(new b((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) d.b(dataInput)), dataInput.readUTF(), (int) d.b(dataInput));
    }

    public final long a(long j, int i6, int i9) {
        b bVar = this.f21631a;
        char c9 = bVar.f21625a;
        if (c9 == 'w') {
            i6 += i9;
        } else if (c9 != 's') {
            i6 = 0;
        }
        long j5 = (long) i6;
        long j9 = j + j5;
        ISOChronology iSOChronology = ISOChronology.f21500K;
        b bVar2 = iSOChronology.f21441D;
        int i10 = bVar.f21626b;
        long I5 = iSOChronology.f21460n.I(0, bVar2.I(i10, j9));
        b bVar3 = iSOChronology.f21460n;
        int i11 = bVar.f21630f;
        long b9 = bVar.b(iSOChronology, bVar3.a(Math.min(i11, 86399999), I5));
        if (bVar.f21628d != 0) {
            b9 = bVar.d(iSOChronology, b9);
            if (b9 <= j9) {
                b9 = bVar.d(iSOChronology, bVar.b(iSOChronology, iSOChronology.f21441D.I(i10, iSOChronology.f21442E.a(1, b9))));
            }
        } else if (b9 <= j9) {
            b9 = bVar.b(iSOChronology, iSOChronology.f21442E.a(1, b9));
        }
        return iSOChronology.f21460n.a(i11, iSOChronology.f21460n.I(0, b9)) - j5;
    }

    public final long b(long j, int i6, int i9) {
        b bVar = this.f21631a;
        char c9 = bVar.f21625a;
        if (c9 == 'w') {
            i6 += i9;
        } else if (c9 != 's') {
            i6 = 0;
        }
        long j5 = (long) i6;
        long j9 = j + j5;
        ISOChronology iSOChronology = ISOChronology.f21500K;
        b bVar2 = iSOChronology.f21441D;
        int i10 = bVar.f21626b;
        long I5 = iSOChronology.f21460n.I(0, bVar2.I(i10, j9));
        b bVar3 = iSOChronology.f21460n;
        int i11 = bVar.f21630f;
        long c10 = bVar.c(iSOChronology, bVar3.a(i11, I5));
        if (bVar.f21628d != 0) {
            c10 = bVar.d(iSOChronology, c10);
            if (c10 >= j9) {
                c10 = bVar.d(iSOChronology, bVar.c(iSOChronology, iSOChronology.f21441D.I(i10, iSOChronology.f21442E.a(-1, c10))));
            }
        } else if (c10 >= j9) {
            c10 = bVar.c(iSOChronology, iSOChronology.f21442E.a(-1, c10));
        }
        return iSOChronology.f21460n.a(i11, iSOChronology.f21460n.I(0, c10)) - j5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        r5 = (org.joda.time.tz.c) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof org.joda.time.tz.c
            r2 = 0
            if (r1 == 0) goto L_0x0028
            org.joda.time.tz.c r5 = (org.joda.time.tz.c) r5
            int r1 = r5.f21633c
            int r3 = r4.f21633c
            if (r3 != r1) goto L_0x0026
            java.lang.String r1 = r4.f21632b
            java.lang.String r3 = r5.f21632b
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0026
            org.joda.time.tz.b r1 = r4.f21631a
            org.joda.time.tz.b r5 = r5.f21631a
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            return r0
        L_0x0028:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.tz.c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21633c), this.f21632b, this.f21631a});
    }

    public final String toString() {
        return this.f21631a + " named " + this.f21632b + " at " + this.f21633c;
    }
}
