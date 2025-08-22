package org.joda.time.chrono;

import N8.a;
import N8.b;
import N8.d;
import java.io.ObjectInputStream;
import java.io.Serializable;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.field.UnsupportedDurationField;

public abstract class AssembledChronology extends BaseChronology {
    private static final long serialVersionUID = -6728465968995518215L;

    /* renamed from: A  reason: collision with root package name */
    public transient b f21438A;

    /* renamed from: B  reason: collision with root package name */
    public transient b f21439B;

    /* renamed from: C  reason: collision with root package name */
    public transient b f21440C;

    /* renamed from: D  reason: collision with root package name */
    public transient b f21441D;

    /* renamed from: E  reason: collision with root package name */
    public transient b f21442E;

    /* renamed from: F  reason: collision with root package name */
    public transient b f21443F;

    /* renamed from: G  reason: collision with root package name */
    public transient b f21444G;

    /* renamed from: H  reason: collision with root package name */
    public transient b f21445H;

    /* renamed from: I  reason: collision with root package name */
    public transient b f21446I;

    /* renamed from: J  reason: collision with root package name */
    public transient int f21447J;

    /* renamed from: a  reason: collision with root package name */
    public transient d f21448a;

    /* renamed from: b  reason: collision with root package name */
    public transient d f21449b;

    /* renamed from: c  reason: collision with root package name */
    public transient d f21450c;

    /* renamed from: d  reason: collision with root package name */
    public transient d f21451d;

    /* renamed from: e  reason: collision with root package name */
    public transient d f21452e;

    /* renamed from: f  reason: collision with root package name */
    public transient d f21453f;

    /* renamed from: g  reason: collision with root package name */
    public transient d f21454g;

    /* renamed from: h  reason: collision with root package name */
    public transient d f21455h;

    /* renamed from: i  reason: collision with root package name */
    public transient d f21456i;
    private final a iBase;
    private final Object iParam;
    public transient d j;

    /* renamed from: k  reason: collision with root package name */
    public transient d f21457k;

    /* renamed from: l  reason: collision with root package name */
    public transient d f21458l;

    /* renamed from: m  reason: collision with root package name */
    public transient b f21459m;

    /* renamed from: n  reason: collision with root package name */
    public transient b f21460n;

    /* renamed from: o  reason: collision with root package name */
    public transient b f21461o;

    /* renamed from: p  reason: collision with root package name */
    public transient b f21462p;

    /* renamed from: q  reason: collision with root package name */
    public transient b f21463q;

    /* renamed from: r  reason: collision with root package name */
    public transient b f21464r;

    /* renamed from: s  reason: collision with root package name */
    public transient b f21465s;

    /* renamed from: t  reason: collision with root package name */
    public transient b f21466t;

    /* renamed from: u  reason: collision with root package name */
    public transient b f21467u;

    /* renamed from: v  reason: collision with root package name */
    public transient b f21468v;

    /* renamed from: w  reason: collision with root package name */
    public transient b f21469w;
    public transient b x;

    /* renamed from: y  reason: collision with root package name */
    public transient b f21470y;

    /* renamed from: z  reason: collision with root package name */
    public transient b f21471z;

    public AssembledChronology(a aVar, Serializable serializable) {
        this.iBase = aVar;
        this.iParam = serializable;
        T();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        T();
    }

    public final d A() {
        return this.f21456i;
    }

    public final b B() {
        return this.f21462p;
    }

    public final b C() {
        return this.f21461o;
    }

    public final d D() {
        return this.f21449b;
    }

    public final b F() {
        return this.f21438A;
    }

    public final d G() {
        return this.f21454g;
    }

    public final b H() {
        return this.f21439B;
    }

    public final b I() {
        return this.f21440C;
    }

    public final d J() {
        return this.f21455h;
    }

    public a K() {
        return R();
    }

    public final b M() {
        return this.f21442E;
    }

    public final b N() {
        return this.f21444G;
    }

    public final b O() {
        return this.f21443F;
    }

    public final d P() {
        return this.j;
    }

    public abstract void Q(a aVar);

    public final a R() {
        return this.iBase;
    }

