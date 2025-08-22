package h4;

import D8.a;
import L8.h;
import V2.n;
import V3.g;
import android.content.Context;
import d4.C0845a;
import e4.C0870b;
import i4.C1120d;
import n4.C1444b;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16990a;

    /* renamed from: b  reason: collision with root package name */
    public final a f16991b;

    /* renamed from: c  reason: collision with root package name */
    public final n f16992c = new n(24);

    /* renamed from: d  reason: collision with root package name */
    public final long f16993d = System.currentTimeMillis();

    /* renamed from: e  reason: collision with root package name */
    public n f16994e;

    /* renamed from: f  reason: collision with root package name */
    public n f16995f;

    /* renamed from: g  reason: collision with root package name */
    public m f16996g;

    /* renamed from: h  reason: collision with root package name */
    public final y f16997h;

    /* renamed from: i  reason: collision with root package name */
    public final C1444b f16998i;
    public final C0845a j;

    /* renamed from: k  reason: collision with root package name */
    public final C0845a f16999k;

    /* renamed from: l  reason: collision with root package name */
    public final j f17000l;

    /* renamed from: m  reason: collision with root package name */
    public final C0870b f17001m;

    /* renamed from: n  reason: collision with root package name */
    public final h f17002n;

    /* renamed from: o  reason: collision with root package name */
    public final C1120d f17003o;

    public r(g gVar, y yVar, C0870b bVar, a aVar, C0845a aVar2, C0845a aVar3, C1444b bVar2, j jVar, h hVar, C1120d dVar) {
        this.f16991b = aVar;
        gVar.a();
        this.f16990a = gVar.f5977a;
        this.f16997h = yVar;
        this.f17001m = bVar;
        this.j = aVar2;
        this.f16999k = aVar3;
        this.f16998i = bVar2;
        this.f17000l = jVar;
        this.f17002n = hVar;
        this.f17003o = dVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0093, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00a1, code lost:
        i4.C1120d.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r0 = r5.f16994e;
        r0 = (n4.C1444b) r0.f5931c;
        r0.getClass();
        new java.io.File((java.io.File) r0.f20837c, (java.lang.String) r0.f5930b).delete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00be, code lost:
        i4.C1120d.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r6 = r5.f16994e;
        r6 = (n4.C1444b) r6.f5931c;
        r6.getClass();
        r1 = new java.io.File((java.io.File) r6.f20837c, (java.lang.String) r6.f5930b);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0093 A[ExcHandler: all (r6v6 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:5:0x0028] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(g6.C1000p r6) {
        /*
            r5 = this;
            i4.C1120d.a()
            i4.C1120d.a()
            V2.n r0 = r5.f16994e
            r0.getClass()
            java.lang.Object r1 = r0.f5930b     // Catch:{ IOException -> 0x0022 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ IOException -> 0x0022 }
            java.lang.Object r0 = r0.f5931c     // Catch:{ IOException -> 0x0022 }
            n4.b r0 = (n4.C1444b) r0     // Catch:{ IOException -> 0x0022 }
            r0.getClass()     // Catch:{ IOException -> 0x0022 }
            java.io.File r2 = new java.io.File     // Catch:{ IOException -> 0x0022 }
            java.lang.Object r0 = r0.f20837c     // Catch:{ IOException -> 0x0022 }
            java.io.File r0 = (java.io.File) r0     // Catch:{ IOException -> 0x0022 }
            r2.<init>(r0, r1)     // Catch:{ IOException -> 0x0022 }
            r2.createNewFile()     // Catch:{ IOException -> 0x0022 }
        L_0x0022:
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r0, r1)
            d4.a r2 = r5.j     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            h4.p r3 = new h4.p     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r3.<init>(r5)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r2.d(r3)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            h4.m r2 = r5.f16996g     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r2.e()     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            p4.a r2 = r6.b()     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            J1.j r2 = r2.f22191b     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            boolean r2 = r2.f2999a     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            if (r2 == 0) goto L_0x0095
            h4.m r2 = r5.f16996g     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r2.getClass()     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            i4.C1120d.a()     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            h4.t r3 = r2.f16976n     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r4 = 1
            if (r3 == 0) goto L_0x0058
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.f17015e     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            boolean r3 = r3.get()     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            if (r3 == 0) goto L_0x0058
            r3 = 1
            goto L_0x0059
        L_0x0058:
            r3 = 0
        L_0x0059:
            if (r3 == 0) goto L_0x005c
            goto L_0x0065
        L_0x005c:
            android.util.Log.isLoggable(r0, r1)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r2.b(r4, r6, r4)     // Catch:{ Exception -> 0x0065, all -> 0x0093 }
            android.util.Log.isLoggable(r0, r1)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
        L_0x0065:
            h4.m r0 = r5.f16996g     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            java.lang.Object r6 = r6.f16688i     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            java.util.concurrent.atomic.AtomicReference r6 = (java.util.concurrent.atomic.AtomicReference) r6     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            java.lang.Object r6 = r6.get()     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            f3.j r6 = (f3.C0933j) r6     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            f3.p r6 = r6.f16151a     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            r0.f(r6)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            i4.C1120d.a()
            V2.n r6 = r5.f16994e     // Catch:{ Exception -> 0x00d8 }
            java.lang.Object r0 = r6.f5930b     // Catch:{ Exception -> 0x00d8 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x00d8 }
            java.lang.Object r6 = r6.f5931c     // Catch:{ Exception -> 0x00d8 }
            n4.b r6 = (n4.C1444b) r6     // Catch:{ Exception -> 0x00d8 }
            r6.getClass()     // Catch:{ Exception -> 0x00d8 }
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x00d8 }
            java.lang.Object r6 = r6.f20837c     // Catch:{ Exception -> 0x00d8 }
            java.io.File r6 = (java.io.File) r6     // Catch:{ Exception -> 0x00d8 }
            r1.<init>(r6, r0)     // Catch:{ Exception -> 0x00d8 }
        L_0x008f:
            r1.delete()     // Catch:{ Exception -> 0x00d8 }
            goto L_0x00d8
        L_0x0093:
            r6 = move-exception
            goto L_0x00a1
        L_0x0095:
            r6 = 3
            android.util.Log.isLoggable(r0, r6)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            java.lang.String r0 = "Collection of crash reports disabled in Crashlytics settings."
            r6.<init>(r0)     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
            throw r6     // Catch:{ Exception -> 0x00be, all -> 0x0093 }
        L_0x00a1:
            i4.C1120d.a()
            V2.n r0 = r5.f16994e     // Catch:{ Exception -> 0x00bd }
            java.lang.Object r1 = r0.f5930b     // Catch:{ Exception -> 0x00bd }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x00bd }
            java.lang.Object r0 = r0.f5931c     // Catch:{ Exception -> 0x00bd }
            n4.b r0 = (n4.C1444b) r0     // Catch:{ Exception -> 0x00bd }
            r0.getClass()     // Catch:{ Exception -> 0x00bd }
            java.io.File r2 = new java.io.File     // Catch:{ Exception -> 0x00bd }
            java.lang.Object r0 = r0.f20837c     // Catch:{ Exception -> 0x00bd }
            java.io.File r0 = (java.io.File) r0     // Catch:{ Exception -> 0x00bd }
            r2.<init>(r0, r1)     // Catch:{ Exception -> 0x00bd }
            r2.delete()     // Catch:{ Exception -> 0x00bd }
        L_0x00bd:
            throw r6
        L_0x00be:
            i4.C1120d.a()
            V2.n r6 = r5.f16994e     // Catch:{ Exception -> 0x00d8 }
            java.lang.Object r0 = r6.f5930b     // Catch:{ Exception -> 0x00d8 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x00d8 }
            java.lang.Object r6 = r6.f5931c     // Catch:{ Exception -> 0x00d8 }
            n4.b r6 = (n4.C1444b) r6     // Catch:{ Exception -> 0x00d8 }
            r6.getClass()     // Catch:{ Exception -> 0x00d8 }
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x00d8 }
            java.lang.Object r6 = r6.f20837c     // Catch:{ Exception -> 0x00d8 }
            java.io.File r6 = (java.io.File) r6     // Catch:{ Exception -> 0x00d8 }
            r1.<init>(r6, r0)     // Catch:{ Exception -> 0x00d8 }
            goto L_0x008f
        L_0x00d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.r.a(g6.p):void");
    }
}
