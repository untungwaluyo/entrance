package c5;

import I7.n;
import I7.o;
import K5.e;
import R8.K;
import f8.C0966w;
import f8.Z;
import java.time.DayOfWeek;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final h f9122a;

    /* renamed from: b  reason: collision with root package name */
    public final C0461c f9123b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9124c;

    /* renamed from: d  reason: collision with root package name */
    public final YearMonth f9125d;

    /* renamed from: e  reason: collision with root package name */
    public final YearMonth f9126e;

    /* renamed from: f  reason: collision with root package name */
    public final DayOfWeek f9127f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f9128g;

    /* renamed from: h  reason: collision with root package name */
    public final Z f9129h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f9130i;

    static {
        C0966w.c();
    }

    /* JADX WARNING: type inference failed for: r13v1, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v11, types: [kotlin.jvm.internal.r, java.lang.Object] */
    public g(h hVar, C0461c cVar, int i6, YearMonth yearMonth, YearMonth yearMonth2, DayOfWeek dayOfWeek, boolean z9, Z z10) {
        ArrayList arrayList;
        boolean z11;
        boolean z12;
        h hVar2 = hVar;
        C0461c cVar2 = cVar;
        int i9 = i6;
        YearMonth yearMonth3 = yearMonth;
        YearMonth yearMonth4 = yearMonth2;
        DayOfWeek dayOfWeek2 = dayOfWeek;
        boolean z13 = z9;
        k.f(hVar2, "outDateStyle");
        k.f(cVar2, "inDateStyle");
        k.f(yearMonth3, "startMonth");
        k.f(yearMonth4, "endMonth");
        k.f(dayOfWeek2, "firstDayOfWeek");
        this.f9122a = hVar2;
        this.f9123b = cVar2;
        this.f9124c = i9;
        this.f9125d = yearMonth3;
        this.f9126e = yearMonth4;
        this.f9127f = dayOfWeek2;
        this.f9128g = z13;
        this.f9129h = z10;
        int i10 = 2;
        int i11 = 1;
        if (z13) {
            arrayList = new ArrayList();
            ? obj = new Object();
            obj.f20330a = yearMonth3;
            while (K.p(obj.f20330a).compareTo(yearMonth4) <= 0 && z10.b()) {
                int ordinal = cVar.ordinal();
                if (ordinal == 0) {
                    z12 = true;
                } else if (ordinal == i11) {
                    z12 = k.a(obj.f20330a, yearMonth3);
                } else if (ordinal == i10) {
                    z12 = false;
                } else {
                    throw new RuntimeException();
                }
                ArrayList m4 = e.m(K.p(obj.f20330a), dayOfWeek2, z12, hVar2);
                ArrayList arrayList2 = new ArrayList();
                int size = m4.size();
                int i12 = size / i9;
                arrayList2.addAll(n.T(m4, i9, new e(obj, new Object(), size % i9 != 0 ? i12 + 1 : i12)));
                arrayList.addAll(arrayList2);
                if (k.a(obj.f20330a, yearMonth4)) {
                    break;
                }
                YearMonth p5 = K.p(obj.f20330a);
                k.f(p5, "<this>");
                YearMonth o5 = p5.plusMonths(1);
                k.e(o5, "this.plusMonths(1)");
                obj.f20330a = o5;
                i10 = 2;
                i11 = 1;
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            YearMonth yearMonth5 = yearMonth3;
            while (yearMonth5.compareTo(yearMonth4) <= 0 && z10.b()) {
                int ordinal2 = cVar.ordinal();
                if (ordinal2 == 0 || ordinal2 == 1) {
                    z11 = yearMonth5.equals(yearMonth3);
                } else if (ordinal2 == 2) {
                    z11 = false;
                } else {
                    throw new RuntimeException();
                }
                arrayList3.addAll(o.M(e.m(yearMonth5, dayOfWeek2, z11, h.f9133c)));
                if (yearMonth5.equals(yearMonth4)) {
                    break;
                }
                yearMonth5 = yearMonth5.plusMonths(1);
                k.e(yearMonth5, "this.plusMonths(1)");
            }
            List p02 = n.p0(n.S(arrayList3));
            ArrayList arrayList4 = new ArrayList();
            int size2 = p02.size();
            int i13 = size2 / i9;
            n.T(p02, i9, new f(hVar, i6, arrayList4, yearMonth, size2 % i9 != 0 ? i13 + 1 : i13));
            arrayList = arrayList4;
        }
        this.f9130i = arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (c5.g) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof c5.g
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            c5.g r5 = (c5.g) r5
            c5.h r1 = r5.f9122a
            c5.h r3 = r4.f9122a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            c5.c r1 = r4.f9123b
            c5.c r3 = r5.f9123b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            int r1 = r4.f9124c
            int r3 = r5.f9124c
            if (r1 == r3) goto L_0x0021
            return r2
        L_0x0021:
            java.time.YearMonth r1 = r4.f9125d
            java.time.YearMonth r3 = r5.f9125d
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 != 0) goto L_0x002c
            return r2
        L_0x002c:
            java.time.YearMonth r1 = r4.f9126e
            java.time.YearMonth r3 = r5.f9126e
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 != 0) goto L_0x0037
            return r2
        L_0x0037:
            java.time.DayOfWeek r1 = r4.f9127f
            java.time.DayOfWeek r3 = r5.f9127f
            if (r1 == r3) goto L_0x003e
            return r2
        L_0x003e:
            boolean r1 = r4.f9128g
            boolean r3 = r5.f9128g
            if (r1 == r3) goto L_0x0045
            return r2
        L_0x0045:
            f8.Z r1 = r4.f9129h
            f8.Z r5 = r5.f9129h
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x0050
            return r2
        L_0x0050:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.g.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.f9123b.hashCode();
        int d9 = this.f9125d.hashCode();
        int d10 = this.f9126e.hashCode();
        int a3 = (this.f9127f.hashCode() + ((d10 + ((d9 + ((((hashCode + (this.f9122a.hashCode() * 31)) * 31) + this.f9124c) * 31)) * 31)) * 31)) * 31;
        boolean z9 = this.f9128g;
        if (z9) {
            z9 = true;
        }
        return this.f9129h.hashCode() + ((a3 + (z9 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return "MonthConfig(outDateStyle=" + this.f9122a + ", inDateStyle=" + this.f9123b + ", maxRowCount=" + this.f9124c + ", startMonth=" + this.f9125d + ", endMonth=" + this.f9126e + ", firstDayOfWeek=" + this.f9127f + ", hasBoundaries=" + this.f9128g + ", job=" + this.f9129h + ')';
    }
}