    public final Object S() {
        return this.iParam;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.chrono.a, java.lang.Object] */
    public final void T() {
        int i6;
        int i9;
        ? obj = new Object();
        a aVar = this.iBase;
        if (aVar != null) {
            obj.a(aVar);
        }
        Q(obj);
        d dVar = obj.f21515a;
        if (dVar == null) {
            dVar = UnsupportedDurationField.j(DurationFieldType.f21412l);
        }
        this.f21448a = dVar;
        d dVar2 = obj.f21516b;
        if (dVar2 == null) {
            dVar2 = UnsupportedDurationField.j(DurationFieldType.f21411k);
        }
        this.f21449b = dVar2;
        d dVar3 = obj.f21517c;
        if (dVar3 == null) {
            dVar3 = UnsupportedDurationField.j(DurationFieldType.j);
        }
        this.f21450c = dVar3;
        d dVar4 = obj.f21518d;
        if (dVar4 == null) {
            dVar4 = UnsupportedDurationField.j(DurationFieldType.f21410i);
        }
        this.f21451d = dVar4;
        d dVar5 = obj.f21519e;
        if (dVar5 == null) {
            dVar5 = UnsupportedDurationField.j(DurationFieldType.f21409h);
        }
        this.f21452e = dVar5;
        d dVar6 = obj.f21520f;
        if (dVar6 == null) {
            dVar6 = UnsupportedDurationField.j(DurationFieldType.f21408g);
        }
        this.f21453f = dVar6;
        d dVar7 = obj.f21521g;
        if (dVar7 == null) {
            dVar7 = UnsupportedDurationField.j(DurationFieldType.f21407f);
        }
        this.f21454g = dVar7;
        d dVar8 = obj.f21522h;
        if (dVar8 == null) {
            dVar8 = UnsupportedDurationField.j(DurationFieldType.f21404c);
        }
        this.f21455h = dVar8;
        d dVar9 = obj.f21523i;
        if (dVar9 == null) {
            dVar9 = UnsupportedDurationField.j(DurationFieldType.f21406e);
        }
        this.f21456i = dVar9;
        d dVar10 = obj.j;
        if (dVar10 == null) {
            dVar10 = UnsupportedDurationField.j(DurationFieldType.f21405d);
        }
        this.j = dVar10;
        d dVar11 = obj.f21524k;
        if (dVar11 == null) {
            dVar11 = UnsupportedDurationField.j(DurationFieldType.f21403b);
        }
        this.f21457k = dVar11;
        d dVar12 = obj.f21525l;
        if (dVar12 == null) {
            dVar12 = UnsupportedDurationField.j(DurationFieldType.f21402a);
        }
        this.f21458l = dVar12;
        b bVar = obj.f21526m;
        if (bVar == null) {
            bVar = super.v();
        }
        this.f21459m = bVar;
        b bVar2 = obj.f21527n;
        if (bVar2 == null) {
            bVar2 = super.u();
        }
        this.f21460n = bVar2;
        b bVar3 = obj.f21528o;
        if (bVar3 == null) {
            bVar3 = super.C();
        }
        this.f21461o = bVar3;
        b bVar4 = obj.f21529p;
        if (bVar4 == null) {
            bVar4 = super.B();
        }
        this.f21462p = bVar4;
        b bVar5 = obj.f21530q;
        if (bVar5 == null) {
            bVar5 = super.x();
        }
        this.f21463q = bVar5;
        b bVar6 = obj.f21531r;
        if (bVar6 == null) {
            bVar6 = super.w();
        }
        this.f21464r = bVar6;
        b bVar7 = obj.f21532s;
        if (bVar7 == null) {
            bVar7 = super.q();
        }
        this.f21465s = bVar7;
        b bVar8 = obj.f21533t;
        if (bVar8 == null) {
            bVar8 = super.c();
        }
        this.f21466t = bVar8;
        b bVar9 = obj.f21534u;
        if (bVar9 == null) {
            bVar9 = super.r();
        }
        this.f21467u = bVar9;
        b bVar10 = obj.f21535v;
        if (bVar10 == null) {
            bVar10 = super.d();
        }
        this.f21468v = bVar10;
        b bVar11 = obj.f21536w;
        if (bVar11 == null) {
            bVar11 = super.o();
        }
        this.f21469w = bVar11;
        b bVar12 = obj.x;
        if (bVar12 == null) {
            bVar12 = super.f();
        }
        this.x = bVar12;
        b bVar13 = obj.f21537y;
        if (bVar13 == null) {
            bVar13 = super.e();
        }
        this.f21470y = bVar13;
        b bVar14 = obj.f21538z;
        if (bVar14 == null) {
            bVar14 = super.g();
        }
        this.f21471z = bVar14;
        b bVar15 = obj.f21506A;
        if (bVar15 == null) {
            bVar15 = super.F();
        }
        this.f21438A = bVar15;
        b bVar16 = obj.f21507B;
        if (bVar16 == null) {
            bVar16 = super.H();
        }
        this.f21439B = bVar16;
        b bVar17 = obj.f21508C;
        if (bVar17 == null) {
            bVar17 = super.I();
        }
        this.f21440C = bVar17;
        b bVar18 = obj.f21509D;
        if (bVar18 == null) {
            bVar18 = super.z();
        }
        this.f21441D = bVar18;
        b bVar19 = obj.f21510E;
        if (bVar19 == null) {
            bVar19 = super.M();
        }
        this.f21442E = bVar19;
        b bVar20 = obj.f21511F;
        if (bVar20 == null) {
            bVar20 = super.O();
        }
        this.f21443F = bVar20;
        b bVar21 = obj.f21512G;
        if (bVar21 == null) {
            bVar21 = super.N();
        }
        this.f21444G = bVar21;
        b bVar22 = obj.f21513H;
        if (bVar22 == null) {
            bVar22 = super.b();
        }
        this.f21445H = bVar22;
        b bVar23 = obj.f21514I;
        if (bVar23 == null) {
            bVar23 = super.i();
        }
        this.f21446I = bVar23;
        a aVar2 = this.iBase;
        int i10 = 0;
        if (aVar2 != null) {
            if (this.f21465s == aVar2.q() && this.f21463q == this.iBase.x() && this.f21461o == this.iBase.C() && this.f21459m == this.iBase.v()) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (this.f21460n == this.iBase.u()) {
                i9 = 2;
            } else {
                i9 = 0;
            }
            int i11 = i6 | i9;
            if (this.f21442E == this.iBase.M() && this.f21441D == this.iBase.z() && this.f21470y == this.iBase.e()) {
                i10 = 4;
            }
            i10 |= i11;
        }
        this.f21447J = i10;
    }

