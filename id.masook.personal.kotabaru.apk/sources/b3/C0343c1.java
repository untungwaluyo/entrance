package b3;

import I2.D;
import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.internal.measurement.W;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: b3.c1  reason: case insensitive filesystem */
public final class C0343c1 extends J {

    /* renamed from: d  reason: collision with root package name */
    public volatile Y0 f8477d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Y0 f8478e;

    /* renamed from: f  reason: collision with root package name */
    public Y0 f8479f;

    /* renamed from: g  reason: collision with root package name */
    public final ConcurrentHashMap f8480g = new ConcurrentHashMap();

    /* renamed from: h  reason: collision with root package name */
    public W f8481h;

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f8482i;
    public volatile Y0 j;

    /* renamed from: k  reason: collision with root package name */
    public Y0 f8483k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f8484l;

    /* renamed from: m  reason: collision with root package name */
    public final Object f8485m = new Object();

    public C0343c1(C0389s0 s0Var) {
        super(s0Var);
    }

    public final boolean p() {
        return false;
    }

    public final void q(Y0 y02, boolean z9, long j5) {
        boolean z10;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        D d9 = s0Var.f8744n;
        C0389s0.i(d9);
        s0Var.f8741k.getClass();
        d9.p(SystemClock.elapsedRealtime());
        if (y02 == null || !y02.f8432d) {
            z10 = false;
        } else {
            z10 = true;
        }
        v1 v1Var = s0Var.f8739h;
        C0389s0.k(v1Var);
        if (v1Var.f8792g.a(j5, z10, z9) && y02 != null) {
            y02.f8432d = false;
        }
    }

    public final Y0 r(W w7) {
        D.g(w7);
        Integer valueOf = Integer.valueOf(w7.f13374a);
        ConcurrentHashMap concurrentHashMap = this.f8480g;
        Y0 y02 = (Y0) concurrentHashMap.get(valueOf);
        if (y02 == null) {
            String t2 = t(w7.f13375b);
            P1 p12 = ((C0389s0) this.f2148b).f8740i;
            C0389s0.j(p12);
            Y0 y03 = new Y0(p12.j0(), (String) null, t2);
            concurrentHashMap.put(valueOf, y03);
            y02 = y03;
        }
        if (this.j != null) {
            return this.j;
        }
        return y02;
    }

    public final Y0 s(boolean z9) {
        n();
        m();
        if (!z9) {
            return this.f8479f;
        }
        Y0 y02 = this.f8479f;
        if (y02 != null) {
            return y02;
        }
        return this.f8483k;
    }

