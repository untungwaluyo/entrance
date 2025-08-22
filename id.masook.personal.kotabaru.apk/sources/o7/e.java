package o7;

import F7.a;
import I7.o;
import S0.b;
import V2.n;
import V7.l;
import a8.C0272b;
import a8.C0273c;
import android.hardware.Camera;
import android.view.Display;
import b3.C0334A;
import com.bumptech.glide.d;
import f8.C0958n;
import f8.C0966w;
import i.C1096w;
import j7.C1300a;
import j7.C1301b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import l1.C1393f;
import q7.C1616a;
import q7.c;
import s7.j;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f21347a;

    /* renamed from: b  reason: collision with root package name */
    public l f21348b;

    /* renamed from: c  reason: collision with root package name */
    public C0958n f21349c;

    /* renamed from: d  reason: collision with root package name */
    public C1300a f21350d;

    /* renamed from: e  reason: collision with root package name */
    public final C0334A f21351e;

    /* renamed from: f  reason: collision with root package name */
    public final C1096w f21352f;

    /* renamed from: g  reason: collision with root package name */
    public final j f21353g;

    /* renamed from: h  reason: collision with root package name */
    public final a f21354h;

    /* renamed from: i  reason: collision with root package name */
    public final n f21355i;

    public e(C0334A a3, C1096w wVar, j jVar, a aVar, n nVar, C1300a aVar2, l lVar) {
        a aVar3 = aVar;
        l lVar2 = lVar;
        int numberOfCameras = Camera.getNumberOfCameras();
        k.g(aVar3, "cameraRenderer");
        this.f21351e = a3;
        this.f21352f = wVar;
        this.f21353g = jVar;
        this.f21354h = aVar3;
        this.f21355i = nVar;
        C0273c x = C1393f.x(0, numberOfCameras);
        ArrayList arrayList = new ArrayList(o.L(x));
        Iterator it = x.iterator();
        while (((C0272b) it).f6753c) {
            arrayList.add(new C1510b(this.f21351e, d.i(((C0272b) it).a())));
        }
        this.f21347a = arrayList;
        this.f21348b = lVar2;
        this.f21349c = C0966w.a();
        this.f21350d = new C1300a((l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, 1023);
        this.f21351e.getClass();
        C0334A.h();
        this.f21348b = lVar2;
        this.f21350d = aVar2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object a(o7.e r17, o7.C1510b r18, N7.c r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 1
            boolean r4 = r2 instanceof o7.d
            if (r4 == 0) goto L_0x001a
            r4 = r2
            o7.d r4 = (o7.d) r4
            int r5 = r4.f21344e
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001a
            int r5 = r5 - r6
            r4.f21344e = r5
            goto L_0x001f
        L_0x001a:
            o7.d r4 = new o7.d
            r4.<init>(r0, r2)
        L_0x001f:
            java.lang.Object r2 = r4.f21343d
            M7.a r5 = M7.a.f4149a
            int r6 = r4.f21344e
            if (r6 == 0) goto L_0x003d
            if (r6 != r3) goto L_0x0035
            j7.a r0 = r4.f21346g
            boolean r1 = r2 instanceof H7.h
            if (r1 != 0) goto L_0x0030
            goto L_0x0058
        L_0x0030:
            H7.h r2 = (H7.h) r2
            java.lang.Throwable r0 = r2.f2049a
            throw r0
        L_0x0035:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003d:
            boolean r6 = r2 instanceof H7.h
            if (r6 != 0) goto L_0x019b
            j7.a r0 = r0.f21350d
            r4.f21346g = r0
            r4.f21344e = r3
            b3.A r2 = r1.j
            r2.getClass()
            b3.C0334A.h()
            f8.n r1 = r1.f21330a
            java.lang.Object r2 = r1.e0(r4)
            if (r2 != r5) goto L_0x0058
            return r5
        L_0x0058:
            f7.a r2 = (f7.C0943a) r2
            java.lang.String r1 = "capabilities"
            kotlin.jvm.internal.k.g(r2, r1)
            java.lang.String r1 = "cameraConfiguration"
            kotlin.jvm.internal.k.g(r0, r1)
            java.util.Set r1 = r2.f16192k
            V7.l r4 = r0.f19730i
            java.lang.Object r4 = r4.invoke(r1)
            s7.h r4 = (s7.C1730h) r4
            java.lang.Class<s7.i> r5 = s7.C1731i.class
            if (r4 == 0) goto L_0x0195
            boolean r6 = r1.contains(r4)
            if (r6 == 0) goto L_0x018f
            r15 = r4
            s7.i r15 = (s7.C1731i) r15
            r1 = 2143289344(0x7fc00000, float:NaN)
            int r4 = r15.f23250a
            if (r4 != 0) goto L_0x0082
            goto L_0x008a
        L_0x0082:
            int r6 = r15.f23251b
            if (r6 != 0) goto L_0x0087
            goto L_0x008a
        L_0x0087:
            float r1 = (float) r4
            float r4 = (float) r6
            float r1 = r1 / r4
        L_0x008a:
            java.lang.String r4 = "selector"
            V7.l r6 = r0.j
            kotlin.jvm.internal.k.g(r6, r4)
            double r7 = (double) r1
            r9 = 0
            double r7 = r7 * r9
            r9 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            double r7 = r7 + r9
            D7.a r4 = new D7.a
            r4.<init>(r7, r1)
            C0.b r1 = k4.u0.e(r6, r4)
            B7.b r4 = new B7.b
            r7 = 10
            r4.<init>(r15, r7)
            C0.b r1 = k4.u0.e(r1, r4)
            r4 = 2
            V7.l[] r4 = new V7.l[r4]
            r7 = 0
            r4[r7] = r1
            r4[r3] = r6
            B7.b r1 = new B7.b
            r1.<init>(r4, r3)
            java.util.Set r3 = r2.f16184b
            V7.l r4 = r0.f19722a
            java.lang.Object r4 = r4.invoke(r3)
            s7.h r4 = (s7.C1730h) r4
            java.lang.Class<s7.d> r6 = s7.C1726d.class
            if (r4 == 0) goto L_0x0189
            boolean r7 = r3.contains(r4)
            if (r7 == 0) goto L_0x0183
            r8 = r4
            s7.d r8 = (s7.C1726d) r8
            java.util.Set r3 = r2.f16185c
            V7.l r4 = r0.f19723b
            java.lang.Object r4 = r4.invoke(r3)
            s7.h r4 = (s7.C1730h) r4
            java.lang.Class<s7.f> r6 = s7.C1728f.class
            if (r4 == 0) goto L_0x017d
            boolean r7 = r3.contains(r4)
            if (r7 == 0) goto L_0x0177
            r9 = r4
            s7.f r9 = (s7.C1728f) r9
            V7.l r3 = r0.f19724c
            a8.c r4 = r2.f16189g
            int r10 = a.C0252a.x(r3, r4)
            V7.l r3 = r0.f19725d
            a8.c r4 = r2.f16190h
            int r11 = a.C0252a.x(r3, r4)
            java.util.Set r3 = r2.f16191i
            V7.l r4 = r0.f19727f
            java.lang.Object r4 = r4.invoke(r3)
            s7.h r4 = (s7.C1730h) r4
            java.lang.Class<s7.g> r6 = s7.C1729g.class
            if (r4 == 0) goto L_0x0171
            boolean r7 = r3.contains(r4)
            if (r7 == 0) goto L_0x016b
            r12 = r4
            s7.g r12 = (s7.C1729g) r12
            java.util.Set r3 = r2.j
            V7.l r4 = r0.f19728g
            java.lang.Object r4 = r4.invoke(r3)
            s7.h r4 = (s7.C1730h) r4
            java.lang.Class<s7.b> r6 = s7.C1724b.class
            if (r4 == 0) goto L_0x0165
            boolean r7 = r3.contains(r4)
            if (r7 == 0) goto L_0x015f
            r13 = r4
            s7.b r13 = (s7.C1724b) r13
            java.util.Set r3 = r2.f16193l
            java.lang.Object r1 = r1.invoke(r3)
            s7.h r1 = (s7.C1730h) r1
            if (r1 == 0) goto L_0x0159
            boolean r4 = r3.contains(r1)
            if (r4 == 0) goto L_0x0153
            r16 = r1
            s7.i r16 = (s7.C1731i) r16
            V7.l r0 = r0.f19729h
            if (r0 == 0) goto L_0x0148
            java.util.Set r1 = r2.f16194m
            java.lang.Object r0 = r0.invoke(r1)
            goto L_0x0149
        L_0x0148:
            r0 = 0
        L_0x0149:
            r14 = r0
            java.lang.Integer r14 = (java.lang.Integer) r14
            t7.a r0 = new t7.a
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        L_0x0153:
            n7.b r0 = new n7.b
            r0.<init>(r1, r5, r3)
            throw r0
        L_0x0159:
            n7.b r0 = new n7.b
            r0.<init>(r5, r3)
            throw r0
        L_0x015f:
            n7.b r0 = new n7.b
            r0.<init>(r4, r6, r3)
            throw r0
        L_0x0165:
            n7.b r0 = new n7.b
            r0.<init>(r6, r3)
            throw r0
        L_0x016b:
            n7.b r0 = new n7.b
            r0.<init>(r4, r6, r3)
            throw r0
        L_0x0171:
            n7.b r0 = new n7.b
            r0.<init>(r6, r3)
            throw r0
        L_0x0177:
            n7.b r0 = new n7.b
            r0.<init>(r4, r6, r3)
            throw r0
        L_0x017d:
            n7.b r0 = new n7.b
            r0.<init>(r6, r3)
            throw r0
        L_0x0183:
            n7.b r0 = new n7.b
            r0.<init>(r4, r6, r3)
            throw r0
        L_0x0189:
            n7.b r0 = new n7.b
            r0.<init>(r6, r3)
            throw r0
        L_0x018f:
            n7.b r0 = new n7.b
            r0.<init>(r4, r5, r1)
            throw r0
        L_0x0195:
            n7.b r0 = new n7.b
            r0.<init>(r5, r1)
            throw r0
        L_0x019b:
            H7.h r2 = (H7.h) r2
            java.lang.Throwable r0 = r2.f2049a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.e.a(o7.e, o7.b, N7.c):java.lang.Object");
    }

    public final b b() {
        Display display = (Display) this.f21352f.f17359b;
        k.b(display, "display");
        int rotation = display.getRotation();
        c cVar = c.f22372c;
        if (rotation == 0) {
            return cVar;
        }
        if (rotation == 1) {
            return C1616a.f22369c;
        }
        if (rotation == 2) {
            return c.f22373d;
        }
        if (rotation != 3) {
            return cVar;
        }
        return C1616a.f22370d;
    }

    public final C1510b c() {
        try {
            return (C1510b) this.f21349c.G();
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Camera has not started!");
        }
    }

    public final void d(C1301b bVar) {
        this.f21351e.getClass();
        C0334A.h();
        C1300a aVar = this.f21350d;
        k.g(aVar, "savedConfiguration");
        l f9 = bVar.f();
        if (f9 == null) {
            f9 = aVar.f19722a;
        }
        l lVar = f9;
        l g5 = bVar.g();
        if (g5 == null) {
            g5 = aVar.f19723b;
        }
        l lVar2 = g5;
        l c9 = bVar.c();
        if (c9 == null) {
            c9 = aVar.f19725d;
        }
        l lVar3 = c9;
        l h5 = bVar.h();
        if (h5 == null) {
            h5 = aVar.f19726e;
        }
        l lVar4 = h5;
        l d9 = bVar.d();
        if (d9 == null) {
            d9 = aVar.f19727f;
        }
        l lVar5 = d9;
        l a3 = bVar.a();
        if (a3 == null) {
            a3 = aVar.f19729h;
        }
        l lVar6 = a3;
        l e9 = bVar.e();
        if (e9 == null) {
            e9 = aVar.f19730i;
        }
        l lVar7 = e9;
        l b9 = bVar.b();
        if (b9 == null) {
            b9 = aVar.j;
        }
        this.f21350d = new C1300a(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, b9, 68);
    }
}
