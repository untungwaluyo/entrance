package Q8;

import N8.a;
import N8.b;
import N8.c;
import N8.d;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.chrono.ISOChronology;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final a f4934a;

    /* renamed from: b  reason: collision with root package name */
    public final Locale f4935b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4936c;

    /* renamed from: d  reason: collision with root package name */
    public DateTimeZone f4937d;

    /* renamed from: e  reason: collision with root package name */
    public Integer f4938e;

    /* renamed from: f  reason: collision with root package name */
    public o[] f4939f;

    /* renamed from: g  reason: collision with root package name */
    public int f4940g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4941h;

    /* renamed from: i  reason: collision with root package name */
    public p f4942i;

    public q(a aVar, Locale locale) {
        AtomicReference atomicReference = c.f4379a;
        aVar = aVar == null ? ISOChronology.U() : aVar;
        DateTimeZone n5 = aVar.n();
        this.f4934a = aVar.K();
        this.f4935b = locale == null ? Locale.getDefault() : locale;
        this.f4936c = 2000;
        this.f4937d = n5;
        this.f4939f = new o[8];
    }

    public static int a(d dVar, d dVar2) {
        if (dVar == null || !dVar.h()) {
            if (dVar2 == null || !dVar2.h()) {
                return 0;
            }
            return -1;
        } else if (dVar2 == null || !dVar2.h()) {
            return 1;
        } else {
            return -dVar.compareTo(dVar2);
        }
    }

    public final long b(String str) {
        boolean z9;
        o[] oVarArr = this.f4939f;
        int i6 = this.f4940g;
        if (this.f4941h) {
            oVarArr = (o[]) oVarArr.clone();
            this.f4939f = oVarArr;
            this.f4941h = false;
        }
        if (i6 > 10) {
            Arrays.sort(oVarArr, 0, i6);
        } else {
            for (int i9 = 0; i9 < i6; i9++) {
                for (int i10 = i9; i10 > 0; i10--) {
                    int i11 = i10 - 1;
                    o oVar = oVarArr[i11];
                    o oVar2 = oVarArr[i10];
                    oVar.getClass();
                    b bVar = oVar2.f4925a;
                    int a3 = a(oVar.f4925a.x(), bVar.x());
                    if (a3 == 0) {
                        a3 = a(oVar.f4925a.l(), bVar.l());
                    }
                    if (a3 <= 0) {
                        break;
                    }
                    o oVar3 = oVarArr[i10];
                    oVarArr[i10] = oVarArr[i11];
                    oVarArr[i11] = oVar3;
                }
            }
        }
        if (i6 > 0) {
            DurationFieldType durationFieldType = DurationFieldType.f21406e;
            a aVar = this.f4934a;
            d a7 = durationFieldType.a(aVar);
            d a9 = DurationFieldType.f21408g.a(aVar);
            d l5 = oVarArr[0].f4925a.l();
            if (a(l5, a7) >= 0 && a(l5, a9) <= 0) {
                DateTimeFieldType dateTimeFieldType = DateTimeFieldType.f21368e;
                o c9 = c();
                c9.f4925a = dateTimeFieldType.b(aVar);
                c9.f4926b = this.f4936c;
                c9.f4927c = null;
                c9.f4928d = null;
                return b(str);
            }
        }
        long j = 0;
        int i12 = 0;
        while (i12 < i6) {
            try {
                j = oVarArr[i12].a(true, j);
                i12++;
            } catch (IllegalFieldValueException e9) {
                if (str != null) {
                    e9.b("Cannot parse \"" + str + '\"');
                }
                throw e9;
            }
        }
        for (int i13 = 0; i13 < i6; i13++) {
            if (!oVarArr[i13].f4925a.A()) {
                o oVar4 = oVarArr[i13];
                if (i13 == i6 - 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                j = oVar4.a(z9, j);
            }
        }
        Integer num = this.f4938e;
        if (num != null) {
            return j - ((long) num.intValue());
        }
        DateTimeZone dateTimeZone = this.f4937d;
        if (dateTimeZone == null) {
            return j;
        }
        int m4 = dateTimeZone.m(j);
        long j5 = j - ((long) m4);
        if (m4 == this.f4937d.l(j5)) {
            return j5;
        }
        String str2 = "Illegal instant due to time zone offset transition (" + this.f4937d + ')';
        if (str != null) {
            str2 = "Cannot parse \"" + str + "\": " + str2;
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: Q8.o[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: Q8.o[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: Q8.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: Q8.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: Q8.o[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: Q8.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: Q8.o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final Q8.o c() {
        /*
            r4 = this;
            Q8.o[] r0 = r4.f4939f
            int r1 = r4.f4940g
            int r2 = r0.length
            if (r1 == r2) goto L_0x000b
            boolean r2 = r4.f4941h
            if (r2 == 0) goto L_0x001d
        L_0x000b:
            int r2 = r0.length
            if (r1 != r2) goto L_0x0011
            int r2 = r1 * 2
            goto L_0x0012
        L_0x0011:
            int r2 = r0.length
        L_0x0012:
            Q8.o[] r2 = new Q8.o[r2]
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r2, r3, r1)
            r4.f4939f = r2
            r4.f4941h = r3
            r0 = r2
        L_0x001d:
            r2 = 0
            r4.f4942i = r2
            r2 = r0[r1]
            if (r2 != 0) goto L_0x002b
            Q8.o r2 = new Q8.o
            r2.<init>()
            r0[r1] = r2
        L_0x002b:
            int r1 = r1 + 1
            r4.f4940g = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.q.c():Q8.o");
    }

    public final void d(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this == pVar.f4933e) {
                this.f4937d = pVar.f4929a;
                this.f4938e = pVar.f4930b;
                this.f4939f = pVar.f4931c;
                int i6 = this.f4940g;
                int i9 = pVar.f4932d;
                if (i9 < i6) {
                    this.f4941h = true;
                }
                this.f4940g = i9;
                this.f4942i = (p) obj;
            }
        }
    }
}
