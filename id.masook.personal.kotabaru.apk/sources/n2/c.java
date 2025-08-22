package n2;

import android.content.Context;
import android.net.ConnectivityManager;
import g6.C1006w;
import java.net.MalformedURLException;
import java.net.URL;
import o2.C;
import o2.C1485A;
import o2.C1486B;
import o2.C1487a;
import o2.C1488b;
import o2.C1489c;
import o2.C1490d;
import o2.C1491e;
import o2.C1492f;
import o2.C1493g;
import o2.C1494h;
import o2.C1495i;
import o2.C1496j;
import o2.D;
import o2.E;
import o2.F;
import o2.I;
import o2.k;
import o2.l;
import o2.m;
import o2.n;
import o2.o;
import o2.p;
import o2.q;
import o2.r;
import o2.s;
import o2.t;
import o2.v;
import o2.w;
import o2.y;
import q2.C1611h;
import w4.d;
import y2.C1869a;

public final class c implements C1611h {

    /* renamed from: a  reason: collision with root package name */
    public final C1006w f20795a;

    /* renamed from: b  reason: collision with root package name */
    public final ConnectivityManager f20796b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f20797c;

    /* renamed from: d  reason: collision with root package name */
    public final URL f20798d = b(C1440a.f20786c);

    /* renamed from: e  reason: collision with root package name */
    public final C1869a f20799e;

    /* renamed from: f  reason: collision with root package name */
    public final C1869a f20800f;

    /* renamed from: g  reason: collision with root package name */
    public final int f20801g;

