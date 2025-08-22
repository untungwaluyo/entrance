package b3;

import D0.d;
import F3.e;
import G.h;
import H2.m;
import I2.D;
import I4.l;
import K4.c;
import M2.a;
import T3.f;
import T3.k;
import T3.o;
import T3.p;
import U3.b;
import V2.n;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.Q1;
import com.google.android.gms.internal.measurement.R1;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class R0 extends J {

    /* renamed from: d  reason: collision with root package name */
    public l f8328d;

    /* renamed from: e  reason: collision with root package name */
    public n f8329e;

    /* renamed from: f  reason: collision with root package name */
    public final CopyOnWriteArraySet f8330f = new CopyOnWriteArraySet();

    /* renamed from: g  reason: collision with root package name */
    public boolean f8331g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicReference f8332h = new AtomicReference();

    /* renamed from: i  reason: collision with root package name */
    public final Object f8333i = new Object();
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public int f8334k = 1;

    /* renamed from: l  reason: collision with root package name */
    public J0 f8335l;

    /* renamed from: m  reason: collision with root package name */
    public J0 f8336m;

    /* renamed from: n  reason: collision with root package name */
    public PriorityQueue f8337n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f8338o;

    /* renamed from: p  reason: collision with root package name */
    public E0 f8339p = E0.f8071c;

    /* renamed from: q  reason: collision with root package name */
    public final AtomicLong f8340q = new AtomicLong(0);

    /* renamed from: r  reason: collision with root package name */
    public long f8341r = -1;

    /* renamed from: s  reason: collision with root package name */
    public final C0386r0 f8342s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f8343t = true;

    /* renamed from: u  reason: collision with root package name */
    public J0 f8344u;

    /* renamed from: v  reason: collision with root package name */
    public Q0 f8345v;

    /* renamed from: w  reason: collision with root package name */
    public J0 f8346w;
    public final c x = new c(this);

    public R0(C0389s0 s0Var) {
        super(s0Var);
        this.f8342s = new C0386r0(s0Var);
    }

    public final void A(String str, String str2, Bundle bundle) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.f8741k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        D.d(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new N0(this, bundle2, 1));
    }

    public final void B(E0 e0, long j5, boolean z9) {
        m();
        n();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        E0 t2 = h0Var.t();
        long j9 = this.f8341r;
        int i6 = e0.f8073b;
        Y y8 = s0Var.f8737f;
        if (j5 > j9 || !E0.l(t2.f8073b, i6)) {
            C0357h0 h0Var2 = s0Var.f8736e;
            C0389s0.j(h0Var2);
            h0Var2.m();
            if (E0.l(i6, h0Var2.q().getInt("consent_source", 100))) {
                SharedPreferences.Editor edit = h0Var2.q().edit();
                edit.putString("consent_settings", e0.g());
                edit.putInt("consent_source", i6);
                edit.apply();
                C0389s0.l(y8);
                y8.f8428o.b(e0, "Setting storage consent(FE)");
                this.f8341r = j5;
                if (s0Var.o().w()) {
                    C0376n1 o5 = s0Var.o();
                    o5.m();
                    o5.n();
                    o5.A(new C0370l1(o5, 2));
                } else {
                    C0376n1 o9 = s0Var.o();
                    o9.m();
                    o9.n();
                    if (o9.v()) {
                        o9.A(new C0358h1(o9, o9.C(false)));
                    }
                }
                if (z9) {
                    s0Var.o().q(new AtomicReference());
                    return;
                }
                return;
            }
            C0389s0.l(y8);
            y8.f8426m.b(Integer.valueOf(i6), "Lower precedence consent source ignored, proposed source");
            return;
        }
        C0389s0.l(y8);
        y8.f8426m.b(e0, "Dropped out-of-date consent setting, proposed settings");
    }

    public final void C(Boolean bool, boolean z9) {
        m();
        n();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8427n.b(bool, "Setting app measurement enabled (FE)");
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        h0Var.m();
        SharedPreferences.Editor edit = h0Var.q().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
        if (z9) {
            h0Var.m();
            SharedPreferences.Editor edit2 = h0Var.q().edit();
            if (bool != null) {
                edit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit2.remove("measurement_enabled_from_api");
            }
            edit2.apply();
        }
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        if (s0Var.f8755z || (bool != null && !bool.booleanValue())) {
            D();
        }
    }

    public final void D() {
        long j5;
        m();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        String r7 = h0Var.f8593n.r();
        if (r7 != null) {
            boolean equals = "unset".equals(r7);
            a aVar = s0Var.f8741k;
            if (equals) {
                aVar.getClass();
                x(System.currentTimeMillis(), (Object) null, "app", "_npa");
            } else {
                if (true != "true".equals(r7)) {
                    j5 = 0;
                } else {
                    j5 = 1;
                }
                Long valueOf = Long.valueOf(j5);
                aVar.getClass();
                x(System.currentTimeMillis(), valueOf, "app", "_npa");
            }
        }
        boolean b9 = s0Var.b();
        Y y8 = s0Var.f8737f;
        if (!b9 || !this.f8343t) {
            C0389s0.l(y8);
            y8.f8427n.a("Updating Scion state (FE)");
            C0376n1 o5 = s0Var.o();
            o5.m();
            o5.n();
            o5.A(new C0358h1(o5, o5.C(true), 3));
            return;
        }
        C0389s0.l(y8);
        y8.f8427n.a("Recording app launch after enabling measurement for the first time (FE)");
        y();
        v1 v1Var = s0Var.f8739h;
        C0389s0.k(v1Var);
        v1Var.f8791f.H();
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new I0(this));
    }

    public final void E() {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if ((s0Var.f8732a.getApplicationContext() instanceof Application) && this.f8328d != null) {
            ((Application) s0Var.f8732a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f8328d);
        }
    }

    public final void F(Bundle bundle, int i6, long j5) {
        Boolean bool;
        String str;
        B0 b02;
        String str2;
        Boolean bool2;
        n();
        E0 e0 = E0.f8071c;
        D0[] d0Arr = C0.STORAGE.f8053a;
        int length = d0Arr.length;
        int i9 = 0;
        while (true) {
            bool = null;
            if (i9 >= length) {
                str = null;
                break;
            }
            String str3 = d0Arr[i9].f8069a;
            if (bundle.containsKey(str3) && (str = bundle.getString(str3)) != null) {
                if (str.equals("granted")) {
                    bool2 = Boolean.TRUE;
                } else if (str.equals("denied")) {
                    bool2 = Boolean.FALSE;
                } else {
                    bool2 = null;
                }
                if (bool2 == null) {
                    break;
                }
            }
            i9++;
        }
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str != null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8425l.b(str, "Ignoring invalid consent setting");
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8425l.a("Valid consent values are 'granted', 'denied'");
        }
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        boolean s3 = p0Var.s();
        E0 b9 = E0.b(i6, bundle);
        Iterator it = b9.f8072a.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            b02 = B0.UNINITIALIZED;
            if (hasNext) {
                if (((B0) it.next()) != b02) {
                    H(b9, s3);
                    break;
                }
            } else {
                break;
            }
        }
        C0383q c9 = C0383q.c(i6, bundle);
        Iterator it2 = c9.f8710e.values().iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((B0) it2.next()) != b02) {
                    G(c9, s3);
                    break;
                }
            } else {
                break;
            }
        }
        if (bundle != null) {
            int ordinal = E0.d(bundle.getString("ad_personalization")).ordinal();
            if (ordinal == 2) {
                bool = Boolean.FALSE;
            } else if (ordinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            if (i6 == -30) {
                str2 = "tcf";
            } else {
                str2 = "app";
            }
            if (s3) {
                x(j5, bool.toString(), str2, "allow_personalized_ads");
                return;
            }
            w(str2, "allow_personalized_ads", bool.toString(), false, j5);
        }
    }

    public final void G(C0383q qVar, boolean z9) {
        U3.a aVar = new U3.a(this, qVar);
        if (z9) {
            m();
            aVar.run();
            return;
        }
        C0381p0 p0Var = ((C0389s0) this.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(aVar);
    }

    public final void H(E0 e0, boolean z9) {
        boolean z10;
        boolean z11;
        E0 e02;
        boolean z12;
        n();
        int i6 = e0.f8073b;
        if (i6 != -10) {
            B0 b02 = (B0) e0.f8072a.get(D0.AD_STORAGE);
            if (b02 == null) {
                b02 = B0.UNINITIALIZED;
            }
            B0 b03 = B0.UNINITIALIZED;
            if (b02 == b03) {
                B0 b04 = (B0) e0.f8072a.get(D0.ANALYTICS_STORAGE);
                if (b04 == null) {
                    b04 = b03;
                }
                if (b04 == b03) {
                    Y y8 = ((C0389s0) this.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.f8425l.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f8333i) {
            try {
                z10 = false;
                if (E0.l(i6, this.f8339p.f8073b)) {
                    E0 e03 = this.f8339p;
                    EnumMap enumMap = e0.f8072a;
                    D0[] d0Arr = (D0[]) enumMap.keySet().toArray(new D0[0]);
                    int length = d0Arr.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            z12 = false;
                            break;
                        }
                        D0 d02 = d0Arr[i9];
                        B0 b05 = (B0) enumMap.get(d02);
                        B0 b06 = (B0) e03.f8072a.get(d02);
                        B0 b07 = B0.DENIED;
                        if (b05 == b07 && b06 != b07) {
                            z12 = true;
                            break;
                        }
                        i9++;
                    }
                    D0 d03 = D0.ANALYTICS_STORAGE;
                    if (e0.i(d03) && !this.f8339p.i(d03)) {
                        z10 = true;
                    }
                    E0 k2 = e0.k(this.f8339p);
                    this.f8339p = k2;
                    e02 = k2;
                    z11 = z10;
                    z10 = true;
                } else {
                    e02 = e0;
                    z12 = false;
                    z11 = false;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (!z10) {
            Y y9 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y9);
            y9.f8426m.b(e02, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f8340q.getAndIncrement();
        if (z12) {
            this.f8332h.set((Object) null);
            O0 o02 = new O0(this, e02, andIncrement, z11, 0);
            if (z9) {
                m();
                o02.run();
                return;
            }
            C0381p0 p0Var = ((C0389s0) this.f2148b).f8738g;
            C0389s0.l(p0Var);
            p0Var.x(o02);
            return;
        }
        O0 o03 = new O0(this, e02, andIncrement, z11, 1);
        if (z9) {
            m();
            o03.run();
        } else if (i6 == 30 || i6 == -10) {
            C0381p0 p0Var2 = ((C0389s0) this.f2148b).f8738g;
            C0389s0.l(p0Var2);
            p0Var2.x(o03);
        } else {
            C0381p0 p0Var3 = ((C0389s0) this.f2148b).f8738g;
            C0389s0.l(p0Var3);
            p0Var3.v(o03);
        }
    }

    public final void I() {
        M3.a();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (s0Var.f8735d.w((String) null, H.f8132R0)) {
            C0381p0 p0Var = s0Var.f8738g;
            C0389s0.l(p0Var);
            boolean s3 = p0Var.s();
            Y y8 = s0Var.f8737f;
            if (s3) {
                C0389s0.l(y8);
                y8.f8421g.a("Cannot get trigger URIs from analytics worker thread");
            } else if (!e.s()) {
                n();
                C0389s0.l(y8);
                y8.f8428o.a("Getting trigger URIs (FE)");
                AtomicReference atomicReference = new AtomicReference();
                C0389s0.l(p0Var);
                p0Var.w(atomicReference, 10000, "get trigger URIs", new M0(this, atomicReference, 5, false));
                List list = (List) atomicReference.get();
                if (list == null) {
                    C0389s0.l(y8);
                    y8.f8423i.a("Timed out waiting for get trigger URIs");
                    return;
                }
                C0389s0.l(p0Var);
                p0Var.v(new U3.a((Object) this, (Object) list, 27));
            } else {
                C0389s0.l(y8);
                y8.f8421g.a("Cannot get trigger URIs from main thread");
            }
        }
    }

    public final PriorityQueue J() {
        if (this.f8337n == null) {
            P0 p02 = P0.f8314a;
            this.f8337n = A8.c.p(Comparator.comparing(P0.f8314a, h.f1378b));
        }
        return this.f8337n;
    }

    public final void K() {
        z1 z1Var;
        m();
        this.f8338o = false;
        if (!J().isEmpty() && !this.j && (z1Var = (z1) J().poll()) != null) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            P1 p12 = s0Var.f8740i;
            C0389s0.j(p12);
            d H8 = p12.H();
            if (H8 != null) {
                this.j = true;
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                W w7 = y8.f8428o;
                String str = z1Var.f8839a;
                w7.b(str, "Registering trigger URI");
                b e9 = H8.e(Uri.parse(str));
                if (e9 == null) {
                    this.j = false;
                    J().add(z1Var);
                    return;
                }
                e9.b(new U3.a((Object) e9, (Object) new n(this, z1Var), 0), new m(this));
            }
        }
    }

    public final boolean p() {
        return false;
    }

    public final void q(E0 e0) {
        boolean z9;
        Boolean bool;
        m();
        if ((!e0.i(D0.ANALYTICS_STORAGE) || !e0.i(D0.AD_STORAGE)) && !((C0389s0) this.f2148b).o().v()) {
            z9 = false;
        } else {
            z9 = true;
        }
        C0389s0 s0Var = (C0389s0) this.f2148b;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        if (z9 != s0Var.f8755z) {
            C0381p0 p0Var2 = s0Var.f8738g;
            C0389s0.l(p0Var2);
            p0Var2.m();
            s0Var.f8755z = z9;
            C0357h0 h0Var = ((C0389s0) this.f2148b).f8736e;
            C0389s0.j(h0Var);
            h0Var.m();
            if (h0Var.q().contains("measurement_enabled_from_api")) {
                bool = Boolean.valueOf(h0Var.q().getBoolean("measurement_enabled_from_api", true));
            } else {
                bool = null;
            }
            if (!z9 || bool == null || bool.booleanValue()) {
                C(Boolean.valueOf(z9), false);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:116:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005a, code lost:
        if (r5 > 500) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0092, code lost:
        if (r6 > 500) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ee, code lost:
        r2 = (b3.C0389s0) r1.f2148b;
        r3 = r2.f8737f;
        b3.C0389s0.l(r3);
        r3 = r3.f8428o;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f9, code lost:
        if (r13 != null) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00fb, code lost:
        r4 = "null";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00fe, code lost:
        r4 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ff, code lost:
        if (r14 != null) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0101, code lost:
        r5 = "null";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0104, code lost:
        r5 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0105, code lost:
        r3.c(r4, r5, "Logging screen view with name, class");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x010c, code lost:
        if (r1.f8477d != null) goto L_0x0111;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x010e, code lost:
        r3 = r1.f8478e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0111, code lost:
        r3 = r1.f8477d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0113, code lost:
        r5 = r2.f8740i;
        b3.C0389s0.j(r5);
        r12 = new b3.Y0(r13, r14, r5.j0(), true, r26);
        r1.f8477d = r12;
        r1.f8478e = r3;
        r1.j = r12;
        r2.f8741k.getClass();
        r5 = android.os.SystemClock.elapsedRealtime();
        r2 = r2.f8738g;
        b3.C0389s0.l(r2);
        r2.v(new b3.C0396v0(r1, r0, r12, r3, r5));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(java.lang.String r21, java.lang.String r22, android.os.Bundle r23, boolean r24, boolean r25, long r26) {
        /*
            r20 = this;
            r11 = r20
            if (r23 != 0) goto L_0x000a
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            goto L_0x000c
        L_0x000a:
            r0 = r23
        L_0x000c:
            java.lang.String r1 = "screen_view"
            r4 = r22
            boolean r1 = java.util.Objects.equals(r4, r1)
            r2 = 0
            if (r1 == 0) goto L_0x0151
            java.lang.Object r1 = r11.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.c1 r1 = r1.f8742l
            b3.C0389s0.k(r1)
            java.lang.Object r3 = r1.f8485m
            monitor-enter(r3)
            boolean r4 = r1.f8484l     // Catch:{ all -> 0x003a }
            if (r4 != 0) goto L_0x003d
            java.lang.Object r0 = r1.f2148b     // Catch:{ all -> 0x003a }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ all -> 0x003a }
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x003a }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x003a }
            b3.W r0 = r0.f8425l     // Catch:{ all -> 0x003a }
            java.lang.String r1 = "Cannot log screen view event when the app is in the background."
            r0.a(r1)     // Catch:{ all -> 0x003a }
            monitor-exit(r3)     // Catch:{ all -> 0x003a }
            goto L_0x014e
        L_0x003a:
            r0 = move-exception
            goto L_0x014f
        L_0x003d:
            java.lang.String r4 = "screen_name"
            java.lang.String r13 = r0.getString(r4)     // Catch:{ all -> 0x003a }
            r4 = 500(0x1f4, float:7.0E-43)
            if (r13 == 0) goto L_0x0077
            int r5 = r13.length()     // Catch:{ all -> 0x003a }
            if (r5 <= 0) goto L_0x005c
            int r5 = r13.length()     // Catch:{ all -> 0x003a }
            java.lang.Object r6 = r1.f2148b     // Catch:{ all -> 0x003a }
            b3.s0 r6 = (b3.C0389s0) r6     // Catch:{ all -> 0x003a }
            b3.g r6 = r6.f8735d     // Catch:{ all -> 0x003a }
            r6.getClass()     // Catch:{ all -> 0x003a }
            if (r5 <= r4) goto L_0x0077
        L_0x005c:
            java.lang.Object r0 = r1.f2148b     // Catch:{ all -> 0x003a }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ all -> 0x003a }
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x003a }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x003a }
            b3.W r0 = r0.f8425l     // Catch:{ all -> 0x003a }
            java.lang.String r1 = "Invalid screen name length for screen view. Length"
            int r2 = r13.length()     // Catch:{ all -> 0x003a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x003a }
            r0.b(r2, r1)     // Catch:{ all -> 0x003a }
            monitor-exit(r3)     // Catch:{ all -> 0x003a }
            goto L_0x014e
        L_0x0077:
            java.lang.String r5 = "screen_class"
            java.lang.String r5 = r0.getString(r5)     // Catch:{ all -> 0x003a }
            if (r5 == 0) goto L_0x00af
            int r6 = r5.length()     // Catch:{ all -> 0x003a }
            if (r6 <= 0) goto L_0x0094
            int r6 = r5.length()     // Catch:{ all -> 0x003a }
            java.lang.Object r7 = r1.f2148b     // Catch:{ all -> 0x003a }
            b3.s0 r7 = (b3.C0389s0) r7     // Catch:{ all -> 0x003a }
            b3.g r7 = r7.f8735d     // Catch:{ all -> 0x003a }
            r7.getClass()     // Catch:{ all -> 0x003a }
            if (r6 <= r4) goto L_0x00af
        L_0x0094:
            java.lang.Object r0 = r1.f2148b     // Catch:{ all -> 0x003a }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ all -> 0x003a }
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x003a }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x003a }
            b3.W r0 = r0.f8425l     // Catch:{ all -> 0x003a }
            java.lang.String r1 = "Invalid screen class length for screen view. Length"
            int r2 = r5.length()     // Catch:{ all -> 0x003a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x003a }
            r0.b(r2, r1)     // Catch:{ all -> 0x003a }
            monitor-exit(r3)     // Catch:{ all -> 0x003a }
            goto L_0x014e
        L_0x00af:
            if (r5 != 0) goto L_0x00c0
            com.google.android.gms.internal.measurement.W r4 = r1.f8481h     // Catch:{ all -> 0x003a }
            if (r4 == 0) goto L_0x00bd
            java.lang.String r4 = r4.f13375b     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r1.t(r4)     // Catch:{ all -> 0x003a }
        L_0x00bb:
            r14 = r4
            goto L_0x00c1
        L_0x00bd:
            java.lang.String r4 = "Activity"
            goto L_0x00bb
        L_0x00c0:
            r14 = r5
        L_0x00c1:
            b3.Y0 r4 = r1.f8477d     // Catch:{ all -> 0x003a }
            boolean r5 = r1.f8482i     // Catch:{ all -> 0x003a }
            if (r5 == 0) goto L_0x00ed
            if (r4 == 0) goto L_0x00ed
            r1.f8482i = r2     // Catch:{ all -> 0x003a }
            java.lang.String r2 = r4.f8430b     // Catch:{ all -> 0x003a }
            boolean r2 = java.util.Objects.equals(r2, r14)     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r4.f8429a     // Catch:{ all -> 0x003a }
            boolean r4 = java.util.Objects.equals(r4, r13)     // Catch:{ all -> 0x003a }
            if (r2 == 0) goto L_0x00ed
            if (r4 == 0) goto L_0x00ed
            java.lang.Object r0 = r1.f2148b     // Catch:{ all -> 0x003a }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ all -> 0x003a }
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x003a }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x003a }
            b3.W r0 = r0.f8425l     // Catch:{ all -> 0x003a }
            java.lang.String r1 = "Ignoring call to log screen view event with duplicate parameters."
            r0.a(r1)     // Catch:{ all -> 0x003a }
            monitor-exit(r3)     // Catch:{ all -> 0x003a }
            goto L_0x014e
        L_0x00ed:
            monitor-exit(r3)     // Catch:{ all -> 0x003a }
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r3 = r2.f8737f
            b3.C0389s0.l(r3)
            b3.W r3 = r3.f8428o
            if (r13 != 0) goto L_0x00fe
            java.lang.String r4 = "null"
            goto L_0x00ff
        L_0x00fe:
            r4 = r13
        L_0x00ff:
            if (r14 != 0) goto L_0x0104
            java.lang.String r5 = "null"
            goto L_0x0105
        L_0x0104:
            r5 = r14
        L_0x0105:
            java.lang.String r6 = "Logging screen view with name, class"
            r3.c(r4, r5, r6)
            b3.Y0 r3 = r1.f8477d
            if (r3 != 0) goto L_0x0111
            b3.Y0 r3 = r1.f8478e
            goto L_0x0113
        L_0x0111:
            b3.Y0 r3 = r1.f8477d
        L_0x0113:
            b3.Y0 r4 = new b3.Y0
            b3.P1 r5 = r2.f8740i
            b3.C0389s0.j(r5)
            long r15 = r5.j0()
            r17 = 1
            r12 = r4
            r18 = r26
            r12.<init>(r13, r14, r15, r17, r18)
            r1.f8477d = r4
            r1.f8478e = r3
            r1.j = r4
            M2.a r5 = r2.f8741k
            r5.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            b3.p0 r2 = r2.f8738g
            b3.C0389s0.l(r2)
            b3.v0 r7 = new b3.v0
            r21 = r7
            r22 = r1
            r23 = r0
            r24 = r4
            r25 = r3
            r26 = r5
            r21.<init>((b3.C0343c1) r22, (android.os.Bundle) r23, (b3.Y0) r24, (b3.Y0) r25, (long) r26)
            r2.v(r7)
        L_0x014e:
            return
        L_0x014f:
            monitor-exit(r3)     // Catch:{ all -> 0x003a }
            throw r0
        L_0x0151:
            r1 = 1
            if (r25 == 0) goto L_0x015e
            V2.n r3 = r11.f8329e
            if (r3 == 0) goto L_0x015e
            boolean r3 = b3.P1.L(r22)
            if (r3 == 0) goto L_0x0160
        L_0x015e:
            r9 = 1
            goto L_0x0161
        L_0x0160:
            r9 = 0
        L_0x0161:
            if (r21 != 0) goto L_0x0167
            java.lang.String r1 = "app"
            r3 = r1
            goto L_0x0169
        L_0x0167:
            r3 = r21
        L_0x0169:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r0)
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0176:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01d3
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r7.get(r1)
            boolean r6 = r5 instanceof android.os.Bundle
            if (r6 == 0) goto L_0x0195
            android.os.Bundle r6 = new android.os.Bundle
            android.os.Bundle r5 = (android.os.Bundle) r5
            r6.<init>(r5)
            r7.putBundle(r1, r6)
            goto L_0x0176
        L_0x0195:
            boolean r1 = r5 instanceof android.os.Parcelable[]
            if (r1 == 0) goto L_0x01b1
            android.os.Parcelable[] r5 = (android.os.Parcelable[]) r5
            r1 = 0
        L_0x019c:
            int r6 = r5.length
            if (r1 >= r6) goto L_0x0176
            r6 = r5[r1]
            boolean r8 = r6 instanceof android.os.Bundle
            if (r8 == 0) goto L_0x01ae
            android.os.Bundle r8 = new android.os.Bundle
            android.os.Bundle r6 = (android.os.Bundle) r6
            r8.<init>(r6)
            r5[r1] = r8
        L_0x01ae:
            int r1 = r1 + 1
            goto L_0x019c
        L_0x01b1:
            boolean r1 = r5 instanceof java.util.List
            if (r1 == 0) goto L_0x0176
            java.util.List r5 = (java.util.List) r5
            r1 = 0
        L_0x01b8:
            int r6 = r5.size()
            if (r1 >= r6) goto L_0x0176
            java.lang.Object r6 = r5.get(r1)
            boolean r8 = r6 instanceof android.os.Bundle
            if (r8 == 0) goto L_0x01d0
            android.os.Bundle r8 = new android.os.Bundle
            android.os.Bundle r6 = (android.os.Bundle) r6
            r8.<init>(r6)
            r5.set(r1, r8)
        L_0x01d0:
            int r1 = r1 + 1
            goto L_0x01b8
        L_0x01d3:
            java.lang.Object r0 = r11.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.p0 r0 = r0.f8738g
            b3.C0389s0.l(r0)
            b3.L0 r12 = new b3.L0
            r1 = r12
            r2 = r20
            r4 = r22
            r5 = r26
            r8 = r25
            r10 = r24
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10)
            r0.v(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.R0.r(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    public final void s() {
        Object obj;
        Object obj2;
        w1 w1Var;
        String str;
        C0389s0 s0Var;
        w1 w1Var2;
        int i6;
        R0 r02;
        String str2;
        String str3;
        int i9;
        String str4;
        o oVar;
        R1 r12;
        boolean z9;
        boolean z10;
        w1 w1Var3;
        T3.m mVar;
        Object obj3;
        boolean z11;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i10;
        int i11;
        int i12;
        int i13;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        w1 w1Var4;
        m();
        C0389s0 s0Var2 = (C0389s0) this.f2148b;
        Y y8 = s0Var2.f8737f;
        C0389s0.l(y8);
        y8.f8427n.a("Handle tcf update.");
        C0357h0 h0Var = s0Var2.f8736e;
        C0389s0.j(h0Var);
        SharedPreferences r7 = h0Var.r();
        HashMap hashMap = new HashMap();
        G g5 = H.f8150a1;
        C0357h0 h0Var2 = h0Var;
        G g9 = g5;
        C0389s0 s0Var3 = s0Var2;
        if (((Boolean) g5.a((Object) null)).booleanValue()) {
            T3.h hVar = y1.f8817a;
            Q1 q12 = Q1.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            x1 x1Var = x1.f8808a;
            String str5 = "";
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(q12, x1Var);
            obj2 = "PurposeDiagnostics";
            Q1 q13 = Q1.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            Object obj12 = "CmpSdkID";
            x1 x1Var2 = x1.f8809b;
            Object obj13 = "PolicyVersion";
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry(q13, x1Var2);
            Q1 q14 = Q1.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
            Object obj14 = "EnableAdvertiserConsentMode";
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = new AbstractMap.SimpleImmutableEntry(q14, x1Var);
            Object obj15 = "gdprApplies";
            Q1 q15 = Q1.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
            obj = "Version";
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry4 = new AbstractMap.SimpleImmutableEntry(q15, x1Var);
            Q1 q16 = Q1.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
            Q1 q17 = q15;
            Q1 q18 = q16;
            Q1 q19 = q14;
            Q1 q110 = q12;
            List asList = Arrays.asList(new Map.Entry[]{simpleImmutableEntry, simpleImmutableEntry2, simpleImmutableEntry3, simpleImmutableEntry4, new AbstractMap.SimpleImmutableEntry(q16, x1Var2), new AbstractMap.SimpleImmutableEntry(Q1.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, x1Var2), new AbstractMap.SimpleImmutableEntry(Q1.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, x1Var2)});
            if (asList instanceof Collection) {
                i9 = asList.size();
            } else {
                i9 = 4;
            }
            E4.b bVar = new E4.b(i9);
            bVar.f(asList);
            T3.m b9 = bVar.b();
            int i14 = f.f5461c;
            o oVar2 = new o("CH");
            char[] cArr = new char[5];
            boolean contains = r7.contains("IABTCF_TCString");
            int b10 = y1.b(r7, "IABTCF_CmpSdkID");
            int b11 = y1.b(r7, "IABTCF_PolicyVersion");
            int b12 = y1.b(r7, "IABTCF_gdprApplies");
            int b13 = y1.b(r7, "IABTCF_PurposeOneTreatment");
            int b14 = y1.b(r7, "IABTCF_EnableAdvertiserConsentMode");
            String a3 = y1.a(r7, "IABTCF_PublisherCC");
            E4.b bVar2 = new E4.b(4);
            k kVar = b9.f5479b;
            if (kVar == null) {
                oVar = oVar2;
                str4 = a3;
                k kVar2 = new k(b9, new T3.l(b9.f5482e, 0, b9.f5483f));
                b9.f5479b = kVar2;
                kVar = kVar2;
            } else {
                oVar = oVar2;
                str4 = a3;
            }
            p k2 = kVar.iterator();
            while (true) {
                boolean hasNext = k2.hasNext();
                r12 = R1.PURPOSE_RESTRICTION_UNDEFINED;
                if (!hasNext) {
                    break;
                }
                Q1 q111 = (Q1) k2.next();
                int a7 = q111.a();
                p pVar = k2;
                T3.m mVar2 = b9;
                StringBuilder sb = new StringBuilder(String.valueOf(a7).length() + 28);
                sb.append("IABTCF_PublisherRestrictions");
                sb.append(a7);
                String a9 = y1.a(r7, sb.toString());
                if (!TextUtils.isEmpty(a9) && a9.length() >= 755) {
                    int digit = Character.digit(a9.charAt(754), 10);
                    R1 r13 = R1.PURPOSE_RESTRICTION_NOT_ALLOWED;
                    if (digit < 0 || digit > R1.values().length || digit == 0) {
                        r12 = r13;
                    } else if (digit == 1) {
                        r12 = R1.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    } else if (digit == 2) {
                        r12 = R1.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                    }
                }
                bVar2.e(q111, r12);
                k2 = pVar;
                b9 = mVar2;
            }
            T3.m mVar3 = b9;
            T3.m b15 = bVar2.b();
            String a10 = y1.a(r7, "IABTCF_PurposeConsents");
            String a11 = y1.a(r7, "IABTCF_VendorConsents");
            if (TextUtils.isEmpty(a11) || a11.length() < 755 || a11.charAt(754) != '1') {
                z9 = false;
            } else {
                z9 = true;
            }
            String a12 = y1.a(r7, "IABTCF_PurposeLegitimateInterests");
            String a13 = y1.a(r7, "IABTCF_VendorLegitimateInterests");
            if (TextUtils.isEmpty(a13) || a13.length() < 755 || a13.charAt(754) != '1') {
                z10 = false;
            } else {
                z10 = true;
            }
            cArr[0] = '2';
            if (!((Boolean) H.f8153b1.a((Object) null)).booleanValue() || contains) {
                Q1 q112 = q110;
                R1 r14 = (R1) b15.get(q112);
                Q1 q113 = q19;
                R1 r15 = (R1) b15.get(q113);
                w1 w1Var5 = w1Var3;
                Q1 q114 = q17;
                R1 r16 = (R1) b15.get(q114);
                char[] cArr2 = cArr;
                Q1 q115 = q18;
                R1 r17 = (R1) b15.get(q115);
                T3.m mVar4 = b15;
                Q1 q116 = q115;
                E4.b bVar3 = new E4.b(4);
                Q1 q117 = q114;
                Object obj16 = obj;
                bVar3.e(obj16, "2");
                if (true != z9) {
                    obj = obj16;
                    obj3 = "0";
                } else {
                    obj = obj16;
                    obj3 = "1";
                }
                bVar3.e("VendorConsent", obj3);
                if (true != z10) {
                    z11 = z10;
                    obj4 = "0";
                } else {
                    z11 = z10;
                    obj4 = "1";
                }
                bVar3.e("VendorLegitimateInterest", obj4);
                if (b12 != 1) {
                    obj5 = "0";
                } else {
                    obj5 = "1";
                }
                bVar3.e(obj15, obj5);
                if (b14 != 1) {
                    obj6 = "0";
                } else {
                    obj6 = "1";
                }
                bVar3.e(obj14, obj6);
                bVar3.e(obj13, String.valueOf(b11));
                bVar3.e(obj12, String.valueOf(b10));
                if (b13 != 1) {
                    obj7 = "0";
                } else {
                    obj7 = "1";
                }
                bVar3.e("PurposeOneTreatment", obj7);
                String str6 = str4;
                bVar3.e("PublisherCC", str6);
                if (r14 != null) {
                    i10 = r14.a();
                } else {
                    i10 = r12.a();
                }
                bVar3.e("PublisherRestrictions1", String.valueOf(i10));
                if (r15 != null) {
                    i11 = r15.a();
                } else {
                    i11 = r12.a();
                }
                bVar3.e("PublisherRestrictions3", String.valueOf(i11));
                if (r16 != null) {
                    i12 = r16.a();
                } else {
                    i12 = r12.a();
                }
                bVar3.e("PublisherRestrictions4", String.valueOf(i12));
                if (r17 != null) {
                    i13 = r17.a();
                } else {
                    i13 = r12.a();
                }
                bVar3.e("PublisherRestrictions7", String.valueOf(i13));
                String e9 = y1.e(q112, a10, a12);
                String e10 = y1.e(q113, a10, a12);
                Q1 q118 = q117;
                String e11 = y1.e(q118, a10, a12);
                String e12 = y1.e(q116, a10, a12);
                O3.b.e("Purpose1", e9);
                Q1 q119 = q118;
                O3.b.e("Purpose3", e10);
                Q1 q120 = q113;
                O3.b.e("Purpose4", e11);
                boolean z12 = z9;
                O3.b.e("Purpose7", e12);
                String str7 = a10;
                String str8 = a12;
                bVar3.f(T3.m.a(4, new Object[]{"Purpose1", e9, "Purpose3", e10, "Purpose4", e11, "Purpose7", e12}, (E4.b) null).entrySet());
                if (true != y1.c(q112, mVar3, mVar4, oVar, cArr2, b14, b12, b13, str6, str7, str8, z12, z11)) {
                    obj8 = "0";
                } else {
                    obj8 = "1";
                }
                if (true != y1.c(q120, mVar3, mVar4, oVar, cArr2, b14, b12, b13, str6, str7, str8, z12, z11)) {
                    obj9 = "0";
                } else {
                    obj9 = "1";
                }
                if (true != y1.c(q119, mVar3, mVar4, oVar, cArr2, b14, b12, b13, str6, str7, str8, z12, z11)) {
                    obj10 = "0";
                } else {
                    obj10 = "1";
                }
                if (true != y1.c(q116, mVar3, mVar4, oVar, cArr2, b14, b12, b13, str6, str7, str8, z12, z11)) {
                    obj11 = "0";
                } else {
                    obj11 = "1";
                }
                bVar3.f(T3.m.a(5, new Object[]{"AuthorizePurpose1", obj8, "AuthorizePurpose3", obj9, "AuthorizePurpose4", obj10, "AuthorizePurpose7", obj11, obj2, new String(cArr2)}, (E4.b) null).entrySet());
                mVar = bVar3.b();
                w1Var4 = w1Var5;
            } else {
                mVar = T3.m.f5477g;
                w1Var4 = w1Var3;
            }
            w1Var = new w1(mVar);
            s0Var = s0Var3;
            str = str5;
        } else {
            obj2 = "PurposeDiagnostics";
            Object obj17 = "PolicyVersion";
            obj = "Version";
            Object obj18 = "EnableAdvertiserConsentMode";
            Object obj19 = "gdprApplies";
            Object obj20 = "CmpSdkID";
            String a14 = y1.a(r7, "IABTCF_VendorConsents");
            str = "";
            if (!str.equals(a14) && a14.length() > 754) {
                hashMap.put("GoogleConsent", String.valueOf(a14.charAt(754)));
            }
            int b16 = y1.b(r7, "IABTCF_gdprApplies");
            if (b16 != -1) {
                hashMap.put(obj19, String.valueOf(b16));
            }
            int b17 = y1.b(r7, "IABTCF_EnableAdvertiserConsentMode");
            if (b17 != -1) {
                hashMap.put(obj18, String.valueOf(b17));
            }
            int b18 = y1.b(r7, "IABTCF_PolicyVersion");
            if (b18 != -1) {
                hashMap.put(obj17, String.valueOf(b18));
            }
            String a15 = y1.a(r7, "IABTCF_PurposeConsents");
            if (!str.equals(a15)) {
                hashMap.put("PurposeConsents", a15);
            }
            int b19 = y1.b(r7, "IABTCF_CmpSdkID");
            if (b19 != -1) {
                hashMap.put(obj20, String.valueOf(b19));
            }
            w1Var = new w1(hashMap);
            s0Var = s0Var3;
        }
        Y y9 = s0Var.f8737f;
        C0389s0.l(y9);
        W w7 = y9.f8428o;
        w7.b(w1Var, "Tcf preferences read");
        boolean w9 = s0Var.f8735d.w((String) null, g9);
        a aVar = s0Var.f8741k;
        if (w9) {
            h0Var2.m();
            String string = h0Var2.q().getString("stored_tcf_param", str);
            HashMap hashMap2 = new HashMap();
            if (TextUtils.isEmpty(string)) {
                w1Var2 = new w1(hashMap2);
            } else {
                String[] split = string.split(";");
                int length = split.length;
                int i15 = 0;
                while (i15 < length) {
                    String[] split2 = split[i15].split("=");
                    if (split2.length < 2) {
                        i6 = 1;
                    } else if (y1.f8817a.contains(split2[0])) {
                        i6 = 1;
                        hashMap2.put(split2[0], split2[1]);
                    } else {
                        i6 = 1;
                    }
                    i15 += i6;
                }
                w1Var2 = new w1(hashMap2);
            }
            if (h0Var2.u(w1Var)) {
                Bundle b20 = w1Var.b();
                C0389s0.l(y9);
                w7.b(b20, "Consent generated from Tcf");
                if (b20 != Bundle.EMPTY) {
                    aVar.getClass();
                    r02 = this;
                    r02.F(b20, -30, System.currentTimeMillis());
                } else {
                    r02 = this;
                }
                Bundle bundle = new Bundle();
                HashMap hashMap3 = w1Var2.f8803a;
                if (hashMap3.isEmpty() || ((String) hashMap3.get(obj)) != null) {
                    str2 = "0";
                } else {
                    str2 = "1";
                }
                Bundle b21 = w1Var.b();
                Bundle b22 = w1Var2.b();
                if (b21.size() == b22.size() && Objects.equals(b21.getString("ad_storage"), b22.getString("ad_storage")) && Objects.equals(b21.getString("ad_personalization"), b22.getString("ad_personalization")) && Objects.equals(b21.getString("ad_user_data"), b22.getString("ad_user_data"))) {
                    str3 = "0";
                } else {
                    str3 = "1";
                }
                bundle.putString("_tcfm", str2.concat(str3));
                String str9 = (String) w1Var.f8803a.get(obj2);
                if (TextUtils.isEmpty(str9)) {
                    str9 = "200000";
                }
                bundle.putString("_tcfd2", str9);
                bundle.putString("_tcfd", w1Var.c());
                r02.t("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        if (h0Var2.u(w1Var)) {
            Bundle b23 = w1Var.b();
            C0389s0.l(y9);
            w7.b(b23, "Consent generated from Tcf");
            if (b23 != Bundle.EMPTY) {
                aVar.getClass();
                F(b23, -30, System.currentTimeMillis());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfd", w1Var.c());
            t("auto", "_tcf", bundle2);
        }
    }

    public final void t(String str, String str2, Bundle bundle) {
        m();
        ((C0389s0) this.f2148b).f8741k.getClass();
        u(System.currentTimeMillis(), bundle, str, str2);
    }

    public final void u(long j5, Bundle bundle, String str, String str2) {
        boolean z9;
        m();
        if (this.f8329e == null || P1.L(str2)) {
            z9 = true;
        } else {
            z9 = false;
        }
        v(str, str2, j5, bundle, true, z9, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:136:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x03b4  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0404  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x04c9  */
    /* JADX WARNING: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(java.lang.String r34, java.lang.String r35, long r36, android.os.Bundle r38, boolean r39, boolean r40, boolean r41) {
        /*
            r33 = this;
            r7 = r33
            r8 = r34
            r9 = r35
            r10 = r36
            r12 = r38
            r13 = r41
            r14 = 0
            r15 = 1
            I2.D.d(r34)
            I2.D.g(r38)
            r33.m()
            r33.n()
            java.lang.Object r0 = r7.f2148b
            r6 = r0
            b3.s0 r6 = (b3.C0389s0) r6
            boolean r0 = r6.b()
            b3.Y r5 = r6.f8737f
            if (r0 == 0) goto L_0x04e4
            b3.P r0 = r6.q()
            java.util.List r0 = r0.f8307l
            if (r0 == 0) goto L_0x0041
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L_0x0036
            goto L_0x0041
        L_0x0036:
            b3.C0389s0.l(r5)
            java.lang.String r0 = "Dropping non-safelisted event. event name, origin"
            b3.W r1 = r5.f8427n
            r1.c(r9, r8, r0)
            return
        L_0x0041:
            boolean r0 = r7.f8331g
            r4 = 0
            if (r0 != 0) goto L_0x0087
            r7.f8331g = r15
            boolean r0 = r6.f8733b     // Catch:{ ClassNotFoundException -> 0x007d }
            android.content.Context r1 = r6.f8732a
            java.lang.String r2 = "com.google.android.gms.tagmanager.TagManagerService"
            if (r0 != 0) goto L_0x0059
            java.lang.ClassLoader r0 = r1.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x007d }
            java.lang.Class r0 = java.lang.Class.forName(r2, r15, r0)     // Catch:{ ClassNotFoundException -> 0x007d }
            goto L_0x005d
        L_0x0059:
            java.lang.Class r0 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x007d }
        L_0x005d:
            java.lang.String r2 = "initialize"
            java.lang.Class[] r3 = new java.lang.Class[r15]     // Catch:{ Exception -> 0x0071 }
            java.lang.Class<android.content.Context> r16 = android.content.Context.class
            r3[r14] = r16     // Catch:{ Exception -> 0x0071 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r3)     // Catch:{ Exception -> 0x0071 }
            java.lang.Object[] r2 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0071 }
            r2[r14] = r1     // Catch:{ Exception -> 0x0071 }
            r0.invoke(r4, r2)     // Catch:{ Exception -> 0x0071 }
            goto L_0x0087
        L_0x0071:
            r0 = move-exception
            b3.C0389s0.l(r5)     // Catch:{ ClassNotFoundException -> 0x007d }
            b3.W r1 = r5.j     // Catch:{ ClassNotFoundException -> 0x007d }
            java.lang.String r2 = "Failed to invoke Tag Manager's initialize() method"
            r1.b(r0, r2)     // Catch:{ ClassNotFoundException -> 0x007d }
            goto L_0x0087
        L_0x007d:
            b3.C0389s0.l(r5)
            java.lang.String r0 = "Tag Manager is not found and thus will not be used"
            b3.W r1 = r5.f8426m
            r1.a(r0)
        L_0x0087:
            b3.G r0 = b3.H.f8169h1
            b3.g r2 = r6.f8735d
            boolean r0 = r2.w(r4, r0)
            M2.a r3 = r6.f8741k
            if (r0 != 0) goto L_0x00c6
            java.lang.String r0 = "_cmp"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x00c6
            java.lang.String r0 = "gclid"
            boolean r1 = r12.containsKey(r0)
            if (r1 == 0) goto L_0x00c6
            java.lang.String r0 = r12.getString(r0)
            r3.getClass()
            long r16 = java.lang.System.currentTimeMillis()
            java.lang.String r18 = "auto"
            java.lang.String r19 = "_lgclid"
            r1 = r33
            r20 = r2
            r21 = r3
            r2 = r16
            r4 = r0
            r16 = r5
            r5 = r18
            r15 = r6
            r6 = r19
            r1.x(r2, r4, r5, r6)
            goto L_0x00cd
        L_0x00c6:
            r20 = r2
            r21 = r3
            r16 = r5
            r15 = r6
        L_0x00cd:
            b3.P1 r0 = r15.f8740i
            b3.h0 r6 = r15.f8736e
            if (r39 == 0) goto L_0x00ec
            java.lang.String[] r1 = b3.P1.f8315k
            r1 = r1[r14]
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L_0x00ec
            b3.C0389s0.j(r0)
            b3.C0389s0.j(r6)
            I4.w r1 = r6.f8604z
            android.os.Bundle r1 = r1.y()
            r0.x(r12, r1)
        L_0x00ec:
            K4.c r1 = r7.x
            r2 = 40
            b3.T r3 = r15.j
            if (r13 != 0) goto L_0x015e
            java.lang.String r4 = "_iap"
            boolean r4 = r4.equals(r9)
            if (r4 != 0) goto L_0x015e
            b3.C0389s0.j(r0)
            java.lang.String r4 = "event"
            boolean r5 = r0.n0(r4, r9)
            r18 = 2
            if (r5 != 0) goto L_0x010a
            goto L_0x0129
        L_0x010a:
            java.lang.String[] r5 = b3.F0.f8077a
            java.lang.String[] r14 = b3.F0.f8078b
            boolean r5 = r0.p0(r4, r5, r14, r9)
            if (r5 != 0) goto L_0x0119
            r4 = 13
            r18 = 13
            goto L_0x0129
        L_0x0119:
            java.lang.Object r5 = r0.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            r5.getClass()
            boolean r4 = r0.q0(r2, r4, r9)
            if (r4 != 0) goto L_0x0127
            goto L_0x0129
        L_0x0127:
            r18 = 0
        L_0x0129:
            if (r18 == 0) goto L_0x015e
            b3.C0389s0.l(r16)
            java.lang.String r3 = r3.a(r9)
            java.lang.String r4 = "Invalid public event name. Event will not be logged (FE)"
            r14 = r16
            b3.W r5 = r14.f8423i
            r5.b(r3, r4)
            b3.C0389s0.j(r0)
            r3 = 1
            java.lang.String r0 = b3.P1.r(r9, r3, r2)
            if (r9 == 0) goto L_0x014a
            int r14 = r35.length()
            goto L_0x014b
        L_0x014a:
            r14 = 0
        L_0x014b:
            r2 = 0
            java.lang.String r3 = "_ev"
            r34 = r1
            r35 = r2
            r36 = r18
            r37 = r3
            r38 = r0
            r39 = r14
            b3.P1.C(r34, r35, r36, r37, r38, r39)
            return
        L_0x015e:
            r14 = r16
            b3.c1 r5 = r15.f8742l
            b3.C0389s0.k(r5)
            r4 = 0
            b3.Y0 r2 = r5.s(r4)
            java.lang.String r4 = "_sc"
            if (r2 == 0) goto L_0x0177
            boolean r18 = r12.containsKey(r4)
            if (r18 != 0) goto L_0x0177
            r10 = 1
            r2.f8432d = r10
        L_0x0177:
            if (r39 == 0) goto L_0x017d
            if (r13 != 0) goto L_0x017d
            r10 = 1
            goto L_0x017e
        L_0x017d:
            r10 = 0
        L_0x017e:
            b3.P1.e0(r2, r12, r10)
            java.lang.String r2 = "am"
            boolean r2 = r2.equals(r8)
            boolean r10 = b3.P1.L(r35)
            if (r39 == 0) goto L_0x01da
            V2.n r11 = r7.f8329e
            if (r11 == 0) goto L_0x01da
            if (r10 != 0) goto L_0x01da
            if (r2 == 0) goto L_0x0197
            r10 = 1
            goto L_0x01db
        L_0x0197:
            b3.C0389s0.l(r14)
            java.lang.String r0 = r3.a(r9)
            java.lang.String r1 = r3.e(r12)
            java.lang.String r2 = "Passing event to registered event handler (FE)"
            b3.W r3 = r14.f8427n
            r3.c(r0, r1, r2)
            V2.n r0 = r7.f8329e
            I2.D.g(r0)
            V2.n r10 = r7.f8329e
            r10.getClass()
            java.lang.Object r0 = r10.f5930b     // Catch:{ RemoteException -> 0x01c4 }
            r1 = r0
            com.google.android.gms.internal.measurement.Q r1 = (com.google.android.gms.internal.measurement.Q) r1     // Catch:{ RemoteException -> 0x01c4 }
            r2 = r36
            r4 = r38
            r5 = r34
            r6 = r35
            r1.u(r2, r4, r5, r6)     // Catch:{ RemoteException -> 0x01c4 }
            goto L_0x01d9
        L_0x01c4:
            r0 = move-exception
            java.lang.Object r1 = r10.f5931c
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r1
            b3.s0 r1 = r1.f13758g
            if (r1 == 0) goto L_0x01d9
            b3.Y r1 = r1.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r2 = "Event interceptor threw exception"
            b3.W r1 = r1.j
            r1.b(r0, r2)
        L_0x01d9:
            return
        L_0x01da:
            r10 = r2
        L_0x01db:
            boolean r2 = r15.h()
            if (r2 != 0) goto L_0x01e4
            r14 = r7
            goto L_0x04e3
        L_0x01e4:
            b3.C0389s0.j(r0)
            int r2 = r0.r0(r9)
            if (r2 == 0) goto L_0x0220
            b3.C0389s0.l(r14)
            java.lang.String r3 = r3.a(r9)
            java.lang.String r4 = "Invalid event name. Event will not be logged (FE)"
            b3.W r5 = r14.f8423i
            r5.b(r3, r4)
            r3 = 40
            r4 = 1
            java.lang.String r3 = b3.P1.r(r9, r4, r3)
            if (r9 == 0) goto L_0x0209
            int r14 = r35.length()
            goto L_0x020a
        L_0x0209:
            r14 = 0
        L_0x020a:
            b3.C0389s0.j(r0)
            java.lang.String r0 = "_ev"
            r4 = 0
            r34 = r1
            r35 = r4
            r36 = r2
            r37 = r0
            r38 = r3
            r39 = r14
            b3.P1.C(r34, r35, r36, r37, r38, r39)
            return
        L_0x0220:
            java.lang.String r11 = "_o"
            java.lang.String r1 = "_sn"
            java.lang.String r2 = "_si"
            java.lang.String[] r1 = new java.lang.String[]{r11, r1, r4, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            android.os.Bundle r12 = r0.u(r9, r12, r1, r13)
            I2.D.g(r12)
            b3.C0389s0.k(r5)
            r1 = 0
            b3.Y0 r2 = r5.s(r1)
            b3.v1 r13 = r15.f8739h
            java.lang.String r4 = "_ae"
            r39 = r10
            r16 = r11
            if (r2 == 0) goto L_0x0276
            boolean r1 = r4.equals(r9)
            if (r1 == 0) goto L_0x0276
            b3.C0389s0.k(r13)
            b3.u1 r1 = r13.f8792g
            java.lang.Object r2 = r1.f8781d
            b3.v1 r2 = (b3.v1) r2
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            M2.a r2 = r2.f8741k
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r10 = r1.f8779b
            long r10 = r2 - r10
            r1.f8779b = r2
            r1 = 0
            int r3 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0276
            r0.U(r12, r10)
        L_0x0276:
            java.lang.String r1 = "auto"
            boolean r1 = r1.equals(r8)
            java.lang.String r2 = "_ffr"
            java.lang.Object r3 = r0.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            if (r1 != 0) goto L_0x02d0
            java.lang.String r1 = "_ssr"
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L_0x02d0
            java.lang.String r1 = r12.getString(r2)
            int r2 = M2.c.f3922a
            if (r1 == 0) goto L_0x02a6
            java.lang.String r2 = r1.trim()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x029f
            goto L_0x02a6
        L_0x029f:
            if (r1 == 0) goto L_0x02a7
            java.lang.String r1 = r1.trim()
            goto L_0x02a7
        L_0x02a6:
            r1 = 0
        L_0x02a7:
            b3.h0 r2 = r3.f8736e
            b3.C0389s0.j(r2)
            E1.c r2 = r2.f8602w
            java.lang.String r2 = r2.r()
            boolean r2 = java.util.Objects.equals(r1, r2)
            if (r2 != 0) goto L_0x02c3
            b3.h0 r2 = r3.f8736e
            b3.C0389s0.j(r2)
            E1.c r2 = r2.f8602w
            r2.s(r1)
            goto L_0x02ea
        L_0x02c3:
            b3.Y r0 = r3.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r1 = "Not logging duplicate session_start_with_rollout event"
            b3.W r0 = r0.f8427n
            r0.a(r1)
            return
        L_0x02d0:
            boolean r1 = r4.equals(r9)
            if (r1 == 0) goto L_0x02ea
            b3.h0 r1 = r3.f8736e
            b3.C0389s0.j(r1)
            E1.c r1 = r1.f8602w
            java.lang.String r1 = r1.r()
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L_0x02ea
            r12.putString(r2, r1)
        L_0x02ea:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r10.add(r12)
            b3.G r1 = b3.H.f8140V0
            r2 = r20
            r11 = 0
            boolean r1 = r2.w(r11, r1)
            if (r1 == 0) goto L_0x0306
            b3.C0389s0.k(r13)
            r13.m()
            boolean r1 = r13.f8790e
            goto L_0x030f
        L_0x0306:
            b3.C0389s0.j(r6)
            b3.f0 r1 = r6.f8599t
            boolean r1 = r1.a()
        L_0x030f:
            b3.C0389s0.j(r6)
            b3.g0 r2 = r6.f8596q
            long r2 = r2.a()
            r22 = 0
            int r18 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r18 <= 0) goto L_0x0380
            r2 = r36
            boolean r18 = r6.w(r2)
            if (r18 == 0) goto L_0x0379
            if (r1 == 0) goto L_0x0379
            b3.C0389s0.l(r14)
            java.lang.String r1 = "Current session is expired, remove the session number, ID, and engagement time"
            b3.W r11 = r14.f8428o
            r11.a(r1)
            r21.getClass()
            long r24 = java.lang.System.currentTimeMillis()
            r11 = 0
            java.lang.String r18 = "auto"
            java.lang.String r20 = "_sid"
            r1 = r33
            r7 = r2
            r2 = r24
            r26 = r4
            r4 = r11
            r11 = r5
            r5 = r18
            r9 = r6
            r6 = r20
            r1.x(r2, r4, r5, r6)
            r21.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_sno"
            r1 = r33
            r1.x(r2, r4, r5, r6)
            r21.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_se"
            r1 = r33
            r1.x(r2, r4, r5, r6)
            b3.g0 r1 = r9.f8597r
            r2 = 0
            r1.b(r2)
            goto L_0x0383
        L_0x0379:
            r7 = r2
        L_0x037a:
            r26 = r4
            r11 = r5
            r2 = 0
            goto L_0x0383
        L_0x0380:
            r7 = r36
            goto L_0x037a
        L_0x0383:
            java.lang.String r1 = "extend_session"
            long r1 = r12.getLong(r1, r2)
            r3 = 1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x03a1
            b3.C0389s0.l(r14)
            java.lang.String r1 = "EXTEND_SESSION param attached: initiate a new session or extend the current active session"
            b3.W r2 = r14.f8428o
            r2.a(r1)
            b3.C0389s0.k(r13)
            y1.d r1 = r13.f8791f
            r1.I(r7)
        L_0x03a1:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Set r2 = r12.keySet()
            r1.<init>(r2)
            java.util.Collections.sort(r1)
            int r2 = r1.size()
            r3 = 0
        L_0x03b2:
            if (r3 >= r2) goto L_0x03fd
            java.lang.Object r4 = r1.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x03fa
            b3.C0389s0.j(r0)
            java.lang.Object r5 = r12.get(r4)
            boolean r6 = r5 instanceof android.os.Bundle
            if (r6 == 0) goto L_0x03d1
            r6 = 1
            android.os.Bundle[] r9 = new android.os.Bundle[r6]
            android.os.Bundle r5 = (android.os.Bundle) r5
            r6 = 0
            r9[r6] = r5
            r5 = r9
            goto L_0x03f5
        L_0x03d1:
            boolean r6 = r5 instanceof android.os.Parcelable[]
            if (r6 == 0) goto L_0x03e1
            android.os.Parcelable[] r5 = (android.os.Parcelable[]) r5
            int r6 = r5.length
            java.lang.Class<android.os.Bundle[]> r9 = android.os.Bundle[].class
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6, r9)
            android.os.Bundle[] r5 = (android.os.Bundle[]) r5
            goto L_0x03f5
        L_0x03e1:
            boolean r6 = r5 instanceof java.util.ArrayList
            if (r6 == 0) goto L_0x03f4
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r6 = r5.size()
            android.os.Bundle[] r6 = new android.os.Bundle[r6]
            java.lang.Object[] r5 = r5.toArray(r6)
            android.os.Bundle[] r5 = (android.os.Bundle[]) r5
            goto L_0x03f5
        L_0x03f4:
            r5 = 0
        L_0x03f5:
            if (r5 == 0) goto L_0x03fa
            r12.putParcelableArray(r4, r5)
        L_0x03fa:
            r4 = 1
            int r3 = r3 + r4
            goto L_0x03b2
        L_0x03fd:
            r9 = 0
        L_0x03fe:
            int r1 = r10.size()
            if (r9 >= r1) goto L_0x04bd
            java.lang.Object r1 = r10.get(r9)
            android.os.Bundle r1 = (android.os.Bundle) r1
            if (r9 == 0) goto L_0x0413
            java.lang.String r2 = "_ep"
            r7 = r34
        L_0x0410:
            r8 = r16
            goto L_0x0418
        L_0x0413:
            r7 = r34
            r2 = r35
            goto L_0x0410
        L_0x0418:
            r1.putString(r8, r7)
            if (r40 == 0) goto L_0x0421
            android.os.Bundle r1 = r0.O(r1)
        L_0x0421:
            r12 = r1
            b3.w r14 = new b3.w
            b3.v r3 = new b3.v
            r3.<init>(r12)
            r1 = r14
            r4 = r34
            r5 = r36
            r1.<init>(r2, r3, r4, r5)
            b3.n1 r1 = r15.o()
            r1.getClass()
            r1.m()
            r1.n()
            r1.y()
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.S r2 = r2.n()
            r2.getClass()
            android.os.Parcel r3 = android.os.Parcel.obtain()
            r4 = 0
            b3.C0362j.a(r14, r3, r4)
            byte[] r4 = r3.marshall()
            r3.recycle()
            int r3 = r4.length
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 <= r5) goto L_0x0474
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r2 = r2.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Event is too long for local database. Sending event directly to service"
            b3.W r2 = r2.f8422h
            r2.a(r3)
            r2 = 1
            r30 = 0
            goto L_0x047c
        L_0x0474:
            r3 = 0
            boolean r4 = r2.t(r4, r3)
            r30 = r4
            r2 = 1
        L_0x047c:
            b3.R1 r29 = r1.C(r2)
            b3.g1 r2 = new b3.g1
            r32 = 1
            r27 = r2
            r28 = r1
            r31 = r14
            r27.<init>(r28, r29, r30, r31, r32)
            r1.A(r2)
            r14 = r33
            if (r39 != 0) goto L_0x04b5
            java.util.concurrent.CopyOnWriteArraySet r1 = r14.f8330f
            java.util.Iterator r16 = r1.iterator()
        L_0x049a:
            boolean r1 = r16.hasNext()
            if (r1 == 0) goto L_0x04b5
            java.lang.Object r1 = r16.next()
            b3.G0 r1 = (b3.G0) r1
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>(r12)
            r2 = r36
            r5 = r34
            r6 = r35
            r1.a(r2, r4, r5, r6)
            goto L_0x049a
        L_0x04b5:
            r1 = 1
            int r9 = r9 + r1
            r16 = r8
            r7 = r36
            goto L_0x03fe
        L_0x04bd:
            r14 = r33
            b3.C0389s0.k(r11)
            r1 = 0
            b3.Y0 r0 = r11.s(r1)
            if (r0 == 0) goto L_0x04e3
            r1 = r35
            r0 = r26
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x04e3
            b3.C0389s0.k(r13)
            r21.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            b3.u1 r2 = r13.f8792g
            r3 = 1
            r2.a(r0, r3, r3)
        L_0x04e3:
            return
        L_0x04e4:
            r14 = r5
            b3.C0389s0.l(r14)
            java.lang.String r0 = "Event not sent since app measurement is disabled"
            b3.W r1 = r14.f8427n
            r1.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.R0.v(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean):void");
    }

    public final void w(String str, String str2, Object obj, boolean z9, long j5) {
        int i6;
        String str3;
        String str4 = str2;
        Object obj2 = obj;
        int i9 = 0;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (z9) {
            P1 p12 = s0Var.f8740i;
            C0389s0.j(p12);
            i6 = p12.s0(str2);
        } else {
            P1 p13 = s0Var.f8740i;
            C0389s0.j(p13);
            i6 = 6;
            if (p13.n0("user property", str2)) {
                if (!p13.p0("user property", F0.f8085i, (String[]) null, str2)) {
                    i6 = 15;
                } else {
                    ((C0389s0) p13.f2148b).getClass();
                    if (p13.q0(24, "user property", str2)) {
                        i6 = 0;
                    }
                }
            }
        }
        c cVar = this.x;
        if (i6 != 0) {
            C0389s0.j(s0Var.f8740i);
            String r7 = P1.r(str2, true, 24);
            if (str4 != null) {
                i9 = str2.length();
            }
            C0389s0.j(s0Var.f8740i);
            P1.C(cVar, (String) null, i6, "_ev", r7, i9);
            return;
        }
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (obj2 != null) {
            P1 p14 = s0Var.f8740i;
            C0389s0.j(p14);
            int z10 = p14.z(obj, str2);
            P1 p15 = s0Var.f8740i;
            if (z10 != 0) {
                C0389s0.j(p15);
                String r9 = P1.r(str2, true, 24);
                if ((obj2 instanceof String) || (obj2 instanceof CharSequence)) {
                    i9 = obj.toString().length();
                }
                C0389s0.j(p15);
                P1.C(cVar, (String) null, z10, "_ev", r9, i9);
                return;
            }
            C0389s0.j(p15);
            Object A9 = p15.A(obj, str2);
            if (A9 != null) {
                C0381p0 p0Var = s0Var.f8738g;
                C0389s0.l(p0Var);
                p0Var.v(new C0396v0(this, str3, str2, A9, j5));
                return;
            }
            return;
        }
        C0381p0 p0Var2 = s0Var.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.v(new C0396v0(this, str3, str2, (Object) null, j5));
    }

    public final void x(long j5, Object obj, String str, String str2) {
        String str3;
        Object obj2;
        boolean z9;
        long j9;
        Object obj3 = obj;
        D.d(str);
        D.d(str2);
        m();
        n();
        String str4 = str2;
        boolean equals = "allow_personalized_ads".equals(str4);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (equals) {
            String str5 = "_npa";
            if (obj3 instanceof String) {
                String str6 = (String) obj3;
                if (!TextUtils.isEmpty(str6)) {
                    String lowerCase = str6.toLowerCase(Locale.ENGLISH);
                    String str7 = "false";
                    if (true != str7.equals(lowerCase)) {
                        j9 = 0;
                    } else {
                        j9 = 1;
                    }
                    obj3 = Long.valueOf(j9);
                    C0357h0 h0Var = s0Var.f8736e;
                    C0389s0.j(h0Var);
                    if (j9 == 1) {
                        str7 = "true";
                    }
                    h0Var.f8593n.s(str7);
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8428o.c("non_personalized_ads(_npa)", obj3, "Setting user property(FE)");
                    obj2 = obj3;
                    str3 = str5;
                }
            }
            if (obj3 == null) {
                C0357h0 h0Var2 = s0Var.f8736e;
                C0389s0.j(h0Var2);
                h0Var2.f8593n.s("unset");
            } else {
                str5 = str4;
            }
            Y y82 = s0Var.f8737f;
            C0389s0.l(y82);
            y82.f8428o.c("non_personalized_ads(_npa)", obj3, "Setting user property(FE)");
            obj2 = obj3;
            str3 = str5;
        } else {
            obj2 = obj3;
            str3 = str4;
        }
        if (!s0Var.b()) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8428o.a("User property not set since app measurement is disabled");
        } else if (s0Var.h()) {
            M1 m12 = new M1(j5, obj2, str3, str);
            C0376n1 o5 = s0Var.o();
            o5.m();
            o5.n();
            o5.y();
            S n5 = ((C0389s0) o5.f2148b).n();
            n5.getClass();
            Parcel obtain = Parcel.obtain();
            C0362j.b(m12, obtain);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                Y y10 = ((C0389s0) n5.f2148b).f8737f;
                C0389s0.l(y10);
                y10.f8422h.a("User property too long for local database. Sending directly to service");
                z9 = false;
            } else {
                z9 = n5.t(marshall, 1);
            }
            o5.A(new C0355g1(o5, o5.C(true), z9, m12, 0));
        }
    }

    public final void y() {
        m();
        n();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (s0Var.h()) {
            C0353g gVar = s0Var.f8735d;
            ((C0389s0) gVar.f2148b).getClass();
            Boolean y8 = gVar.y("google_analytics_deferred_deep_link_enabled");
            if (y8 != null && y8.booleanValue()) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8427n.a("Deferred Deep Link feature enabled.");
                C0381p0 p0Var = s0Var.f8738g;
                C0389s0.l(p0Var);
                p0Var.v(new I0(this, 2));
            }
            C0376n1 o5 = s0Var.o();
            o5.m();
            o5.n();
            R1 C2 = o5.C(true);
            o5.y();
            C0389s0 s0Var2 = (C0389s0) o5.f2148b;
            s0Var2.f8735d.w((String) null, H.f8159d1);
            s0Var2.n().t(new byte[0], 3);
            o5.A(new C0358h1(o5, C2, 1));
            this.f8343t = false;
            C0357h0 h0Var = s0Var.f8736e;
            C0389s0.j(h0Var);
            h0Var.m();
            String string = h0Var.q().getString("previous_os_version", (String) null);
            ((C0389s0) h0Var.f2148b).p().o();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = h0Var.q().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                s0Var.p().o();
                if (!string.equals(str)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", string);
                    t("auto", "_ou", bundle);
                }
            }
        }
    }

    public final void z(Bundle bundle, long j5) {
        D.g(bundle);
        Bundle bundle2 = new Bundle(bundle);
        boolean isEmpty = TextUtils.isEmpty(bundle2.getString("app_id"));
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (!isEmpty) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.j.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Class<String> cls = String.class;
        F0.e(bundle2, "app_id", cls, (Object) null);
        F0.e(bundle2, "origin", cls, (Object) null);
        F0.e(bundle2, "name", cls, (Object) null);
        F0.e(bundle2, "value", Object.class, (Object) null);
        F0.e(bundle2, "trigger_event_name", cls, (Object) null);
        Class<Long> cls2 = Long.class;
        F0.e(bundle2, "trigger_timeout", cls2, 0L);
        F0.e(bundle2, "timed_out_event_name", cls, (Object) null);
        Class<Bundle> cls3 = Bundle.class;
        F0.e(bundle2, "timed_out_event_params", cls3, (Object) null);
        F0.e(bundle2, "triggered_event_name", cls, (Object) null);
        F0.e(bundle2, "triggered_event_params", cls3, (Object) null);
        F0.e(bundle2, "time_to_live", cls2, 0L);
        F0.e(bundle2, "expired_event_name", cls, (Object) null);
        F0.e(bundle2, "expired_event_params", cls3, (Object) null);
        D.d(bundle2.getString("name"));
        D.d(bundle2.getString("origin"));
        D.g(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j5);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        P1 p12 = s0Var.f8740i;
        C0389s0.j(p12);
        int s02 = p12.s0(string);
        T t2 = s0Var.j;
        Y y9 = s0Var.f8737f;
        if (s02 == 0) {
            P1 p13 = s0Var.f8740i;
            C0389s0.j(p13);
            if (p13.z(obj, string) == 0) {
                Object A9 = p13.A(obj, string);
                if (A9 == null) {
                    C0389s0.l(y9);
                    y9.f8421g.c(t2.c(string), obj, "Unable to normalize conditional user property value");
                    return;
                }
                F0.c(bundle2, A9);
                long j9 = bundle2.getLong("trigger_timeout");
                if (TextUtils.isEmpty(bundle2.getString("trigger_event_name")) || (j9 <= 15552000000L && j9 >= 1)) {
                    long j10 = bundle2.getLong("time_to_live");
                    if (j10 > 15552000000L || j10 < 1) {
                        C0389s0.l(y9);
                        y9.f8421g.c(t2.c(string), Long.valueOf(j10), "Invalid conditional user property time to live");
                        return;
                    }
                    C0381p0 p0Var = s0Var.f8738g;
                    C0389s0.l(p0Var);
                    p0Var.v(new N0(this, bundle2, 0));
                    return;
                }
                C0389s0.l(y9);
                y9.f8421g.c(t2.c(string), Long.valueOf(j9), "Invalid conditional user property timeout");
                return;
            }
            C0389s0.l(y9);
            y9.f8421g.c(t2.c(string), obj, "Invalid conditional user property value");
            return;
        }
        C0389s0.l(y9);
        y9.f8421g.b(t2.c(string), "Invalid conditional user property name");
    }
}
