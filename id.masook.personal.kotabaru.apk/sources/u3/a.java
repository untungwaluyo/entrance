package U3;

import E2.n;
import E2.o;
import F2.b;
import F2.e;
import F2.g;
import H2.B;
import H2.l;
import I2.D;
import I2.t;
import K5.h;
import L8.d;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import b3.A0;
import b3.C0347e;
import b3.C0376n1;
import b3.C0380p;
import b3.C0383q;
import b3.C0389s0;
import b3.C0402y0;
import b3.H0;
import b3.R0;
import b3.Y0;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import io.sentry.internal.debugmeta.c;
import java.util.Objects;

public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5569a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5570b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f5571c;

    public /* synthetic */ a(int i6, Object obj, Object obj2, boolean z9) {
        this.f5569a = i6;
        this.f5571c = obj;
        this.f5570b = obj2;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Exception, E2.p] */
    private final void a() {
        n nVar = (n) this.f5570b;
        int i6 = ((o) this.f5571c).f979a;
        synchronized (nVar) {
            o oVar = (o) nVar.f977e.get(i6);
            if (oVar != null) {
                nVar.f977e.remove(i6);
                oVar.b(new Exception("Timed out waiting for response", (Throwable) null));
                nVar.c();
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v6, types: [H2.f, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v6, types: [H2.f, java.lang.Object] */
    private final void b() {
        boolean z9;
        int i6 = 0;
        if (((l) this.f5571c).f1925b) {
            b bVar = ((B) this.f5570b).f1887b;
            if (bVar.f1132b == 0 || bVar.f1133c == null) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9) {
                l lVar = (l) this.f5571c;
                ? r42 = lVar.f1924a;
                Activity a3 = lVar.a();
                PendingIntent pendingIntent = bVar.f1133c;
                D.g(pendingIntent);
                int i9 = ((B) this.f5570b).f1886a;
                int i10 = GoogleApiActivity.f13183b;
                Intent intent = new Intent(a3, GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i9);
                intent.putExtra("notify_manager", false);
                r42.startActivityForResult(intent, 1);
                return;
            }
            l lVar2 = (l) this.f5571c;
            if (lVar2.f1928e.a(lVar2.a(), (String) null, bVar.f1132b) != null) {
                l lVar3 = (l) this.f5571c;
                lVar3.f1928e.g(lVar3.a(), lVar3.f1924a, bVar.f1132b, (l) this.f5571c);
            } else if (bVar.f1132b == 18) {
                l lVar4 = (l) this.f5571c;
                e eVar = lVar4.f1928e;
                Activity a7 = lVar4.a();
                eVar.getClass();
                ProgressBar progressBar = new ProgressBar(a7, (AttributeSet) null, 16842874);
                progressBar.setIndeterminate(true);
                progressBar.setVisibility(0);
                AlertDialog.Builder builder = new AlertDialog.Builder(a7);
                builder.setView(progressBar);
                builder.setMessage(t.b(a7, 18));
                builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                AlertDialog create = builder.create();
                e.e(a7, create, "GooglePlayServicesUpdatingDialog", lVar4);
                l lVar5 = (l) this.f5571c;
                Context applicationContext = lVar5.a().getApplicationContext();
                c cVar = new c(19, this, create, false);
                lVar5.f1928e.getClass();
                IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                intentFilter.addDataScheme("package");
                zabx zabx = new zabx(cVar);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 33) {
                    if (i11 >= 33) {
                        i6 = 2;
                    }
                    Intent unused = applicationContext.registerReceiver(zabx, intentFilter, i6);
                } else {
                    applicationContext.registerReceiver(zabx, intentFilter);
                }
                zabx.f13191a = applicationContext;
                if (!g.b(applicationContext)) {
                    l lVar6 = (l) this.f5571c;
                    lVar6.f1926c.set((Object) null);
                    S2.e eVar2 = lVar6.f1930g.f1917n;
                    eVar2.sendMessage(eVar2.obtainMessage(3));
                    if (create.isShowing()) {
                        create.dismiss();
                    }
                    synchronized (zabx) {
                        try {
                            Context context = zabx.f13191a;
                            if (context != null) {
                                context.unregisterReceiver(zabx);
                            }
                            zabx.f13191a = null;
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                            }
                        }
                    }
                }
            } else {
                l lVar7 = (l) this.f5571c;
                int i12 = ((B) this.f5570b).f1886a;
                lVar7.f1926c.set((Object) null);
                lVar7.f1930g.h(bVar, i12);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [b3.r, b3.z0] */
    /* JADX WARNING: type inference failed for: r0v22, types: [L1.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v40, types: [b3.J, I.y, b3.V0] */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0406, code lost:
        if (r2.I() == 1) goto L_0x040c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x032a  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0347  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x04cc  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x04d0  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x04fd  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0515  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x052d  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x05c8  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x05fa  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x062d  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x068d  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x07f3  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x0860  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x019c A[Catch:{ NameNotFoundException -> 0x01c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0257  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x026f A[Catch:{ IllegalStateException -> 0x0284 }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0270 A[Catch:{ IllegalStateException -> 0x0284 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0275 A[Catch:{ IllegalStateException -> 0x0284 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02ab  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x02ca A[SYNTHETIC, Splitter:B:99:0x02ca] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void c() {
        /*
            r27 = this;
            r1 = r27
            java.lang.Object r0 = r1.f5571c
            r8 = r0
            b3.s0 r8 = (b3.C0389s0) r8
            b3.p0 r0 = r8.f8738g
            b3.C0389s0.l(r0)
            r0.m()
            b3.g r9 = r8.f8735d
            java.lang.Object r0 = r9.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            r0.getClass()
            b3.r r0 = new b3.r
            r0.<init>(r8)
            r0.p()
            r8.f8749s = r0
            java.lang.Object r0 = r1.f5570b
            r10 = r0
            b3.H0 r10 = (b3.H0) r10
            com.google.android.gms.internal.measurement.U r0 = r10.f8208d
            if (r0 != 0) goto L_0x002e
            r6 = 0
            goto L_0x0031
        L_0x002e:
            long r2 = r0.f13346a
            r6 = r2
        L_0x0031:
            b3.P r13 = new b3.P
            long r4 = r10.f8207c
            r2 = r13
            r3 = r8
            r2.<init>(r3, r4, r6)
            r13.o()
            r8.f8750t = r13
            b3.S r0 = new b3.S
            r0.<init>(r8)
            r0.o()
            r8.f8747q = r0
            b3.n1 r0 = new b3.n1
            r0.<init>(r8)
            r0.o()
            r8.f8748r = r0
            b3.P1 r2 = r8.f8740i
            boolean r0 = r2.f8838c
            java.lang.String r3 = "Can't initialize twice"
            if (r0 != 0) goto L_0x0876
            r2.m()
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            long r4 = r0.nextLong()
            r6 = 0
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 != 0) goto L_0x0085
            long r4 = r0.nextLong()
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x0085
            java.lang.Object r0 = r2.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.Y r0 = r0.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r6 = "Utils falling back to Random for random id"
            b3.W r0 = r0.j
            r0.a(r6)
        L_0x0085:
            java.util.concurrent.atomic.AtomicLong r0 = r2.f8317e
            r0.set(r4)
            java.lang.Object r0 = r2.f2148b
            r4 = r0
            b3.s0 r4 = (b3.C0389s0) r4
            java.util.concurrent.atomic.AtomicInteger r0 = r4.f8730C
            r0.incrementAndGet()
            r5 = 1
            r2.f8838c = r5
            b3.h0 r6 = r8.f8736e
            boolean r0 = r6.f8838c
            if (r0 != 0) goto L_0x086f
            java.lang.Object r0 = r6.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            android.content.Context r0 = r0.f8732a
            java.lang.String r7 = "com.google.android.gms.measurement.prefs"
            r14 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r7, r14)
            r6.f8584d = r0
            java.lang.String r7 = "has_been_opened"
            boolean r0 = r0.getBoolean(r7, r14)
            r6.f8598s = r0
            if (r0 != 0) goto L_0x00c3
            android.content.SharedPreferences r0 = r6.f8584d
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r14 = 1
            r0.putBoolean(r7, r14)
            r0.apply()
        L_0x00c3:
            L1.c r0 = new L1.c
            b3.G r7 = b3.H.f8157d
            r14 = 0
            java.lang.Object r7 = r7.a(r14)
            java.lang.Long r7 = (java.lang.Long) r7
            long r14 = r7.longValue()
            r11 = 0
            long r11 = java.lang.Math.max(r11, r14)
            r0.<init>()
            java.util.Objects.requireNonNull(r6)
            r0.f3692e = r6
            java.lang.String r7 = "health_monitor"
            I2.D.d(r7)
            r14 = 0
            int r7 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r7 <= 0) goto L_0x00ed
            r7 = 1
            goto L_0x00ee
        L_0x00ed:
            r7 = 0
        L_0x00ee:
            I2.D.b(r7)
            java.lang.String r7 = "health_monitor:start"
            r0.f3689b = r7
            java.lang.String r7 = "health_monitor:count"
            r0.f3690c = r7
            java.lang.String r7 = "health_monitor:value"
            r0.f3691d = r7
            r0.f3688a = r11
            r6.f8586f = r0
            java.lang.Object r0 = r6.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f8730C
            r0.incrementAndGet()
            r6.f8838c = r5
            b3.P r7 = r8.f8750t
            boolean r0 = r7.f8216c
            if (r0 != 0) goto L_0x0868
            java.lang.Object r0 = r7.f2148b
            r11 = r0
            b3.s0 r11 = (b3.C0389s0) r11
            b3.Y r0 = r11.f8737f
            b3.C0389s0.l(r0)
            long r14 = r7.f8306k
            java.lang.Long r12 = java.lang.Long.valueOf(r14)
            long r14 = r7.j
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            b3.W r0 = r0.f8428o
            java.lang.String r15 = "sdkVersion bundled with app, dynamiteVersion"
            r0.c(r12, r14, r15)
            android.content.Context r12 = r11.f8732a
            java.lang.String r14 = r12.getPackageName()
            android.content.pm.PackageManager r15 = r12.getPackageManager()
            b3.Y r5 = r11.f8737f
            java.lang.String r0 = "Unknown"
            java.lang.String r1 = ""
            r19 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.String r20 = "unknown"
            if (r15 != 0) goto L_0x0164
            b3.C0389s0.l(r5)
            r21 = r0
            b3.X r0 = b3.Y.u(r14)
            r22 = r3
            java.lang.String r3 = "PackageManager is null, app identity information might be inaccurate. appId"
            r23 = r10
            b3.W r10 = r5.f8421g
            r10.b(r0, r3)
        L_0x0159:
            r24 = r6
            r10 = r20
            r0 = r21
            r3 = r0
        L_0x0160:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x01d8
        L_0x0164:
            r21 = r0
            r22 = r3
            r23 = r10
            java.lang.String r20 = r15.getInstallerPackageName(r14)     // Catch:{ IllegalArgumentException -> 0x0171 }
        L_0x016e:
            r0 = r20
            goto L_0x0180
        L_0x0171:
            b3.C0389s0.l(r5)
            b3.X r0 = b3.Y.u(r14)
            java.lang.String r3 = "Error retrieving app installer package name. appId"
            b3.W r10 = r5.f8421g
            r10.b(r0, r3)
            goto L_0x016e
        L_0x0180:
            if (r0 != 0) goto L_0x0187
            java.lang.String r0 = "manual_install"
        L_0x0184:
            r20 = r0
            goto L_0x0191
        L_0x0187:
            java.lang.String r3 = "com.android.vending"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0184
            r20 = r1
        L_0x0191:
            java.lang.String r0 = r12.getPackageName()     // Catch:{ NameNotFoundException -> 0x01c0 }
            r3 = 0
            android.content.pm.PackageInfo r0 = r15.getPackageInfo(r0, r3)     // Catch:{ NameNotFoundException -> 0x01c0 }
            if (r0 == 0) goto L_0x0159
            android.content.pm.ApplicationInfo r3 = r0.applicationInfo     // Catch:{ NameNotFoundException -> 0x01c0 }
            java.lang.CharSequence r3 = r15.getApplicationLabel(r3)     // Catch:{ NameNotFoundException -> 0x01c0 }
            boolean r10 = android.text.TextUtils.isEmpty(r3)     // Catch:{ NameNotFoundException -> 0x01c0 }
            if (r10 != 0) goto L_0x01ad
            java.lang.String r3 = r3.toString()     // Catch:{ NameNotFoundException -> 0x01c0 }
            goto L_0x01af
        L_0x01ad:
            r3 = r21
        L_0x01af:
            java.lang.String r10 = r0.versionName     // Catch:{ NameNotFoundException -> 0x01be }
            int r0 = r0.versionCode     // Catch:{ NameNotFoundException -> 0x01ba }
            r24 = r6
            r6 = r0
            r0 = r10
            r10 = r20
            goto L_0x01d8
        L_0x01ba:
            r0 = r3
            r21 = r10
            goto L_0x01c2
        L_0x01be:
            r0 = r3
            goto L_0x01c2
        L_0x01c0:
            r0 = r21
        L_0x01c2:
            b3.C0389s0.l(r5)
            b3.X r3 = b3.Y.u(r14)
            java.lang.String r10 = "Error retrieving package info. appId, appName"
            r24 = r6
            b3.W r6 = r5.f8421g
            r6.c(r3, r0, r10)
            r3 = r0
            r10 = r20
            r0 = r21
            goto L_0x0160
        L_0x01d8:
            r7.f8300d = r14
            r7.f8303g = r10
            r7.f8301e = r0
            r7.f8302f = r6
            r7.f8304h = r3
            r6 = r4
            r3 = 0
            r7.f8305i = r3
            int r0 = r11.f()
            if (r0 == 0) goto L_0x0257
            r3 = 1
            if (r0 == r3) goto L_0x024c
            r3 = 3
            if (r0 == r3) goto L_0x0241
            r3 = 4
            if (r0 == r3) goto L_0x0236
            r3 = 6
            if (r0 == r3) goto L_0x022b
            r3 = 7
            if (r0 == r3) goto L_0x0220
            r3 = 8
            if (r0 == r3) goto L_0x0215
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement disabled"
            b3.W r4 = r5.f8426m
            r4.a(r3)
            b3.C0389s0.l(r5)
            java.lang.String r3 = "Invalid scion state in identity"
            b3.W r4 = r5.f8422h
            r4.a(r3)
            goto L_0x0261
        L_0x0215:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement disabled due to denied storage consent"
            b3.W r4 = r5.f8426m
            r4.a(r3)
            goto L_0x0261
        L_0x0220:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement disabled via the global data collection setting"
            b3.W r4 = r5.f8426m
            r4.a(r3)
            goto L_0x0261
        L_0x022b:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics"
            b3.W r4 = r5.f8425l
            r4.a(r3)
            goto L_0x0261
        L_0x0236:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement disabled via the manifest"
            b3.W r4 = r5.f8426m
            r4.a(r3)
            goto L_0x0261
        L_0x0241:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement disabled by setAnalyticsCollectionEnabled(false)"
            b3.W r4 = r5.f8426m
            r4.a(r3)
            goto L_0x0261
        L_0x024c:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement deactivated via the manifest"
            b3.W r4 = r5.f8426m
            r4.a(r3)
            goto L_0x0261
        L_0x0257:
            b3.C0389s0.l(r5)
            java.lang.String r3 = "App measurement collection enabled"
            b3.W r4 = r5.f8428o
            r4.a(r3)
        L_0x0261:
            r7.f8310o = r1
            java.lang.String r3 = r11.f8746p     // Catch:{ IllegalStateException -> 0x0284 }
            java.lang.String r3 = b3.F0.b(r12, r3)     // Catch:{ IllegalStateException -> 0x0284 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ IllegalStateException -> 0x0284 }
            if (r4 == 0) goto L_0x0270
            goto L_0x0271
        L_0x0270:
            r1 = r3
        L_0x0271:
            r7.f8310o = r1     // Catch:{ IllegalStateException -> 0x0284 }
            if (r0 != 0) goto L_0x0293
            b3.C0389s0.l(r5)     // Catch:{ IllegalStateException -> 0x0284 }
            b3.W r0 = r5.f8428o     // Catch:{ IllegalStateException -> 0x0284 }
            java.lang.String r1 = "App measurement enabled for app package, google app id"
            java.lang.String r3 = r7.f8300d     // Catch:{ IllegalStateException -> 0x0284 }
            java.lang.String r4 = r7.f8310o     // Catch:{ IllegalStateException -> 0x0284 }
            r0.c(r3, r4, r1)     // Catch:{ IllegalStateException -> 0x0284 }
            goto L_0x0293
        L_0x0284:
            r0 = move-exception
            b3.C0389s0.l(r5)
            b3.X r1 = b3.Y.u(r14)
            java.lang.String r3 = "Fetching Google App Id failed with exception. appId"
            b3.W r4 = r5.f8421g
            r4.c(r1, r0, r3)
        L_0x0293:
            r1 = 0
            r7.f8307l = r1
            b3.g r0 = r11.f8735d
            r0.getClass()
            java.lang.String r3 = "analytics.safelisted_events"
            I2.D.d(r3)
            android.os.Bundle r4 = r0.x()
            java.lang.Object r0 = r0.f2148b
            r10 = r0
            b3.s0 r10 = (b3.C0389s0) r10
            if (r4 != 0) goto L_0x02b9
            b3.Y r0 = r10.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r3 = "Failed to load metadata: Metadata bundle is null"
            b3.W r0 = r0.f8421g
            r0.a(r3)
        L_0x02b7:
            r0 = r1
            goto L_0x02c8
        L_0x02b9:
            boolean r0 = r4.containsKey(r3)
            if (r0 != 0) goto L_0x02c0
            goto L_0x02b7
        L_0x02c0:
            int r0 = r4.getInt(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x02c8:
            if (r0 == 0) goto L_0x02ed
            android.content.Context r3 = r10.f8732a     // Catch:{ NotFoundException -> 0x02e0 }
            android.content.res.Resources r3 = r3.getResources()     // Catch:{ NotFoundException -> 0x02e0 }
            int r0 = r0.intValue()     // Catch:{ NotFoundException -> 0x02e0 }
            java.lang.String[] r0 = r3.getStringArray(r0)     // Catch:{ NotFoundException -> 0x02e0 }
            if (r0 != 0) goto L_0x02db
            goto L_0x02ed
        L_0x02db:
            java.util.List r1 = java.util.Arrays.asList(r0)     // Catch:{ NotFoundException -> 0x02e0 }
            goto L_0x02ed
        L_0x02e0:
            r0 = move-exception
            b3.Y r3 = r10.f8737f
            b3.C0389s0.l(r3)
            java.lang.String r4 = "Failed to load string array from metadata: resource not found"
            b3.W r3 = r3.f8421g
            r3.b(r0, r4)
        L_0x02ed:
            if (r1 != 0) goto L_0x02f0
            goto L_0x031f
        L_0x02f0:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x0301
            b3.C0389s0.l(r5)
            java.lang.String r0 = "Safelisted event list is empty. Ignoring"
            b3.W r1 = r5.f8425l
            r1.a(r0)
            goto L_0x0321
        L_0x0301:
            java.util.Iterator r0 = r1.iterator()
        L_0x0305:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x031f
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            b3.P1 r4 = r11.f8740i
            b3.C0389s0.j(r4)
            java.lang.String r5 = "safelisted event"
            boolean r3 = r4.o0(r5, r3)
            if (r3 != 0) goto L_0x0305
            goto L_0x0321
        L_0x031f:
            r7.f8307l = r1
        L_0x0321:
            if (r15 == 0) goto L_0x032a
            boolean r0 = O2.a.h(r12)
            r7.f8309n = r0
            goto L_0x032d
        L_0x032a:
            r1 = 0
            r7.f8309n = r1
        L_0x032d:
            java.lang.Object r0 = r7.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f8730C
            r0.incrementAndGet()
            r1 = 1
            r7.f8216c = r1
            b3.V0 r0 = new b3.V0
            r0.<init>(r8)
            r0.o()
            r8.f8751u = r0
            boolean r1 = r0.f8216c
            if (r1 != 0) goto L_0x0860
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            android.content.Context r1 = r1.f8732a
            java.lang.String r3 = "jobscheduler"
            java.lang.Object r1 = r1.getSystemService(r3)
            android.app.job.JobScheduler r1 = (android.app.job.JobScheduler) r1
            r0.f8398d = r1
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f8730C
            r1.incrementAndGet()
            r1 = 1
            r0.f8216c = r1
            b3.Y r0 = r8.f8737f
            b3.C0389s0.l(r0)
            r9.r()
            r3 = 130000(0x1fbd0, double:6.42285E-319)
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "App measurement initialized, version"
            b3.W r4 = r0.f8426m
            r4.b(r1, r3)
            b3.C0389s0.l(r0)
            java.lang.String r1 = "To enable debug logging run: adb shell setprop log.tag.FA VERBOSE"
            r4.a(r1)
            java.lang.String r1 = r13.s()
            java.lang.String r3 = r9.f8560d
            boolean r3 = r2.N(r1, r3)
            if (r3 == 0) goto L_0x0396
            b3.C0389s0.l(r0)
            java.lang.String r1 = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none."
            r4.a(r1)
            goto L_0x03a6
        L_0x0396:
            b3.C0389s0.l(r0)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "
            java.lang.String r1 = r3.concat(r1)
            r4.a(r1)
        L_0x03a6:
            b3.C0389s0.l(r0)
            java.lang.String r1 = "Debug-level message logging enabled"
            b3.W r3 = r0.f8427n
            r3.a(r1)
            int r1 = r8.f8728A
            java.util.concurrent.atomic.AtomicInteger r5 = r8.f8730C
            int r7 = r5.get()
            b3.W r10 = r0.f8421g
            if (r1 == r7) goto L_0x03d2
            b3.C0389s0.l(r0)
            int r1 = r8.f8728A
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r5 = r5.get()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r7 = "Not all components initialized"
            r10.c(r1, r5, r7)
        L_0x03d2:
            r1 = 1
            r8.f8752v = r1
            b3.p0 r1 = r8.f8738g
            b3.C0389s0.l(r1)
            r1.m()
            b3.V0 r1 = r8.f8751u
            b3.C0389s0.i(r1)
            b3.V0 r1 = r8.f8751u
            int r1 = r1.r()
            com.google.android.gms.internal.measurement.M3.a()
            b3.G r5 = b3.H.f8132R0
            r7 = 0
            boolean r5 = r9.w(r7, r5)
            r11 = 0
            r12 = 2
            if (r1 != r12) goto L_0x03f8
            r1 = 1
            goto L_0x03f9
        L_0x03f8:
            r1 = 0
        L_0x03f9:
            r13 = 1
            if (r5 == 0) goto L_0x0409
            r2.m()
            long r18 = r2.I()
            int r5 = (r18 > r13 ? 1 : (r18 == r13 ? 0 : -1))
            if (r5 != 0) goto L_0x0409
            goto L_0x040c
        L_0x0409:
            if (r1 == 0) goto L_0x044c
            r1 = 1
        L_0x040c:
            r2.m()
            android.content.IntentFilter r5 = new android.content.IntentFilter
            r5.<init>()
            java.lang.String r15 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            r5.addAction(r15)
            java.lang.String r15 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            r5.addAction(r15)
            com.google.android.gms.measurement.internal.zzw r15 = new com.google.android.gms.measurement.internal.zzw
            r15.<init>(r6)
            android.content.Context r13 = r6.f8732a
            K.e.l(r13, r15, r5, r12)
            b3.Y r5 = r6.f8737f
            b3.C0389s0.l(r5)
            java.lang.String r12 = "Registered app receiver"
            b3.W r5 = r5.f8427n
            r5.a(r12)
            if (r1 == 0) goto L_0x044c
            b3.V0 r1 = r8.f8751u
            b3.C0389s0.i(r1)
            b3.V0 r1 = r8.f8751u
            b3.G r5 = b3.H.f8102C
            java.lang.Object r5 = r5.a(r7)
            java.lang.Long r5 = (java.lang.Long) r5
            long r12 = r5.longValue()
            r1.q(r12)
        L_0x044c:
            b3.E0 r1 = r24.t()
            java.lang.String r5 = "google_analytics_default_allow_ad_storage"
            b3.B0 r5 = r9.B(r5, r11)
            java.lang.String r12 = "google_analytics_default_allow_analytics_storage"
            b3.B0 r12 = r9.B(r12, r11)
            b3.B0 r13 = b3.B0.UNINITIALIZED
            b3.D0 r14 = b3.D0.ANALYTICS_STORAGE
            java.lang.Class<b3.D0> r15 = b3.D0.class
            b3.R0 r11 = r8.f8743m
            if (r5 != r13) goto L_0x046e
            if (r12 == r13) goto L_0x0469
            goto L_0x046e
        L_0x0469:
            r26 = r4
            r25 = r6
            goto L_0x049b
        L_0x046e:
            android.content.SharedPreferences r7 = r24.q()
            r25 = r6
            java.lang.String r6 = "consent_source"
            r26 = r4
            r4 = 100
            int r4 = r7.getInt(r6, r4)
            r6 = -10
            boolean r4 = b3.E0.l(r6, r4)
            if (r4 == 0) goto L_0x049b
            java.util.EnumMap r4 = new java.util.EnumMap
            r4.<init>(r15)
            b3.D0 r7 = b3.D0.AD_STORAGE
            r4.put(r7, r5)
            r4.put(r14, r12)
            b3.E0 r5 = new b3.E0
            r5.<init>(r4, r6)
            r4 = r5
        L_0x0499:
            r5 = 0
            goto L_0x04ce
        L_0x049b:
            b3.P r4 = r8.q()
            java.lang.String r4 = r4.t()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x04cc
            int r4 = r1.f8073b
            if (r4 == 0) goto L_0x04bc
            r5 = 30
            if (r4 == r5) goto L_0x04bc
            r5 = 10
            if (r4 == r5) goto L_0x04bc
            r5 = 40
            if (r4 != r5) goto L_0x04ba
            goto L_0x04bc
        L_0x04ba:
            r4 = 0
            goto L_0x0499
        L_0x04bc:
            b3.C0389s0.k(r11)
            b3.E0 r4 = new b3.E0
            r5 = -10
            r4.<init>(r5)
            r5 = 0
            r11.H(r4, r5)
        L_0x04ca:
            r4 = 0
            goto L_0x04ce
        L_0x04cc:
            r5 = 0
            goto L_0x04ca
        L_0x04ce:
            if (r4 == 0) goto L_0x04d8
            b3.C0389s0.k(r11)
            r1 = 1
            r11.H(r4, r1)
            r1 = r4
        L_0x04d8:
            b3.C0389s0.k(r11)
            r11.q(r1)
            r24.m()
            android.content.SharedPreferences r1 = r24.q()
            java.lang.String r4 = "dma_consent_settings"
            r6 = 0
            java.lang.String r1 = r1.getString(r4, r6)
            b3.q r1 = b3.C0383q.b(r1)
            int r1 = r1.f8706a
            java.lang.String r4 = "google_analytics_default_allow_ad_personalization_signals"
            r6 = 1
            b3.B0 r4 = r9.B(r4, r6)
            b3.W r7 = r0.f8428o
            if (r4 == r13) goto L_0x0505
            b3.C0389s0.l(r0)
            java.lang.String r12 = "Default ad personalization consent from Manifest"
            r7.b(r4, r12)
        L_0x0505:
            java.lang.String r4 = "google_analytics_default_allow_ad_user_data"
            b3.B0 r4 = r9.B(r4, r6)
            if (r4 == r13) goto L_0x052d
            r6 = -10
            boolean r12 = b3.E0.l(r6, r1)
            if (r12 == 0) goto L_0x052d
            b3.C0389s0.k(r11)
            java.util.EnumMap r1 = new java.util.EnumMap
            r1.<init>(r15)
            b3.D0 r12 = b3.D0.AD_USER_DATA
            r1.put(r12, r4)
            b3.q r4 = new b3.q
            r12 = 0
            r4.<init>((java.util.EnumMap) r1, (int) r6, (java.lang.Boolean) r12, (java.lang.String) r12)
            r1 = 1
            r11.G(r4, r1)
            goto L_0x0594
        L_0x052d:
            b3.P r4 = r8.q()
            java.lang.String r4 = r4.t()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0551
            if (r1 == 0) goto L_0x0541
            r4 = 30
            if (r1 != r4) goto L_0x0551
        L_0x0541:
            b3.C0389s0.k(r11)
            b3.q r1 = new b3.q
            r4 = 0
            r6 = -10
            r1.<init>((java.lang.Boolean) r4, (int) r6, (java.lang.Boolean) r4, (java.lang.String) r4)
            r4 = 1
            r11.G(r1, r4)
            goto L_0x0594
        L_0x0551:
            b3.P r4 = r8.q()
            java.lang.String r4 = r4.t()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x0594
            r4 = r23
            com.google.android.gms.internal.measurement.U r4 = r4.f8208d
            if (r4 == 0) goto L_0x0594
            android.os.Bundle r4 = r4.f13349d
            if (r4 == 0) goto L_0x0594
            r6 = 30
            boolean r1 = b3.E0.l(r6, r1)
            if (r1 == 0) goto L_0x0594
            b3.q r1 = b3.C0383q.c(r6, r4)
            java.util.EnumMap r4 = r1.f8710e
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
        L_0x057f:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0594
            java.lang.Object r6 = r4.next()
            b3.B0 r6 = (b3.B0) r6
            if (r6 == r13) goto L_0x057f
            b3.C0389s0.k(r11)
            r4 = 1
            r11.G(r1, r4)
        L_0x0594:
            java.lang.String r1 = "google_analytics_tcf_data_enabled"
            java.lang.Boolean r1 = r9.y(r1)
            java.lang.Object r4 = r11.f2148b
            b3.s0 r4 = (b3.C0389s0) r4
            if (r1 == 0) goto L_0x05aa
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x05a7
            goto L_0x05aa
        L_0x05a7:
            r1 = r24
            goto L_0x05ec
        L_0x05aa:
            b3.C0389s0.l(r0)
            java.lang.String r1 = "TCF client enabled."
            r3.a(r1)
            b3.C0389s0.k(r11)
            r11.m()
            b3.Y r1 = r4.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r3 = "Register tcfPrefChangeListener."
            b3.W r1 = r1.f8427n
            r1.a(r3)
            b3.Q0 r1 = r11.f8345v
            if (r1 != 0) goto L_0x05d7
            b3.J0 r1 = new b3.J0
            r3 = 2
            r1.<init>(r11, r4, r3)
            r11.f8346w = r1
            b3.Q0 r1 = new b3.Q0
            r1.<init>(r11)
            r11.f8345v = r1
        L_0x05d7:
            b3.h0 r1 = r4.f8736e
            b3.C0389s0.j(r1)
            android.content.SharedPreferences r1 = r1.r()
            b3.Q0 r3 = r11.f8345v
            r1.registerOnSharedPreferenceChangeListener(r3)
            b3.C0389s0.k(r11)
            r11.s()
            goto L_0x05a7
        L_0x05ec:
            b3.g0 r3 = r1.f8587g
            long r12 = r3.a()
            long r5 = r8.f8731D
            r15 = 0
            int r17 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r17 != 0) goto L_0x0609
            b3.C0389s0.l(r0)
            java.lang.Long r12 = java.lang.Long.valueOf(r5)
            java.lang.String r13 = "Persisting first open"
            r7.b(r12, r13)
            r3.b(r5)
        L_0x0609:
            b3.C0389s0.k(r11)
            b3.r0 r12 = r11.f8342s
            boolean r13 = r12.d()
            if (r13 == 0) goto L_0x0627
            boolean r13 = r12.b()
            if (r13 == 0) goto L_0x0627
            b3.s0 r12 = r12.f8716a
            b3.h0 r12 = r12.f8736e
            b3.C0389s0.j(r12)
            E1.c r12 = r12.x
            r13 = 0
            r12.s(r13)
        L_0x0627:
            boolean r12 = r8.h()
            if (r12 != 0) goto L_0x068d
            boolean r3 = r8.b()
            if (r3 == 0) goto L_0x0689
            java.lang.String r3 = "android.permission.INTERNET"
            boolean r3 = r2.K(r3)
            if (r3 != 0) goto L_0x0643
            b3.C0389s0.l(r0)
            java.lang.String r3 = "App is missing INTERNET permission"
            r10.a(r3)
        L_0x0643:
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r3 = r2.K(r3)
            if (r3 != 0) goto L_0x0653
            b3.C0389s0.l(r0)
            java.lang.String r3 = "App is missing ACCESS_NETWORK_STATE permission"
            r10.a(r3)
        L_0x0653:
            android.content.Context r3 = r8.f8732a
            L1.d r5 = O2.b.a(r3)
            boolean r5 = r5.c()
            if (r5 != 0) goto L_0x0681
            boolean r5 = r9.p()
            if (r5 != 0) goto L_0x0681
            boolean r5 = b3.P1.d0(r3)
            if (r5 != 0) goto L_0x0673
            b3.C0389s0.l(r0)
            java.lang.String r5 = "AppMeasurementReceiver not registered/enabled"
            r10.a(r5)
        L_0x0673:
            boolean r3 = b3.P1.F(r3)
            if (r3 != 0) goto L_0x0681
            b3.C0389s0.l(r0)
            java.lang.String r3 = "AppMeasurementService not registered/enabled"
            r10.a(r3)
        L_0x0681:
            b3.C0389s0.l(r0)
            java.lang.String r3 = "Uploading is not possible. App measurement disabled"
            r10.a(r3)
        L_0x0689:
            r16 = r4
            goto L_0x07e7
        L_0x068d:
            b3.P r10 = r8.q()
            java.lang.String r10 = r10.t()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            E1.c r12 = r1.f8588h
            if (r10 != 0) goto L_0x074c
            b3.P r10 = r8.q()
            java.lang.String r10 = r10.t()
            r1.m()
            android.content.SharedPreferences r13 = r1.q()
            java.lang.String r15 = "gmp_app_id"
            r16 = r4
            r4 = 0
            java.lang.String r13 = r13.getString(r15, r4)
            boolean r4 = android.text.TextUtils.isEmpty(r10)
            boolean r17 = android.text.TextUtils.isEmpty(r13)
            if (r4 != 0) goto L_0x0732
            if (r17 != 0) goto L_0x0732
            I2.D.g(r10)
            boolean r4 = r10.equals(r13)
            if (r4 != 0) goto L_0x0732
            b3.C0389s0.l(r0)
            java.lang.String r4 = "Rechecking which service to use due to a GMP App Id change"
            r10 = r26
            r10.a(r4)
            r1.m()
            r1.m()
            android.content.SharedPreferences r4 = r1.q()
            java.lang.String r10 = "measurement_enabled"
            boolean r4 = r4.contains(r10)
            if (r4 == 0) goto L_0x06f4
            android.content.SharedPreferences r4 = r1.q()
            r13 = 1
            boolean r4 = r4.getBoolean(r10, r13)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L_0x06f5
        L_0x06f4:
            r4 = 0
        L_0x06f5:
            android.content.SharedPreferences r13 = r1.q()
            android.content.SharedPreferences$Editor r13 = r13.edit()
            r13.clear()
            r13.apply()
            if (r4 == 0) goto L_0x071a
            r1.m()
            android.content.SharedPreferences r13 = r1.q()
            android.content.SharedPreferences$Editor r13 = r13.edit()
            boolean r4 = r4.booleanValue()
            r13.putBoolean(r10, r4)
            r13.apply()
        L_0x071a:
            b3.S r4 = r8.n()
            r4.q()
            b3.n1 r4 = r8.f8748r
            r4.u()
            b3.n1 r4 = r8.f8748r
            r4.s()
            r3.b(r5)
            r3 = 0
            r12.s(r3)
        L_0x0732:
            b3.P r3 = r8.q()
            java.lang.String r3 = r3.t()
            r1.m()
            android.content.SharedPreferences r4 = r1.q()
            android.content.SharedPreferences$Editor r4 = r4.edit()
            r4.putString(r15, r3)
            r4.apply()
            goto L_0x074e
        L_0x074c:
            r16 = r4
        L_0x074e:
            b3.E0 r3 = r1.t()
            boolean r3 = r3.i(r14)
            if (r3 != 0) goto L_0x075c
            r3 = 0
            r12.s(r3)
        L_0x075c:
            b3.C0389s0.k(r11)
            java.lang.String r3 = r12.r()
            java.util.concurrent.atomic.AtomicReference r4 = r11.f8332h
            r4.set(r3)
            r3 = r25
            android.content.Context r3 = r3.f8732a     // Catch:{ ClassNotFoundException -> 0x0776 }
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0776 }
            java.lang.String r4 = "com.google.firebase.remoteconfig.FirebaseRemoteConfig"
            r3.loadClass(r4)     // Catch:{ ClassNotFoundException -> 0x0776 }
            goto L_0x0791
        L_0x0776:
            E1.c r3 = r1.f8602w
            java.lang.String r4 = r3.r()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0791
            b3.C0389s0.l(r0)
            java.lang.String r4 = "Remote config removed with active feature rollouts"
            b3.W r5 = r0.j
            r5.a(r4)
            r4 = 0
            r3.s(r4)
        L_0x0791:
            b3.P r3 = r8.q()
            java.lang.String r3 = r3.t()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x07e7
            boolean r3 = r8.b()
            android.content.SharedPreferences r4 = r1.f8584d
            if (r4 != 0) goto L_0x07a9
            r4 = 0
            goto L_0x07af
        L_0x07a9:
            java.lang.String r5 = "deferred_analytics_collection"
            boolean r4 = r4.contains(r5)
        L_0x07af:
            if (r4 != 0) goto L_0x07bc
            boolean r4 = r9.z()
            if (r4 != 0) goto L_0x07bc
            r4 = r3 ^ 1
            r1.v(r4)
        L_0x07bc:
            if (r3 == 0) goto L_0x07c4
            b3.C0389s0.k(r11)
            r11.y()
        L_0x07c4:
            b3.v1 r3 = r8.f8739h
            b3.C0389s0.k(r3)
            y1.d r3 = r3.f8791f
            r3.H()
            b3.n1 r3 = r8.o()
            java.util.concurrent.atomic.AtomicReference r4 = new java.util.concurrent.atomic.AtomicReference
            r4.<init>()
            r3.q(r4)
            b3.n1 r3 = r8.o()
            I4.w r4 = r1.f8604z
            android.os.Bundle r4 = r4.y()
            r3.r(r4)
        L_0x07e7:
            com.google.android.gms.internal.measurement.M3.a()
            b3.G r3 = b3.H.f8132R0
            r4 = 0
            boolean r3 = r9.w(r4, r3)
            if (r3 == 0) goto L_0x0859
            r2.m()
            long r2 = r2.I()
            r5 = 1
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 != 0) goto L_0x0803
            r21 = 1
            goto L_0x0805
        L_0x0803:
            r21 = 0
        L_0x0805:
            if (r21 == 0) goto L_0x0859
            b3.G r2 = b3.H.f8203y0
            java.lang.Object r2 = r2.a(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            long r2 = (long) r2
            r4 = 5000(0x1388, float:7.006E-42)
            int r4 = android.support.v4.media.session.h.i(r4)
            r5 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r5
            long r4 = (long) r4
            long r2 = r2 + r4
            M2.a r4 = r8.f8741k
            r4.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r4
            r4 = 500(0x1f4, double:2.47E-321)
            long r2 = java.lang.Math.max(r4, r2)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0840
            b3.C0389s0.l(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.String r4 = "Waiting to fetch trigger URIs until some time after boot. Delay in millis"
            r7.b(r0, r4)
        L_0x0840:
            b3.C0389s0.k(r11)
            r11.m()
            b3.J0 r0 = r11.f8336m
            if (r0 != 0) goto L_0x0854
            b3.J0 r0 = new b3.J0
            r4 = 0
            r5 = r16
            r0.<init>(r11, r5, r4)
            r11.f8336m = r0
        L_0x0854:
            b3.J0 r0 = r11.f8336m
            r0.b(r2)
        L_0x0859:
            b3.f0 r0 = r1.f8595p
            r1 = 1
            r0.b(r1)
            return
        L_0x0860:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r22
            r0.<init>(r1)
            throw r0
        L_0x0868:
            r1 = r3
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L_0x086f:
            r1 = r3
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L_0x0876:
            r1 = r3
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.a.c():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: android.os.Bundle} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v6, types: [I2.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v10 */
    /* JADX WARNING: type inference failed for: r4v34 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0217 A[SYNTHETIC, Splitter:B:63:0x0217] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r22 = this;
            r1 = r22
            r0 = 3
            r2 = 0
            r4 = 0
            r5 = 4
            r6 = 2
            r7 = 0
            r8 = 1
            int r9 = r1.f5569a
            switch(r9) {
                case 0: goto L_0x06e2;
                case 1: goto L_0x06a6;
                case 2: goto L_0x06a2;
                case 3: goto L_0x0694;
                case 4: goto L_0x053d;
                case 5: goto L_0x04e1;
                case 6: goto L_0x04ce;
                case 7: goto L_0x043c;
                case 8: goto L_0x0438;
                case 9: goto L_0x0405;
                case 10: goto L_0x03fc;
                case 11: goto L_0x03f0;
                case 12: goto L_0x03ab;
                case 13: goto L_0x0391;
                case 14: goto L_0x0361;
                case 15: goto L_0x034d;
                case 16: goto L_0x033b;
                case 17: goto L_0x0331;
                case 18: goto L_0x02fd;
                case 19: goto L_0x02d5;
                case 20: goto L_0x0269;
                case 21: goto L_0x0265;
                case 22: goto L_0x022a;
                case 23: goto L_0x01a8;
                case 24: goto L_0x019c;
                case 25: goto L_0x0104;
                case 26: goto L_0x00e0;
                case 27: goto L_0x008d;
                case 28: goto L_0x0066;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.Object r0 = r1.f5571c
            r2 = r0
            b3.n1 r2 = (b3.C0376n1) r2
            b3.K r3 = r2.f8662e
            java.lang.Object r0 = r2.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            if (r3 != 0) goto L_0x0029
            b3.Y r0 = r0.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r2 = "Failed to send current screen to service"
            b3.W r0 = r0.f8421g
            r0.a(r2)
            goto L_0x0065
        L_0x0029:
            java.lang.Object r4 = r1.f5570b     // Catch:{ RemoteException -> 0x003d }
            b3.Y0 r4 = (b3.Y0) r4     // Catch:{ RemoteException -> 0x003d }
            if (r4 != 0) goto L_0x003f
            android.content.Context r0 = r0.f8732a     // Catch:{ RemoteException -> 0x003d }
            java.lang.String r8 = r0.getPackageName()     // Catch:{ RemoteException -> 0x003d }
            r5 = 0
            r4 = 0
            r7 = 0
            r3.l(r4, r5, r7, r8)     // Catch:{ RemoteException -> 0x003d }
            goto L_0x0051
        L_0x003d:
            r0 = move-exception
            goto L_0x0055
        L_0x003f:
            long r5 = r4.f8431c     // Catch:{ RemoteException -> 0x003d }
            java.lang.String r7 = r4.f8429a     // Catch:{ RemoteException -> 0x003d }
            java.lang.String r8 = r4.f8430b     // Catch:{ RemoteException -> 0x003d }
            android.content.Context r0 = r0.f8732a     // Catch:{ RemoteException -> 0x003d }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ RemoteException -> 0x003d }
            r4 = r7
            r7 = r8
            r8 = r0
            r3.l(r4, r5, r7, r8)     // Catch:{ RemoteException -> 0x003d }
        L_0x0051:
            r2.z()     // Catch:{ RemoteException -> 0x003d }
            goto L_0x0065
        L_0x0055:
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r2 = r2.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Failed to send current screen to the service"
            b3.W r2 = r2.f8421g
            r2.b(r0, r3)
        L_0x0065:
            return
        L_0x0066:
            java.lang.Object r0 = r1.f5570b
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P r2 = r0.q()
            java.lang.String r3 = r2.f8313r
            java.lang.Object r4 = r1.f5571c
            java.lang.String r4 = (java.lang.String) r4
            if (r3 == 0) goto L_0x0081
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0081
            r7 = 1
        L_0x0081:
            r2.f8313r = r4
            if (r7 == 0) goto L_0x008c
            b3.P r0 = r0.q()
            r0.r()
        L_0x008c:
            return
        L_0x008d:
            java.lang.Object r0 = r1.f5570b
            b3.R0 r0 = (b3.R0) r0
            r0.m()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 >= r3) goto L_0x009b
            goto L_0x00df
        L_0x009b:
            java.lang.Object r2 = r0.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.h0 r2 = r2.f8736e
            b3.C0389s0.j(r2)
            android.util.SparseArray r2 = r2.s()
            java.lang.Object r3 = r1.f5571c
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x00b0:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00dc
            java.lang.Object r4 = r3.next()
            b3.z1 r4 = (b3.z1) r4
            int r5 = r4.f8841c
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x00d4
            java.lang.Object r5 = r2.get(r5)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            long r7 = r4.f8840b
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 >= 0) goto L_0x00b0
        L_0x00d4:
            java.util.PriorityQueue r5 = r0.J()
            r5.add(r4)
            goto L_0x00b0
        L_0x00dc:
            r0.K()
        L_0x00df:
            return
        L_0x00e0:
            java.lang.Object r0 = r1.f5571c
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            b3.s0 r0 = r0.f13758g
            b3.R0 r0 = r0.f8743m
            b3.C0389s0.k(r0)
            java.lang.Object r2 = r1.f5570b
            V2.n r2 = (V2.n) r2
            r0.m()
            r0.n()
            V2.n r3 = r0.f8329e
            if (r2 == r3) goto L_0x0101
            if (r3 != 0) goto L_0x00fc
            r7 = 1
        L_0x00fc:
            java.lang.String r3 = "EventInterceptor already set."
            I2.D.i(r3, r7)
        L_0x0101:
            r0.f8329e = r2
            return
        L_0x0104:
            java.lang.Object r0 = r1.f5571c
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r2 = r0.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.h0 r3 = r2.f8736e
            b3.C0389s0.j(r3)
            r3.m()
            r3.m()
            android.content.SharedPreferences r5 = r3.q()
            java.lang.String r6 = "dma_consent_settings"
            java.lang.String r4 = r5.getString(r6, r4)
            b3.q r4 = b3.C0383q.b(r4)
            java.lang.Object r5 = r1.f5570b
            b3.q r5 = (b3.C0383q) r5
            int r4 = r4.f8706a
            int r9 = r5.f8706a
            boolean r4 = b3.E0.l(r9, r4)
            b3.Y r2 = r2.f8737f
            if (r4 == 0) goto L_0x018d
            android.content.SharedPreferences r3 = r3.q()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r4 = r5.f8707b
            r3.putString(r6, r4)
            r3.apply()
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Setting DMA consent(FE)"
            b3.W r2 = r2.f8428o
            r2.b(r5, r3)
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.n1 r2 = r0.o()
            boolean r2 = r2.w()
            if (r2 == 0) goto L_0x0170
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            b3.l1 r2 = new b3.l1
            r2.<init>(r0, r8)
            r0.A(r2)
            goto L_0x019b
        L_0x0170:
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            boolean r2 = r0.v()
            if (r2 == 0) goto L_0x019b
            b3.R1 r2 = r0.C(r7)
            b3.h1 r3 = new b3.h1
            r3.<init>(r0, r2)
            r0.A(r3)
            goto L_0x019b
        L_0x018d:
            b3.C0389s0.l(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.String r3 = "Lower precedence consent source ignored, proposed source"
            b3.W r2 = r2.f8426m
            r2.b(r0, r3)
        L_0x019b:
            return
        L_0x019c:
            java.lang.Object r0 = r1.f5571c
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r2 = r1.f5570b
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r0.C(r2, r8)
            return
        L_0x01a8:
            java.lang.Object r0 = r1.f5571c
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r5 = r0.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            b3.v1 r5 = r5.f8739h
            b3.C0389s0.k(r5)
            java.lang.Object r5 = r5.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            b3.h0 r6 = r5.f8736e
            b3.C0389s0.j(r6)
            b3.E0 r6 = r6.t()
            b3.D0 r7 = b3.D0.ANALYTICS_STORAGE
            boolean r6 = r6.i(r7)
            if (r6 != 0) goto L_0x01d8
            b3.Y r2 = r5.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Analytics storage consent denied; will not get session id"
            b3.W r2 = r2.f8425l
            r2.a(r3)
        L_0x01d6:
            r2 = r4
            goto L_0x01ff
        L_0x01d8:
            b3.h0 r6 = r5.f8736e
            b3.C0389s0.j(r6)
            M2.a r5 = r5.f8741k
            r5.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            boolean r5 = r6.w(r7)
            if (r5 != 0) goto L_0x01d6
            b3.g0 r5 = r6.f8597r
            long r6 = r5.a()
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x01f7
            goto L_0x01d6
        L_0x01f7:
            long r2 = r5.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x01ff:
            java.lang.Object r0 = r0.f2148b
            r3 = r0
            b3.s0 r3 = (b3.C0389s0) r3
            java.lang.Object r0 = r1.f5570b
            com.google.android.gms.internal.measurement.L r0 = (com.google.android.gms.internal.measurement.L) r0
            if (r2 == 0) goto L_0x0217
            b3.P1 r3 = r3.f8740i
            b3.C0389s0.j(r3)
            long r4 = r2.longValue()
            r3.W(r0, r4)
            goto L_0x0229
        L_0x0217:
            r0.p(r4)     // Catch:{ RemoteException -> 0x021b }
            goto L_0x0229
        L_0x021b:
            r0 = move-exception
            r2 = r0
            b3.Y r0 = r3.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r3 = "getSessionId failed with exception"
            b3.W r0 = r0.f8421g
            r0.b(r2, r3)
        L_0x0229:
            return
        L_0x022a:
            java.lang.Object r0 = r1.f5571c
            b3.y0 r0 = (b3.C0402y0) r0
            b3.K1 r2 = r0.f8814g
            r2.A()
            java.lang.Object r2 = r1.f5570b
            b3.e r2 = (b3.C0347e) r2
            b3.M1 r3 = r2.f8540c
            java.lang.Object r3 = r3.a()
            b3.K1 r0 = r0.f8814g
            if (r3 != 0) goto L_0x0253
            r0.getClass()
            java.lang.String r3 = r2.f8538a
            I2.D.g(r3)
            b3.R1 r3 = r0.O(r3)
            if (r3 == 0) goto L_0x0264
            r0.Y(r2, r3)
            goto L_0x0264
        L_0x0253:
            r0.getClass()
            java.lang.String r3 = r2.f8538a
            I2.D.g(r3)
            b3.R1 r3 = r0.O(r3)
            if (r3 == 0) goto L_0x0264
            r0.X(r2, r3)
        L_0x0264:
            return
        L_0x0265:
            r22.c()
            return
        L_0x0269:
            java.lang.Object r0 = r1.f5571c
            D1.b r0 = (D1.b) r0
            java.lang.Object r2 = r0.f607c
            b3.i0 r2 = (b3.C0360i0) r2
            b3.s0 r2 = r2.f8610b
            b3.p0 r3 = r2.f8738g
            b3.C0389s0.l(r3)
            r3.m()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = "package_name"
            java.lang.Object r0 = r0.f606b
            java.lang.String r0 = (java.lang.String) r0
            r3.putString(r4, r0)
            java.lang.Object r0 = r1.f5570b
            com.google.android.gms.internal.measurement.B r0 = (com.google.android.gms.internal.measurement.B) r0
            com.google.android.gms.internal.measurement.z r0 = (com.google.android.gms.internal.measurement.C0641z) r0     // Catch:{ Exception -> 0x02b4 }
            android.os.Parcel r4 = r0.g()     // Catch:{ Exception -> 0x02b4 }
            com.google.android.gms.internal.measurement.C0636y.b(r4, r3)     // Catch:{ Exception -> 0x02b4 }
            android.os.Parcel r0 = r0.e(r4, r8)     // Catch:{ Exception -> 0x02b4 }
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR     // Catch:{ Exception -> 0x02b4 }
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0636y.a(r0, r3)     // Catch:{ Exception -> 0x02b4 }
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch:{ Exception -> 0x02b4 }
            r0.recycle()     // Catch:{ Exception -> 0x02b4 }
            if (r3 != 0) goto L_0x02c5
            b3.Y r0 = r2.f8737f     // Catch:{ Exception -> 0x02b4 }
            b3.C0389s0.l(r0)     // Catch:{ Exception -> 0x02b4 }
            b3.W r0 = r0.f8421g     // Catch:{ Exception -> 0x02b4 }
            java.lang.String r3 = "Install Referrer Service returned a null response"
            r0.a(r3)     // Catch:{ Exception -> 0x02b4 }
            goto L_0x02c5
        L_0x02b4:
            r0 = move-exception
            b3.Y r3 = r2.f8737f
            b3.C0389s0.l(r3)
            java.lang.String r0 = r0.getMessage()
            b3.W r3 = r3.f8421g
            java.lang.String r4 = "Exception occurred while retrieving the Install Referrer"
            r3.b(r0, r4)
        L_0x02c5:
            b3.p0 r0 = r2.f8738g
            b3.C0389s0.l(r0)
            r0.m()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected call on client side"
            r0.<init>(r2)
            throw r0
        L_0x02d5:
            java.lang.Object r0 = r1.f5570b
            b3.A0 r0 = (b3.A0) r0
            r0.g()
            boolean r4 = F3.e.s()
            if (r4 == 0) goto L_0x02ea
            b3.p0 r0 = r0.c()
            r0.v(r1)
            goto L_0x02fc
        L_0x02ea:
            java.lang.Object r0 = r1.f5571c
            b3.p r0 = (b3.C0380p) r0
            long r4 = r0.f8690c
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x02f5
            r7 = 1
        L_0x02f5:
            r0.f8690c = r2
            if (r7 == 0) goto L_0x02fc
            r0.a()
        L_0x02fc:
            return
        L_0x02fd:
            Q1.x r0 = Q1.x.a()
            r0.getClass()
            d2.m.a()
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f4741d
            r0.set(r8)
            java.lang.Object r0 = r1.f5571c
            W1.d r0 = (W1.d) r0
            W1.e r0 = r0.f6160b
            r0.f6162b = r8
            java.lang.Object r0 = r1.f5571c
            W1.d r0 = (W1.d) r0
            android.view.View r0 = r0.f6159a
            java.lang.Object r2 = r1.f5570b
            W1.d r2 = (W1.d) r2
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnDrawListener(r2)
            java.lang.Object r0 = r1.f5571c
            W1.d r0 = (W1.d) r0
            W1.e r0 = r0.f6160b
            java.util.Set r0 = r0.f6161a
            r0.clear()
            return
        L_0x0331:
            java.lang.Object r0 = r1.f5570b
            S.g r0 = (S.g) r0
            java.lang.Object r2 = r1.f5571c
            r0.a(r2)
            return
        L_0x033b:
            java.lang.Object r0 = r1.f5570b
            K4.c r0 = (K4.c) r0
            java.lang.Object r0 = r0.f3545b
            L.b r0 = (L.b) r0
            if (r0 == 0) goto L_0x034c
            java.lang.Object r2 = r1.f5571c
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2
            r0.i(r2)
        L_0x034c:
            return
        L_0x034d:
            java.lang.Object r0 = r1.f5570b
            R8.t r0 = (R8.C0183t) r0
            L7.d r0 = c1.K.p(r0)
            java.lang.Object r2 = r1.f5571c
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            H7.h r2 = com.bumptech.glide.c.f(r2)
            r0.h(r2)
            return
        L_0x0361:
            java.lang.Object r0 = r1.f5571c
            M1.b r0 = (M1.b) r0
            boolean r2 = r0.f3906d
            if (r2 == 0) goto L_0x037d
            android.os.StrictMode$ThreadPolicy$Builder r2 = new android.os.StrictMode$ThreadPolicy$Builder
            r2.<init>()
            android.os.StrictMode$ThreadPolicy$Builder r2 = r2.detectNetwork()
            android.os.StrictMode$ThreadPolicy$Builder r2 = r2.penaltyDeath()
            android.os.StrictMode$ThreadPolicy r2 = r2.build()
            android.os.StrictMode.setThreadPolicy(r2)
        L_0x037d:
            java.lang.Object r2 = r1.f5570b     // Catch:{ all -> 0x0385 }
            java.lang.Runnable r2 = (java.lang.Runnable) r2     // Catch:{ all -> 0x0385 }
            r2.run()     // Catch:{ all -> 0x0385 }
            goto L_0x0390
        L_0x0385:
            M1.c r0 = r0.f3905c
            r0.getClass()
            java.lang.String r0 = "GlideExecutor"
            r2 = 6
            android.util.Log.isLoggable(r0, r2)
        L_0x0390:
            return
        L_0x0391:
            java.lang.Object r0 = r1.f5570b
            K5.h r0 = (K5.h) r0
            L8.i r0 = r0.C()
            if (r0 == 0) goto L_0x03a3
            java.lang.Object r2 = r1.f5571c
            L8.d r2 = (L8.d) r2
            r2.c(r0)
            return
        L_0x03a3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "No pending post available"
            r0.<init>(r2)
            throw r0
        L_0x03ab:
            java.lang.reflect.Method r2 = I.C0037f.f2092d     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            java.lang.Object r3 = r1.f5571c
            java.lang.Object r4 = r1.f5570b
            if (r2 == 0) goto L_0x03c5
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            r0[r7] = r3     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            r0[r8] = r3     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            java.lang.String r3 = "AppCompat recreation"
            r0[r6] = r3     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            r2.invoke(r4, r0)     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            goto L_0x03ef
        L_0x03c3:
            r0 = move-exception
            goto L_0x03d3
        L_0x03c5:
            java.lang.reflect.Method r0 = I.C0037f.f2093e     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            r2[r7] = r3     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            r2[r8] = r3     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            r0.invoke(r4, r2)     // Catch:{ RuntimeException -> 0x03c3, all -> 0x03ef }
            goto L_0x03ef
        L_0x03d3:
            java.lang.Class r2 = r0.getClass()
            java.lang.Class<java.lang.RuntimeException> r3 = java.lang.RuntimeException.class
            if (r2 != r3) goto L_0x03ef
            java.lang.String r2 = r0.getMessage()
            if (r2 == 0) goto L_0x03ef
            java.lang.String r2 = r0.getMessage()
            java.lang.String r3 = "Unable to stop"
            boolean r2 = r2.startsWith(r3)
            if (r2 != 0) goto L_0x03ee
            goto L_0x03ef
        L_0x03ee:
            throw r0
        L_0x03ef:
            return
        L_0x03f0:
            java.lang.Object r0 = r1.f5570b
            android.app.Application r0 = (android.app.Application) r0
            java.lang.Object r2 = r1.f5571c
            I.e r2 = (I.C0036e) r2
            r0.unregisterActivityLifecycleCallbacks(r2)
            return
        L_0x03fc:
            java.lang.Object r0 = r1.f5570b
            I.e r0 = (I.C0036e) r0
            java.lang.Object r2 = r1.f5571c
            r0.f2083a = r2
            return
        L_0x0405:
            java.lang.Object r2 = r1.f5571c
            E4.b r2 = (E4.b) r2
            int r3 = r2.f1009b
            java.lang.Object r7 = r1.f5570b
            H2.l r7 = (H2.l) r7
            if (r3 <= 0) goto L_0x0420
            java.lang.Object r3 = r2.f1011d
            android.os.Bundle r3 = (android.os.Bundle) r3
            if (r3 == 0) goto L_0x041d
            java.lang.String r4 = "ConnectionlessLifecycleHelper"
            android.os.Bundle r4 = r3.getBundle(r4)
        L_0x041d:
            r7.b(r4)
        L_0x0420:
            int r3 = r2.f1009b
            if (r3 < r6) goto L_0x0429
            r7.f1925b = r8
            r7.d()
        L_0x0429:
            int r3 = r2.f1009b
            if (r3 < r0) goto L_0x0430
            r7.d()
        L_0x0430:
            int r0 = r2.f1009b
            if (r0 < r5) goto L_0x0437
            r7.c()
        L_0x0437:
            return
        L_0x0438:
            r22.b()
            return
        L_0x043c:
            java.lang.Object r0 = r1.f5570b
            d3.f r0 = (d3.f) r0
            F2.b r2 = r0.f15685b
            int r3 = r2.f1132b
            if (r3 != 0) goto L_0x0447
            r7 = 1
        L_0x0447:
            java.lang.Object r3 = r1.f5571c
            H2.y r3 = (H2.y) r3
            if (r7 == 0) goto L_0x04c3
            I2.w r0 = r0.f15686c
            I2.D.g(r0)
            F2.b r2 = r0.f2563c
            int r6 = r2.f1132b
            if (r6 != 0) goto L_0x04a4
            H2.q r2 = r3.f1976n
            android.os.IBinder r0 = r0.f2562b
            if (r0 != 0) goto L_0x045f
            goto L_0x0475
        L_0x045f:
            int r4 = I2.C0069a.f2474h
            java.lang.String r4 = "com.google.android.gms.common.internal.IAccountAccessor"
            android.os.IInterface r6 = r0.queryLocalInterface(r4)
            boolean r7 = r6 instanceof I2.C0079k
            if (r7 == 0) goto L_0x046f
            I2.k r6 = (I2.C0079k) r6
        L_0x046d:
            r4 = r6
            goto L_0x0475
        L_0x046f:
            I2.Q r6 = new I2.Q
            r6.<init>(r0, r4, r8)
            goto L_0x046d
        L_0x0475:
            r2.getClass()
            if (r4 == 0) goto L_0x048f
            java.util.Set r0 = r3.f1973k
            if (r0 != 0) goto L_0x047f
            goto L_0x048f
        L_0x047f:
            r2.f1951d = r4
            r2.f1952e = r0
            boolean r5 = r2.f1948a
            if (r5 == 0) goto L_0x04c8
            java.lang.Object r2 = r2.f1949b
            G2.c r2 = (G2.c) r2
            r2.e(r4, r0)
            goto L_0x04c8
        L_0x048f:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            java.lang.String r4 = "GoogleApiManager"
            java.lang.String r6 = "Received null response from onSignInSuccess"
            android.util.Log.wtf(r4, r6, r0)
            F2.b r0 = new F2.b
            r0.<init>(r5)
            r2.c(r0)
            goto L_0x04c8
        L_0x04a4:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            java.lang.Exception r4 = new java.lang.Exception
            r4.<init>()
            java.lang.String r5 = "Sign-in succeeded with resolve account failure: "
            java.lang.String r0 = r5.concat(r0)
            java.lang.String r5 = "SignInCoordinator"
            android.util.Log.wtf(r5, r0, r4)
            H2.q r0 = r3.f1976n
            r0.c(r2)
            d3.a r0 = r3.f1975m
            r0.k()
            goto L_0x04cd
        L_0x04c3:
            H2.q r0 = r3.f1976n
            r0.c(r2)
        L_0x04c8:
            d3.a r0 = r3.f1975m
            r0.k()
        L_0x04cd:
            return
        L_0x04ce:
            java.lang.Object r0 = r1.f5570b
            H2.i r0 = (H2.i) r0
            java.lang.Object r2 = r1.f5571c
            H2.h r2 = (H2.h) r2
            java.lang.Object r0 = r0.f1921a
            Y2.b r0 = (Y2.b) r0
            if (r0 != 0) goto L_0x04dd
            goto L_0x04e0
        L_0x04dd:
            r2.c(r0)
        L_0x04e0:
            return
        L_0x04e1:
            java.lang.Object r0 = r1.f5571c
            H2.q r0 = (H2.q) r0
            java.lang.Object r2 = r0.f1953f
            H2.e r2 = (H2.e) r2
            java.util.concurrent.ConcurrentHashMap r2 = r2.j
            java.lang.Object r3 = r0.f1950c
            H2.b r3 = (H2.C0029b) r3
            java.lang.Object r2 = r2.get(r3)
            H2.o r2 = (H2.o) r2
            if (r2 != 0) goto L_0x04f8
            goto L_0x053c
        L_0x04f8:
            java.lang.Object r3 = r1.f5570b
            F2.b r3 = (F2.b) r3
            int r5 = r3.f1132b
            if (r5 != 0) goto L_0x0501
            r7 = 1
        L_0x0501:
            if (r7 == 0) goto L_0x0539
            r0.f1948a = r8
            java.lang.Object r3 = r0.f1949b
            G2.c r3 = (G2.c) r3
            boolean r5 = r3.m()
            if (r5 == 0) goto L_0x0521
            boolean r2 = r0.f1948a
            if (r2 == 0) goto L_0x053c
            java.lang.Object r2 = r0.f1951d
            I2.k r2 = (I2.C0079k) r2
            if (r2 == 0) goto L_0x053c
            java.lang.Object r0 = r0.f1952e
            java.util.Set r0 = (java.util.Set) r0
            r3.e(r2, r0)
            goto L_0x053c
        L_0x0521:
            java.util.Set r0 = r3.c()     // Catch:{ SecurityException -> 0x0529 }
            r3.e(r4, r0)     // Catch:{ SecurityException -> 0x0529 }
            goto L_0x053c
        L_0x0529:
            java.lang.String r0 = "Failed to get service from broker."
            r3.d(r0)
            F2.b r0 = new F2.b
            r3 = 10
            r0.<init>(r3)
            r2.o(r0, r4)
            goto L_0x053c
        L_0x0539:
            r2.o(r3, r4)
        L_0x053c:
            return
        L_0x053d:
            java.lang.Object r0 = r1.f5571c
            H0.d r0 = (H0.C0006d) r0
            java.lang.Object r2 = r0.f1636e
            H0.f r2 = (H0.C0008f) r2
            int r3 = r2.f1657g
            int r4 = r0.f1633b
            if (r3 != r4) goto L_0x0693
            java.lang.Object r0 = r0.f1635d
            java.util.List r0 = (java.util.List) r0
            r2.f1655e = r0
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r2.f1656f = r0
            java.lang.Object r0 = r1.f5570b
            H0.q r0 = (H0.C0019q) r0
            L8.h r3 = r2.f1651a
            H0.g r4 = new H0.g
            r4.<init>(r3)
            java.util.ArrayDeque r3 = new java.util.ArrayDeque
            r3.<init>()
            java.util.ArrayList r9 = r0.f1760a
            int r10 = r9.size()
            int r10 = r10 - r8
            int r11 = r0.f1764e
            int r12 = r0.f1765f
            r13 = r12
            r12 = r11
        L_0x0574:
            if (r10 < 0) goto L_0x068d
            java.lang.Object r14 = r9.get(r10)
            H0.p r14 = (H0.C0018p) r14
            int r15 = r14.f1755a
            int r6 = r14.f1757c
            int r15 = r15 + r6
            int r8 = r14.f1756b
            int r7 = r8 + r6
        L_0x0585:
            int[] r5 = r0.f1761b
            r18 = r8
            y1.d r8 = r0.f1763d
            if (r12 <= r15) goto L_0x05f8
            int r12 = r12 + -1
            r5 = r5[r12]
            r19 = r5 & 12
            if (r19 == 0) goto L_0x05c7
            r19 = r9
            r17 = 4
            int r9 = r5 >> 4
            r20 = r13
            r21 = r15
            r13 = 0
            H0.r r15 = H0.C0019q.a(r3, r9, r13)
            if (r15 == 0) goto L_0x05ba
            int r13 = r15.f1770b
            int r13 = r11 - r13
            r15 = 1
            int r13 = r13 - r15
            r4.c(r12, r13)
            r5 = r5 & 4
            if (r5 == 0) goto L_0x05ef
            r8.x(r12, r9)
            r4.b(r13, r15)
            goto L_0x05ef
        L_0x05ba:
            r15 = 1
            H0.r r5 = new H0.r
            int r8 = r11 - r12
            int r8 = r8 - r15
            r5.<init>(r12, r8, r15)
            r3.add(r5)
            goto L_0x05ef
        L_0x05c7:
            r19 = r9
            r20 = r13
            r21 = r15
            r15 = 1
            int r5 = r4.f1659b
            r8 = 2
            if (r5 != r8) goto L_0x05e3
            int r5 = r4.f1660c
            if (r5 < r12) goto L_0x05e3
            int r8 = r12 + 1
            if (r5 > r8) goto L_0x05e3
            int r5 = r4.f1661d
            int r5 = r5 + r15
            r4.f1661d = r5
            r4.f1660c = r12
            goto L_0x05ed
        L_0x05e3:
            r4.a()
            r4.f1660c = r12
            r4.f1661d = r15
            r5 = 2
            r4.f1659b = r5
        L_0x05ed:
            int r11 = r11 + -1
        L_0x05ef:
            r8 = r18
            r9 = r19
            r13 = r20
            r15 = r21
            goto L_0x0585
        L_0x05f8:
            r19 = r9
            r20 = r13
        L_0x05fc:
            if (r13 <= r7) goto L_0x0663
            int r13 = r13 + -1
            int[] r9 = r0.f1762c
            r9 = r9[r13]
            r15 = r9 & 12
            if (r15 == 0) goto L_0x0636
            r20 = r0
            r15 = 4
            int r0 = r9 >> 4
            r16 = r7
            r15 = 1
            H0.r r7 = H0.C0019q.a(r3, r0, r15)
            if (r7 != 0) goto L_0x0623
            H0.r r0 = new H0.r
            int r7 = r11 - r12
            r9 = 0
            r0.<init>(r13, r7, r9)
            r3.add(r0)
            r7 = 4
            goto L_0x065e
        L_0x0623:
            int r7 = r7.f1770b
            int r7 = r11 - r7
            int r7 = r7 - r15
            r4.c(r7, r12)
            r7 = 4
            r9 = r9 & r7
            if (r9 == 0) goto L_0x065e
            r8.x(r0, r13)
            r4.b(r12, r15)
            goto L_0x065e
        L_0x0636:
            r20 = r0
            r16 = r7
            r7 = 4
            r15 = 1
            int r0 = r4.f1659b
            if (r0 != r15) goto L_0x0654
            int r0 = r4.f1660c
            if (r12 < r0) goto L_0x0654
            int r9 = r4.f1661d
            int r7 = r0 + r9
            if (r12 > r7) goto L_0x0654
            int r9 = r9 + r15
            r4.f1661d = r9
            int r0 = java.lang.Math.min(r12, r0)
            r4.f1660c = r0
            goto L_0x065d
        L_0x0654:
            r4.a()
            r4.f1660c = r12
            r4.f1661d = r15
            r4.f1659b = r15
        L_0x065d:
            int r11 = r11 + r15
        L_0x065e:
            r7 = r16
            r0 = r20
            goto L_0x05fc
        L_0x0663:
            r20 = r0
            r15 = 1
            int r12 = r14.f1755a
            r7 = r12
            r9 = r18
            r0 = 0
        L_0x066c:
            if (r0 >= r6) goto L_0x067f
            r13 = r5[r7]
            r13 = r13 & 15
            r14 = 2
            if (r13 != r14) goto L_0x067b
            r8.x(r7, r9)
            r4.b(r7, r15)
        L_0x067b:
            int r7 = r7 + r15
            int r9 = r9 + r15
            int r0 = r0 + r15
            goto L_0x066c
        L_0x067f:
            int r10 = r10 + -1
            r13 = r18
            r9 = r19
            r0 = r20
            r5 = 4
            r6 = 2
            r7 = 0
            r8 = 1
            goto L_0x0574
        L_0x068d:
            r4.a()
            r2.a()
        L_0x0693:
            return
        L_0x0694:
            java.lang.Object r0 = r1.f5570b
            io.fotoapparat.view.CameraView r0 = (io.fotoapparat.view.CameraView) r0
            java.lang.Object r2 = r1.f5571c
            s7.i r2 = (s7.C1731i) r2
            r0.f17956b = r2
            r0.requestLayout()
            return
        L_0x06a2:
            r22.a()
            return
        L_0x06a6:
            java.lang.Object r0 = r1.f5570b
            r2 = r0
            E2.n r2 = (E2.n) r2
            java.lang.Object r0 = r1.f5571c
            android.os.IBinder r0 = (android.os.IBinder) r0
            monitor-enter(r2)
            if (r0 != 0) goto L_0x06bb
            java.lang.String r0 = "Null service connection"
            r2.a(r0)     // Catch:{ all -> 0x06b9 }
            monitor-exit(r2)     // Catch:{ all -> 0x06b9 }
            goto L_0x06df
        L_0x06b9:
            r0 = move-exception
            goto L_0x06e0
        L_0x06bb:
            io.sentry.internal.debugmeta.c r3 = new io.sentry.internal.debugmeta.c     // Catch:{ RemoteException -> 0x06d6 }
            r3.<init>((android.os.IBinder) r0)     // Catch:{ RemoteException -> 0x06d6 }
            r2.f975c = r3     // Catch:{ RemoteException -> 0x06d6 }
            r0 = 2
            r2.f973a = r0     // Catch:{ all -> 0x06b9 }
            E2.q r0 = r2.f978f     // Catch:{ all -> 0x06b9 }
            java.lang.Object r0 = r0.f987c     // Catch:{ all -> 0x06b9 }
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0     // Catch:{ all -> 0x06b9 }
            E2.l r3 = new E2.l     // Catch:{ all -> 0x06b9 }
            r4 = 0
            r3.<init>(r2, r4)     // Catch:{ all -> 0x06b9 }
            r0.execute(r3)     // Catch:{ all -> 0x06b9 }
            monitor-exit(r2)     // Catch:{ all -> 0x06b9 }
            goto L_0x06df
        L_0x06d6:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x06b9 }
            r2.a(r0)     // Catch:{ all -> 0x06b9 }
            monitor-exit(r2)     // Catch:{ all -> 0x06b9 }
        L_0x06df:
            return
        L_0x06e0:
            monitor-exit(r2)     // Catch:{ all -> 0x06b9 }
            throw r0
        L_0x06e2:
            java.lang.Object r0 = r1.f5571c
            r2 = r0
            V2.n r2 = (V2.n) r2
            java.lang.Object r0 = r1.f5570b
            U3.b r0 = (U3.b) r0
            com.bumptech.glide.d.n(r0)     // Catch:{ ExecutionException -> 0x071f, RuntimeException -> 0x071a, Error -> 0x0718 }
            java.lang.Object r0 = r2.f5931c
            b3.R0 r0 = (b3.R0) r0
            r0.m()
            r2.J()
            r3 = 0
            r0.j = r3
            r3 = 1
            r0.f8334k = r3
            java.lang.Object r3 = r0.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            b3.Y r3 = r3.f8737f
            b3.C0389s0.l(r3)
            java.lang.Object r2 = r2.f5930b
            b3.z1 r2 = (b3.z1) r2
            b3.W r3 = r3.f8427n
            java.lang.String r4 = "Successfully registered trigger URI"
            java.lang.String r2 = r2.f8839a
            r3.b(r2, r4)
            r0.K()
            goto L_0x0728
        L_0x0718:
            r0 = move-exception
            goto L_0x071b
        L_0x071a:
            r0 = move-exception
        L_0x071b:
            r2.s(r0)
            goto L_0x0728
        L_0x071f:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r0 = r3.getCause()
            r2.s(r0)
        L_0x0728:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.a.run():void");
    }

    public String toString() {
        switch (this.f5569a) {
            case 0:
                C.c cVar = new C.c(a.class.getSimpleName());
                h hVar = new h(25, false);
                ((h) cVar.f465d).f3556c = hVar;
                cVar.f465d = hVar;
                hVar.f3555b = (V2.n) this.f5571c;
                return cVar.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, int i6) {
        this.f5569a = i6;
        this.f5570b = obj;
        this.f5571c = obj2;
    }

    public a(D1.b bVar, com.google.android.gms.internal.measurement.B b9, D1.b bVar2) {
        this.f5569a = 20;
        this.f5570b = b9;
        this.f5571c = bVar;
    }

    public a(C0380p pVar, A0 a02) {
        this.f5569a = 19;
        this.f5570b = a02;
        Objects.requireNonNull(pVar);
        this.f5571c = pVar;
    }

    public a(C0389s0 s0Var, H0 h02) {
        this.f5569a = 21;
        this.f5570b = h02;
        Objects.requireNonNull(s0Var);
        this.f5571c = s0Var;
    }

    public a(C0402y0 y0Var, C0347e eVar) {
        this.f5569a = 22;
        this.f5570b = eVar;
        Objects.requireNonNull(y0Var);
        this.f5571c = y0Var;
    }

    public a(R0 r02, C0383q qVar) {
        this.f5569a = 25;
        this.f5570b = qVar;
        Objects.requireNonNull(r02);
        this.f5571c = r02;
    }

    public a(R0 r02, L l5) {
        this.f5569a = 23;
        this.f5570b = l5;
        Objects.requireNonNull(r02);
        this.f5571c = r02;
    }

    public a(R0 r02, Boolean bool) {
        this.f5569a = 24;
        this.f5570b = bool;
        Objects.requireNonNull(r02);
        this.f5571c = r02;
    }

    public a(C0376n1 n1Var, Y0 y02) {
        this.f5569a = 29;
        this.f5570b = y02;
        Objects.requireNonNull(n1Var);
        this.f5571c = n1Var;
    }

    public a(AppMeasurementDynamiteService appMeasurementDynamiteService, V2.n nVar) {
        this.f5569a = 26;
        this.f5570b = nVar;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f5571c = appMeasurementDynamiteService;
    }

    public a(d dVar) {
        this.f5569a = 13;
        this.f5571c = dVar;
        this.f5570b = new h(10, false);
    }
}