    public c(Context context, C1869a aVar, C1869a aVar2) {
        d dVar = new d();
        C1489c cVar = C1489c.f21186a;
        dVar.a(w.class, cVar);
        dVar.a(m.class, cVar);
        C1496j jVar = C1496j.f21210a;
        dVar.a(F.class, jVar);
        dVar.a(t.class, jVar);
        C1490d dVar2 = C1490d.f21188a;
        dVar.a(y.class, dVar2);
        dVar.a(n.class, dVar2);
        C1488b bVar = C1488b.f21174a;
        dVar.a(C1487a.class, bVar);
        dVar.a(l.class, bVar);
        C1495i iVar = C1495i.f21201a;
        dVar.a(E.class, iVar);
        dVar.a(s.class, iVar);
        C1491e eVar = C1491e.f21191a;
        dVar.a(C1485A.class, eVar);
        dVar.a(o.class, eVar);
        C1494h hVar = C1494h.f21199a;
        dVar.a(D.class, hVar);
        dVar.a(r.class, hVar);
        C1493g gVar = C1493g.f21197a;
        dVar.a(C.class, gVar);
        dVar.a(q.class, gVar);
        k kVar = k.f21218a;
        dVar.a(I.class, kVar);
        dVar.a(v.class, kVar);
        C1492f fVar = C1492f.f21194a;
        dVar.a(C1486B.class, fVar);
        dVar.a(p.class, fVar);
        dVar.f23919d = true;
        this.f20795a = new C1006w((Object) dVar);
        this.f20797c = context;
        this.f20796b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f20799e = aVar2;
        this.f20800f = aVar;
        this.f20801g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e9) {
            throw new IllegalArgumentException(A1.c.j("Invalid url: ", str), e9);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00a7, code lost:
        if (((o2.G) o2.G.f21168a.get(r0)) != null) goto L_0x00a9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p2.h a(p2.h r7) {
        /*
            r6 = this;
            android.net.ConnectivityManager r0 = r6.f20796b
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            g6.a r7 = r7.c()
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r2 = r7.f16521i
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r3 = "Property \"autoMetadata\" has not been set"
            if (r2 == 0) goto L_0x0123
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "sdk-version"
            r2.put(r4, r1)
            java.lang.String r1 = "model"
            java.lang.String r2 = android.os.Build.MODEL
            r7.a(r1, r2)
            java.lang.String r1 = "hardware"
            java.lang.String r2 = android.os.Build.HARDWARE
            r7.a(r1, r2)
            java.lang.String r1 = "device"
            java.lang.String r2 = android.os.Build.DEVICE
            r7.a(r1, r2)
            java.lang.String r1 = "product"
            java.lang.String r2 = android.os.Build.PRODUCT
            r7.a(r1, r2)
            java.lang.String r1 = "os-uild"
            java.lang.String r2 = android.os.Build.ID
            r7.a(r1, r2)
            java.lang.String r1 = "manufacturer"
            java.lang.String r2 = android.os.Build.MANUFACTURER
            r7.a(r1, r2)
            java.lang.String r1 = "fingerprint"
            java.lang.String r2 = android.os.Build.FINGERPRINT
            r7.a(r1, r2)
            java.util.Calendar.getInstance()
            java.util.TimeZone r1 = java.util.TimeZone.getDefault()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            long r4 = r2.getTimeInMillis()
            int r1 = r1.getOffset(r4)
            int r1 = r1 / 1000
            long r1 = (long) r1
            java.lang.Object r4 = r7.f16521i
            java.util.HashMap r4 = (java.util.HashMap) r4
            if (r4 == 0) goto L_0x011d
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "tz-offset"
            r4.put(r2, r1)
            r1 = -1
            if (r0 != 0) goto L_0x007a
            android.util.SparseArray r2 = o2.H.f21170a
            r2 = -1
            goto L_0x007e
        L_0x007a:
            int r2 = r0.getType()
        L_0x007e:
            java.lang.Object r4 = r7.f16521i
            java.util.HashMap r4 = (java.util.HashMap) r4
            if (r4 == 0) goto L_0x0117
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "net-type"
            r4.put(r5, r2)
            r2 = 0
            if (r0 != 0) goto L_0x0094
            android.util.SparseArray r0 = o2.G.f21168a
        L_0x0092:
            r0 = 0
            goto L_0x00a9
        L_0x0094:
            int r0 = r0.getSubtype()
            if (r0 != r1) goto L_0x009f
            android.util.SparseArray r0 = o2.G.f21168a
            r0 = 100
            goto L_0x00a9
        L_0x009f:
            android.util.SparseArray r4 = o2.G.f21168a
            java.lang.Object r4 = r4.get(r0)
            o2.G r4 = (o2.G) r4
            if (r4 == 0) goto L_0x0092
        L_0x00a9:
            java.lang.Object r4 = r7.f16521i
            java.util.HashMap r4 = (java.util.HashMap) r4
            if (r4 == 0) goto L_0x0111
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "mobile-subtype"
            r4.put(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getCountry()
            java.lang.String r3 = "country"
            r7.a(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getLanguage()
            java.lang.String r3 = "locale"
            r7.a(r3, r0)
            android.content.Context r0 = r6.f20797c
            java.lang.String r3 = "phone"
            java.lang.Object r3 = r0.getSystemService(r3)
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3
            java.lang.String r3 = r3.getSimOperator()
            if (r3 == 0) goto L_0x00e3
            goto L_0x00e5
        L_0x00e3:
            java.lang.String r3 = ""
        L_0x00e5:
            java.lang.String r4 = "mcc_mnc"
            r7.a(r4, r3)
            android.content.pm.PackageManager r3 = r0.getPackageManager()     // Catch:{ NameNotFoundException -> 0x00f9 }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x00f9 }
            android.content.pm.PackageInfo r0 = r3.getPackageInfo(r0, r2)     // Catch:{ NameNotFoundException -> 0x00f9 }
            int r1 = r0.versionCode     // Catch:{ NameNotFoundException -> 0x00f9 }
            goto L_0x0103
        L_0x00f9:
            java.lang.String r0 = "CctTransportBackend"
            java.lang.String r0 = v7.C1806a.h(r0)
            r2 = 6
            android.util.Log.isLoggable(r0, r2)
        L_0x0103:
            java.lang.String r0 = java.lang.Integer.toString(r1)
            java.lang.String r1 = "application_build"
            r7.a(r1, r0)
            p2.h r7 = r7.b()
            return r7
        L_0x0111:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        L_0x0117:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        L_0x011d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        L_0x0123:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.c.a(p2.h):p2.h");
    }
}
