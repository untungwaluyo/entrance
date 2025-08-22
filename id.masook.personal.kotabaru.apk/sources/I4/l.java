package I4;

import B5.d;
import V3.g;
import X3.a;
import X3.b;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import b3.C0340b1;
import b3.C0343c1;
import b3.C0381p0;
import b3.C0387r1;
import b3.C0389s0;
import b3.C0401y;
import b3.R0;
import b3.Y0;
import b3.v1;
import com.google.android.gms.internal.measurement.C0573l0;
import com.google.android.gms.internal.measurement.W;
import com.google.android.gms.internal.measurement.X;
import java.util.ArrayDeque;
import java.util.Objects;

public final class l implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2656a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2657b;

    public l(R0 r02) {
        this.f2656a = 1;
        this.f2657b = r02;
    }

    public void a(Intent intent) {
        boolean z9;
        Bundle bundle = null;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString("google.message_id");
                if (string == null) {
                    string = extras.getString("message_id");
                }
                if (!TextUtils.isEmpty(string)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f2657b;
                    if (!arrayDeque.contains(string)) {
                        arrayDeque.add(string);
                    } else {
                        return;
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (RuntimeException unused) {
        }
        if (bundle == null) {
            z9 = false;
        } else {
            z9 = "1".equals(bundle.getString("google.c.a.e"));
        }
        if (z9) {
            if (bundle != null) {
                if ("1".equals(bundle.getString("google.c.a.tc"))) {
                    a aVar = (a) g.c().b(a.class);
                    Log.isLoggable("FirebaseMessaging", 3);
                    if (aVar != null) {
                        String string2 = bundle.getString("google.c.a.c_id");
                        b bVar = (b) aVar;
                        if (!Y3.a.f6499c.contains("fcm")) {
                            C0573l0 l0Var = (C0573l0) bVar.f6372a.f24375b;
                            l0Var.getClass();
                            l0Var.a(new X(l0Var, string2));
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("source", "Firebase");
                        bundle2.putString("medium", "notification");
                        bundle2.putString("campaign", string2);
                        bVar.a("fcm", "_cmp", bundle2);
                    }
                } else {
                    Log.isLoggable("FirebaseMessaging", 3);
                }
            }
            B8.g.o("_no", bundle);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0048 A[Catch:{ RuntimeException -> 0x002a, all -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0082 A[Catch:{ RuntimeException -> 0x002a, all -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0085 A[Catch:{ RuntimeException -> 0x002a, all -> 0x0027 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(com.google.android.gms.internal.measurement.W r10, android.os.Bundle r11) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f2657b
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r1 = r0.f2148b     // Catch:{ RuntimeException -> 0x002a }
            b3.s0 r1 = (b3.C0389s0) r1     // Catch:{ RuntimeException -> 0x002a }
            b3.Y r2 = r1.f8737f     // Catch:{ RuntimeException -> 0x002a }
            b3.C0389s0.l(r2)     // Catch:{ RuntimeException -> 0x002a }
            b3.W r2 = r2.f8428o     // Catch:{ RuntimeException -> 0x002a }
            java.lang.String r3 = "onActivityCreated"
            r2.a(r3)     // Catch:{ RuntimeException -> 0x002a }
            android.content.Intent r2 = r10.f13376c     // Catch:{ RuntimeException -> 0x002a }
            if (r2 == 0) goto L_0x0097
            android.net.Uri r3 = r2.getData()     // Catch:{ RuntimeException -> 0x002a }
            if (r3 == 0) goto L_0x002d
            boolean r4 = r3.isHierarchical()     // Catch:{ RuntimeException -> 0x002a }
            if (r4 != 0) goto L_0x0025
            goto L_0x002d
        L_0x0025:
            r5 = r3
            goto L_0x0046
        L_0x0027:
            r1 = move-exception
            goto L_0x00c1
        L_0x002a:
            r1 = move-exception
            goto L_0x00a4
        L_0x002d:
            android.os.Bundle r3 = r2.getExtras()     // Catch:{ RuntimeException -> 0x002a }
            r4 = 0
            if (r3 == 0) goto L_0x0045
            java.lang.String r5 = "com.android.vending.referral_url"
            java.lang.String r3 = r3.getString(r5)     // Catch:{ RuntimeException -> 0x002a }
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch:{ RuntimeException -> 0x002a }
            if (r5 != 0) goto L_0x0045
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch:{ RuntimeException -> 0x002a }
            goto L_0x0025
        L_0x0045:
            r5 = r4
        L_0x0046:
            if (r5 == 0) goto L_0x0097
            boolean r3 = r5.isHierarchical()     // Catch:{ RuntimeException -> 0x002a }
            if (r3 != 0) goto L_0x004f
            goto L_0x0097
        L_0x004f:
            b3.P1 r3 = r1.f8740i     // Catch:{ RuntimeException -> 0x002a }
            b3.C0389s0.j(r3)     // Catch:{ RuntimeException -> 0x002a }
            java.lang.String r3 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r2 = r2.getStringExtra(r3)     // Catch:{ RuntimeException -> 0x002a }
            java.lang.String r3 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com"
            boolean r3 = r3.equals(r2)     // Catch:{ RuntimeException -> 0x002a }
            if (r3 != 0) goto L_0x0077
            java.lang.String r3 = "https://www.google.com"
            boolean r3 = r3.equals(r2)     // Catch:{ RuntimeException -> 0x002a }
            if (r3 != 0) goto L_0x0077
            java.lang.String r3 = "android-app://com.google.appcrawler"
            boolean r2 = r3.equals(r2)     // Catch:{ RuntimeException -> 0x002a }
            if (r2 == 0) goto L_0x0073
            goto L_0x0077
        L_0x0073:
            java.lang.String r2 = "auto"
        L_0x0075:
            r6 = r2
            goto L_0x007a
        L_0x0077:
            java.lang.String r2 = "gs"
            goto L_0x0075
        L_0x007a:
            java.lang.String r2 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r2)     // Catch:{ RuntimeException -> 0x002a }
            if (r11 != 0) goto L_0x0085
            r2 = 1
            r4 = 1
            goto L_0x0087
        L_0x0085:
            r2 = 0
            r4 = 0
        L_0x0087:
            b3.p0 r1 = r1.f8738g     // Catch:{ RuntimeException -> 0x002a }
            b3.C0389s0.l(r1)     // Catch:{ RuntimeException -> 0x002a }
            E2.k r8 = new E2.k     // Catch:{ RuntimeException -> 0x002a }
            r2 = r8
            r3 = r9
            r2.<init>((I4.l) r3, (boolean) r4, (android.net.Uri) r5, (java.lang.String) r6, (java.lang.String) r7)     // Catch:{ RuntimeException -> 0x002a }
            r1.v(r8)     // Catch:{ RuntimeException -> 0x002a }
            goto L_0x00b4
        L_0x0097:
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.c1 r0 = r0.f8742l
            b3.C0389s0.k(r0)
            r0.u(r10, r11)
            return
        L_0x00a4:
            java.lang.Object r2 = r0.f2148b     // Catch:{ all -> 0x0027 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ all -> 0x0027 }
            b3.Y r2 = r2.f8737f     // Catch:{ all -> 0x0027 }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x0027 }
            b3.W r2 = r2.f8421g     // Catch:{ all -> 0x0027 }
            java.lang.String r3 = "Throwable caught in onActivityCreated"
            r2.b(r1, r3)     // Catch:{ all -> 0x0027 }
        L_0x00b4:
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.c1 r0 = r0.f8742l
            b3.C0389s0.k(r0)
            r0.u(r10, r11)
            return
        L_0x00c1:
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.c1 r0 = r0.f8742l
            b3.C0389s0.k(r0)
            r0.u(r10, r11)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.l.j(com.google.android.gms.internal.measurement.W, android.os.Bundle):void");
    }

    public void k(W w7) {
        C0343c1 c1Var = ((C0389s0) ((R0) this.f2657b).f2148b).f8742l;
        C0389s0.k(c1Var);
        synchronized (c1Var.f8485m) {
            try {
                if (Objects.equals(c1Var.f8481h, w7)) {
                    c1Var.f8481h = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (((C0389s0) c1Var.f2148b).f8735d.A()) {
            c1Var.f8480g.remove(Integer.valueOf(w7.f13374a));
        }
    }

    public void l(W w7) {
        C0389s0 s0Var = (C0389s0) ((R0) this.f2657b).f2148b;
        C0343c1 c1Var = s0Var.f8742l;
        C0389s0.k(c1Var);
        synchronized (c1Var.f8485m) {
            c1Var.f8484l = false;
            c1Var.f8482i = true;
        }
        C0389s0 s0Var2 = (C0389s0) c1Var.f2148b;
        s0Var2.f8741k.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!s0Var2.f8735d.A()) {
            c1Var.f8477d = null;
            C0381p0 p0Var = s0Var2.f8738g;
            C0389s0.l(p0Var);
            p0Var.v(new C0401y(c1Var, elapsedRealtime));
        } else {
            Y0 r7 = c1Var.r(w7);
            c1Var.f8478e = c1Var.f8477d;
            c1Var.f8477d = null;
            C0381p0 p0Var2 = s0Var2.f8738g;
            C0389s0.l(p0Var2);
            p0Var2.v(new C0340b1(c1Var, r7, elapsedRealtime));
        }
        v1 v1Var = s0Var.f8739h;
        C0389s0.k(v1Var);
        C0389s0 s0Var3 = (C0389s0) v1Var.f2148b;
        s0Var3.f8741k.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        C0381p0 p0Var3 = s0Var3.f8738g;
        C0389s0.l(p0Var3);
        p0Var3.v(new C0387r1(v1Var, elapsedRealtime2, 1));
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public void m(com.google.android.gms.internal.measurement.W r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f2657b
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.v1 r1 = r0.f8739h
            b3.C0389s0.k(r1)
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            M2.a r3 = r2.f8741k
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            b3.p0 r2 = r2.f8738g
            b3.C0389s0.l(r2)
            b3.r1 r5 = new b3.r1
            r6 = 0
            r5.<init>(r1, r3, r6)
            r2.v(r5)
            b3.c1 r0 = r0.f8742l
            b3.C0389s0.k(r0)
            java.lang.Object r1 = r0.f8485m
            monitor-enter(r1)
            r2 = 1
            r0.f8484l = r2     // Catch:{ all -> 0x0060 }
            com.google.android.gms.internal.measurement.W r2 = r0.f8481h     // Catch:{ all -> 0x0060 }
            boolean r2 = java.util.Objects.equals(r8, r2)     // Catch:{ all -> 0x0060 }
            r3 = 0
            if (r2 != 0) goto L_0x0065
            monitor-enter(r1)     // Catch:{ all -> 0x0060 }
            r0.f8481h = r8     // Catch:{ all -> 0x0062 }
            r0.f8482i = r3     // Catch:{ all -> 0x0062 }
            monitor-exit(r1)     // Catch:{ all -> 0x0062 }
            java.lang.Object r2 = r0.f2148b     // Catch:{ all -> 0x0060 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ all -> 0x0060 }
            b3.g r4 = r2.f8735d     // Catch:{ all -> 0x0060 }
            boolean r4 = r4.A()     // Catch:{ all -> 0x0060 }
            if (r4 == 0) goto L_0x0065
            r4 = 0
            r0.j = r4     // Catch:{ all -> 0x0060 }
            b3.p0 r2 = r2.f8738g     // Catch:{ all -> 0x0060 }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x0060 }
            b3.a1 r4 = new b3.a1     // Catch:{ all -> 0x0060 }
            r5 = 1
            r4.<init>(r0, r5)     // Catch:{ all -> 0x0060 }
            r2.v(r4)     // Catch:{ all -> 0x0060 }
            goto L_0x0065
        L_0x0060:
            r8 = move-exception
            goto L_0x00b2
        L_0x0062:
            r8 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0062 }
            throw r8     // Catch:{ all -> 0x0060 }
        L_0x0065:
            monitor-exit(r1)     // Catch:{ all -> 0x0060 }
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.g r2 = r1.f8735d
            boolean r2 = r2.A()
            if (r2 != 0) goto L_0x0085
            b3.Y0 r8 = r0.j
            r0.f8477d = r8
            b3.p0 r8 = r1.f8738g
            b3.C0389s0.l(r8)
            b3.a1 r1 = new b3.a1
            r2 = 0
            r1.<init>(r0, r2)
            r8.v(r1)
            goto L_0x00b1
        L_0x0085:
            b3.Y0 r1 = r0.r(r8)
            java.lang.String r8 = r8.f13375b
            r0.v(r8, r1, r3)
            java.lang.Object r8 = r0.f2148b
            b3.s0 r8 = (b3.C0389s0) r8
            b3.D r8 = r8.f8744n
            b3.C0389s0.i(r8)
            java.lang.Object r0 = r8.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            M2.a r1 = r0.f8741k
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            b3.p0 r0 = r0.f8738g
            b3.C0389s0.l(r0)
            b3.y r3 = new b3.y
            r3.<init>((b3.D) r8, (long) r1)
            r0.v(r3)
        L_0x00b1:
            return
        L_0x00b2:
            monitor-exit(r1)     // Catch:{ all -> 0x0060 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.l.m(com.google.android.gms.internal.measurement.W):void");
    }

    public void n(W w7, Bundle bundle) {
        Y0 y02;
        C0343c1 c1Var = ((C0389s0) ((R0) this.f2657b).f2148b).f8742l;
        C0389s0.k(c1Var);
        if (((C0389s0) c1Var.f2148b).f8735d.A() && bundle != null && (y02 = (Y0) c1Var.f8480g.get(Integer.valueOf(w7.f13374a))) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", y02.f8431c);
            bundle2.putString("name", y02.f8429a);
            bundle2.putString("referrer_name", y02.f8430b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f2656a) {
            case 0:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    if (Build.VERSION.SDK_INT <= 25) {
                        new Handler(Looper.getMainLooper()).post(new d((Object) this, (Object) intent, 3));
                        return;
                    } else {
                        a(intent);
                        return;
                    }
                } else {
                    return;
                }
            default:
                j(W.a(activity), bundle);
                return;
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        switch (this.f2656a) {
            case 0:
                return;
            default:
                k(W.a(activity));
                return;
        }
    }

    public final void onActivityPaused(Activity activity) {
        switch (this.f2656a) {
            case 0:
                return;
            default:
                l(W.a(activity));
                return;
        }
    }

    public final void onActivityResumed(Activity activity) {
        switch (this.f2656a) {
            case 0:
                return;
            default:
                m(W.a(activity));
                return;
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f2656a) {
            case 0:
                return;
            default:
                n(W.a(activity), bundle);
                return;
        }
    }

    public final void onActivityStarted(Activity activity) {
        int i6 = this.f2656a;
    }

    public final void onActivityStopped(Activity activity) {
        int i6 = this.f2656a;
    }

    public l() {
        this.f2656a = 0;
        this.f2657b = new ArrayDeque(10);
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }
}