    public final String t(String str) {
        String str2;
        if (str == null) {
            return "Activity";
        }
        String[] split = str.split("\\.");
        int length = split.length;
        if (length > 0) {
            str2 = split[length - 1];
        } else {
            str2 = "";
        }
        int length2 = str2.length();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.f8735d.getClass();
        if (length2 <= 500) {
            return str2;
        }
        s0Var.f8735d.getClass();
        return str2.substring(0, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
    }

    public final void u(W w7, Bundle bundle) {
        Bundle bundle2;
        if (((C0389s0) this.f2148b).f8735d.A() && bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f8480g.put(Integer.valueOf(w7.f13374a), new Y0(bundle2.getLong("id"), bundle2.getString("name"), bundle2.getString("referrer_name")));
        }
    }

    public final void v(String str, Y0 y02, boolean z9) {
        Y0 y03;
        Y0 y04;
        String str2;
        Y0 y05 = y02;
        if (this.f8477d == null) {
            y03 = this.f8478e;
        } else {
            y03 = this.f8477d;
        }
        Y0 y06 = y03;
        if (y05.f8430b == null) {
            if (str != null) {
                str2 = t(str);
            } else {
                str2 = null;
            }
            y04 = new Y0(y05.f8429a, str2, y05.f8431c, y05.f8433e, y05.f8434f);
        } else {
            y04 = y05;
        }
        this.f8478e = this.f8477d;
        this.f8477d = y04;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.f8741k.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new Z0(this, y04, y06, elapsedRealtime, z9));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(b3.Y0 r18, b3.Y0 r19, long r20, boolean r22, android.os.Bundle r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = r23
            r17.m()
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L_0x002d
            long r8 = r1.f8431c
            long r10 = r2.f8431c
            int r12 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r12 != 0) goto L_0x002d
            java.lang.String r8 = r2.f8430b
            java.lang.String r9 = r1.f8430b
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 == 0) goto L_0x002d
            java.lang.String r8 = r2.f8429a
            java.lang.String r9 = r1.f8429a
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 != 0) goto L_0x002f
        L_0x002d:
            r8 = 1
            goto L_0x0030
        L_0x002f:
            r8 = 0
        L_0x0030:
            if (r22 == 0) goto L_0x0037
            b3.Y0 r9 = r0.f8479f
            if (r9 == 0) goto L_0x0037
            r6 = 1
        L_0x0037:
            boolean r9 = r1.f8433e
            java.lang.Object r10 = r0.f2148b
            b3.s0 r10 = (b3.C0389s0) r10
            if (r8 == 0) goto L_0x00c6
            if (r5 == 0) goto L_0x0048
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>(r5)
        L_0x0046:
            r14 = r8
            goto L_0x004e
        L_0x0048:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            goto L_0x0046
        L_0x004e:
            b3.P1.e0(r1, r14, r7)
            if (r2 == 0) goto L_0x006c
            java.lang.String r5 = r2.f8429a
            if (r5 == 0) goto L_0x005c
            java.lang.String r8 = "_pn"
            r14.putString(r8, r5)
        L_0x005c:
            java.lang.String r5 = r2.f8430b
            if (r5 == 0) goto L_0x0065
            java.lang.String r8 = "_pc"
            r14.putString(r8, r5)
        L_0x0065:
            long r11 = r2.f8431c
            java.lang.String r2 = "_pi"
            r14.putLong(r2, r11)
        L_0x006c:
            r11 = 0
            if (r6 == 0) goto L_0x0089
            b3.v1 r2 = r10.f8739h
            b3.C0389s0.k(r2)
            b3.u1 r2 = r2.f8792g
            long r7 = r2.f8779b
            long r7 = r3 - r7
            r2.f8779b = r3
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 <= 0) goto L_0x0089
            b3.P1 r2 = r10.f8740i
            b3.C0389s0.j(r2)
            r2.U(r14, r7)
        L_0x0089:
            b3.g r2 = r10.f8735d
            boolean r2 = r2.A()
            if (r2 != 0) goto L_0x0098
            java.lang.String r2 = "_mst"
            r7 = 1
            r14.putLong(r2, r7)
        L_0x0098:
            r2 = 1
            if (r2 == r9) goto L_0x009f
            java.lang.String r2 = "auto"
        L_0x009d:
            r15 = r2
            goto L_0x00a2
        L_0x009f:
            java.lang.String r2 = "app"
            goto L_0x009d
        L_0x00a2:
            M2.a r2 = r10.f8741k
            r2.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            if (r9 == 0) goto L_0x00b8
            r22 = r6
            long r5 = r1.f8434f
            int r13 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r13 != 0) goto L_0x00b6
            goto L_0x00ba
        L_0x00b6:
            r12 = r5
            goto L_0x00bb
        L_0x00b8:
            r22 = r6
        L_0x00ba:
            r12 = r7
        L_0x00bb:
            b3.R0 r11 = r10.f8743m
            b3.C0389s0.k(r11)
            java.lang.String r16 = "_vs"
            r11.u(r12, r14, r15, r16)
            goto L_0x00c8
        L_0x00c6:
            r22 = r6
        L_0x00c8:
            if (r22 == 0) goto L_0x00d0
            b3.Y0 r5 = r0.f8479f
            r2 = 1
            r0.q(r5, r2, r3)
        L_0x00d0:
            r0.f8479f = r1
            if (r9 == 0) goto L_0x00d6
            r0.f8483k = r1
        L_0x00d6:
            b3.n1 r2 = r10.o()
            r2.m()
            r2.n()
            U3.a r3 = new U3.a
            r3.<init>((b3.C0376n1) r2, (b3.Y0) r1)
            r2.A(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0343c1.w(b3.Y0, b3.Y0, long, boolean, android.os.Bundle):void");
    }
}
