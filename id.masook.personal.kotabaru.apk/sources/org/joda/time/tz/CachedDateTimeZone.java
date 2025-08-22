package org.joda.time.tz;

import org.joda.time.DateTimeZone;

public class CachedDateTimeZone extends DateTimeZone {

    /* renamed from: f  reason: collision with root package name */
    public static final int f21617f;
    private static final long serialVersionUID = 5472298452022250685L;

    /* renamed from: e  reason: collision with root package name */
    public final transient a[] f21618e = new a[(f21617f + 1)];
    private final DateTimeZone iZone;

    static {
        Integer num;
        int i6;
        try {
            num = Integer.getInteger("org.joda.time.tz.CachedDateTimeZone.size");
        } catch (SecurityException unused) {
            num = null;
        }
        if (num == null) {
            i6 = 512;
        } else {
            int i9 = 0;
            for (int intValue = num.intValue() - 1; intValue > 0; intValue >>= 1) {
                i9++;
            }
            i6 = 1 << i9;
        }
        f21617f = i6 - 1;
    }

    public CachedDateTimeZone(DateTimeZone dateTimeZone) {
        super(dateTimeZone.g());
        this.iZone = dateTimeZone;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CachedDateTimeZone) {
            return this.iZone.equals(((CachedDateTimeZone) obj).iZone);
        }
        return false;
    }

    public final int hashCode() {
        return this.iZone.hashCode();
    }

    public final String j(long j) {
        return v(j).a(j);
    }

    public final int l(long j) {
        return v(j).b(j);
    }

    public final int p(long j) {
        return v(j).c(j);
    }

    public final boolean q() {
        return this.iZone.q();
    }

    public final long r(long j) {
        return this.iZone.r(j);
    }

    public final long s(long j) {
        return this.iZone.s(j);
    }

    public final a v(long j) {
        int i6 = (int) (j >> 32);
        int i9 = f21617f & i6;
        a[] aVarArr = this.f21618e;
        a aVar = aVarArr[i9];
        if (aVar == null || ((int) (aVar.f21619a >> 32)) != i6) {
            long j5 = j & -4294967296L;
            aVar = new a(j5, this.iZone);
            long j9 = 4294967295L | j5;
            a aVar2 = aVar;
            while (true) {
                long r7 = this.iZone.r(j5);
                if (r7 == j5 || r7 > j9) {
                    aVarArr[i9] = aVar;
                } else {
                    a aVar3 = new a(r7, this.iZone);
                    aVar2.f21621c = aVar3;
                    aVar2 = aVar3;
                    j5 = r7;
                }
            }
            aVarArr[i9] = aVar;
        }
        return aVar;
    }
}