    public final d a() {
        return this.f21457k;
    }

    public final b b() {
        return this.f21445H;
    }

    public final b c() {
        return this.f21466t;
    }

    public final b d() {
        return this.f21468v;
    }

    public final b e() {
        return this.f21470y;
    }

    public final b f() {
        return this.x;
    }

    public final b g() {
        return this.f21471z;
    }

    public final d h() {
        return this.f21453f;
    }

    public final b i() {
        return this.f21446I;
    }

    public final d j() {
        return this.f21458l;
    }

    public long k(int i6) {
        a aVar = this.iBase;
        if (aVar == null || (this.f21447J & 5) != 5) {
            return super.k(i6);
        }
        return aVar.k(i6);
    }

    public long l(int i6, int i9, int i10, int i11) {
        a aVar = this.iBase;
        if (aVar == null || (this.f21447J & 6) != 6) {
            return super.l(i6, i9, i10, i11);
        }
        return aVar.l(i6, i9, i10, i11);
    }

    public long m(long j5) {
        a aVar = this.iBase;
        if (aVar == null || (this.f21447J & 1) != 1) {
            return super.m(j5);
        }
        return aVar.m(j5);
    }

    public DateTimeZone n() {
        a aVar = this.iBase;
        if (aVar != null) {
            return aVar.n();
        }
        return null;
    }

    public final b o() {
        return this.f21469w;
    }

    public final d p() {
        return this.f21452e;
    }

    public final b q() {
        return this.f21465s;
    }

    public final b r() {
        return this.f21467u;
    }

    public final d s() {
        return this.f21451d;
    }

    public final d t() {
        return this.f21448a;
    }

    public final b u() {
        return this.f21460n;
    }

    public final b v() {
        return this.f21459m;
    }

    public final b w() {
        return this.f21464r;
    }

    public final b x() {
        return this.f21463q;
    }

    public final d y() {
        return this.f21450c;
    }

    public final b z() {
        return this.f21441D;
    }
}
