package com.facetec.sdk;

import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.ao;
import com.facetec.sdk.bn;
import com.facetec.sdk.of;
import com.facetec.sdk.ps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: com.facetec.sdk.n  reason: case insensitive filesystem */
class C0491n {

    /* renamed from: a  reason: collision with root package name */
    private static /* synthetic */ boolean f11979a = true;

    /* renamed from: b  reason: collision with root package name */
    private static of f11980b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f11981c;

    /* renamed from: d  reason: collision with root package name */
    private final Semaphore f11982d = new Semaphore(1);

    public C0491n(Context context) {
        this.f11981c = context.getApplicationContext();
    }

    private static synchronized of e() {
        of ofVar;
        synchronized (C0491n.class) {
            try {
                if (f11980b == null) {
                    of.a aVar = new of.a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    aVar.f12221u = or.c("timeout", timeUnit);
                    aVar.f12200A = or.c("timeout", timeUnit);
                    aVar.f12225z = or.c("timeout", timeUnit);
                    f11980b = aVar.d();
                }
                ofVar = f11980b;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return ofVar;
    }

    public final synchronized void d(C0497q.e eVar, String str, String str2, boolean z9, boolean z10) {
        try {
            if (bh.c()) {
                ba.d();
                C0501s sVar = z9 ? C0501s.ID_SCAN_ONLY : C0501s.ID_SCAN_MATCH;
                ArrayList<String> a3 = a(eVar, false);
                if (eVar != C0497q.e.USER_WAS_SUCCESSFUL) {
                    Iterator<String> it = a3.iterator();
                    while (it.hasNext()) {
                        cp.I(it.next());
                    }
                }
                if (C0497q.e()) {
                    C0497q.a(this.f11981c, eVar);
                    this.f11982d.acquire();
                    db.e(new r1(this, eVar, a3, sVar, str, str2, z10));
                }
            }
        } catch (InterruptedException e9) {
            C0493o.d(e9);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    private static ArrayList<String> a(C0497q.e eVar, boolean z9) {
        boolean m4 = cp.m();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(as.f9811d);
        cm cmVar = cm.ZOOM_FAR;
        if (z9) {
            cmVar = cp.i();
        }
        if (cmVar == cm.PROCESSING_COMPLETE_SUCCESS) {
            arrayList.add(as.f9812e);
        } else if (cmVar == cm.PROCESSING_COMPLETE_RETRY) {
            arrayList.add(as.f9810c);
        } else if (eVar == C0497q.e.USER_CANCELLED) {
            arrayList.add(as.f9809b);
            arrayList.add(C0497q.f12654c);
        } else if (eVar == C0497q.e.SESSION_CONTEXT_SWITCH) {
            arrayList.add(as.f9815h);
            arrayList.add(C0497q.f12654c);
        } else if (eVar == C0497q.e.PRE_SESSION_PHASE_1_TIMEOUT) {
            arrayList.add(as.f9824r);
            arrayList.add(C0497q.f12654c);
        } else if (eVar == C0497q.e.PRE_SESSION_PHASE_2_TIMEOUT) {
            arrayList.add(as.f9826t);
            arrayList.add(C0497q.f12654c);
        } else if (eVar == C0497q.e.SESSION_TIMEOUT) {
            arrayList.add(as.j);
            arrayList.add(C0497q.f12654c);
        } else if (eVar == C0497q.e.USER_WAS_SUCCESSFUL) {
            arrayList.add(as.f9812e);
        } else {
            arrayList.add(as.f9810c);
        }
        if (m4) {
            arrayList.add(as.f9813f);
        } else {
            arrayList.add(as.f9816i);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x008a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(java.lang.String r4, com.facetec.sdk.C0497q.e r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x0029 }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r3)
            return
        L_0x0009:
            com.facetec.sdk.ba.d()     // Catch:{ all -> 0x0029 }
            r0 = 1
            java.util.ArrayList r0 = a(r5, r0)     // Catch:{ all -> 0x0029 }
            com.facetec.sdk.q$e r1 = com.facetec.sdk.C0497q.e.USER_WAS_SUCCESSFUL     // Catch:{ all -> 0x0029 }
            if (r5 == r1) goto L_0x002b
            java.util.Iterator r1 = r0.iterator()     // Catch:{ all -> 0x0029 }
        L_0x0019:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0029 }
            if (r2 == 0) goto L_0x002b
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0029 }
            com.facetec.sdk.cp.I(r2)     // Catch:{ all -> 0x0029 }
            goto L_0x0019
        L_0x0029:
            r4 = move-exception
            goto L_0x008b
        L_0x002b:
            boolean r1 = com.facetec.sdk.C0497q.e()     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x0033
            monitor-exit(r3)
            return
        L_0x0033:
            android.content.Context r1 = r3.f11981c     // Catch:{ all -> 0x0029 }
            com.facetec.sdk.C0497q.a((android.content.Context) r1, (com.facetec.sdk.C0497q.e) r5)     // Catch:{ all -> 0x0029 }
            java.util.concurrent.Semaphore r1 = r3.f11982d     // Catch:{ InterruptedException -> 0x0046 }
            r1.acquire()     // Catch:{ InterruptedException -> 0x0046 }
            com.facetec.sdk.q1 r1 = new com.facetec.sdk.q1     // Catch:{ InterruptedException -> 0x0046 }
            r1.<init>(r3, r5, r0, r4)     // Catch:{ InterruptedException -> 0x0046 }
            com.facetec.sdk.db.e(r1)     // Catch:{ InterruptedException -> 0x0046 }
            goto L_0x004a
        L_0x0046:
            r4 = move-exception
            com.facetec.sdk.C0493o.d(r4)     // Catch:{ all -> 0x0029 }
        L_0x004a:
            android.content.Context r4 = r3.f11981c     // Catch:{ all -> 0x0029 }
            com.facetec.sdk.ba.d()     // Catch:{ all -> 0x0029 }
            boolean r0 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x0089
            com.facetec.sdk.q$e r0 = com.facetec.sdk.C0497q.e.WAYPOINT_UPLOAD     // Catch:{ all -> 0x0029 }
            if (r5 != r0) goto L_0x005a
            goto L_0x0089
        L_0x005a:
            java.lang.Boolean r5 = com.facetec.sdk.ah.e((android.content.Context) r4)     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            boolean r5 = r5.booleanValue()     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            if (r5 == 0) goto L_0x006b
            com.facetec.sdk.al r5 = com.facetec.sdk.ah.f9637e     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            goto L_0x006f
        L_0x0067:
            r4 = move-exception
            goto L_0x007f
        L_0x0069:
            r4 = move-exception
            goto L_0x0084
        L_0x006b:
            com.facetec.sdk.al r5 = com.facetec.sdk.ah.j()     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
        L_0x006f:
            java.util.concurrent.Semaphore r0 = r3.f11982d     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            r0.acquire()     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            com.facetec.sdk.G r0 = new com.facetec.sdk.G     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            r1 = 7
            r0.<init>(r3, r4, r5, r1)     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            com.facetec.sdk.db.e(r0)     // Catch:{ InterruptedException -> 0x0069, am -> 0x0067 }
            monitor-exit(r3)
            return
        L_0x007f:
            r4.printStackTrace()     // Catch:{ all -> 0x0029 }
            monitor-exit(r3)
            return
        L_0x0084:
            com.facetec.sdk.C0493o.d(r4)     // Catch:{ all -> 0x0029 }
            monitor-exit(r3)
            return
        L_0x0089:
            monitor-exit(r3)
            return
        L_0x008b:
            monitor-exit(r3)     // Catch:{ all -> 0x0029 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0491n.b(java.lang.String, com.facetec.sdk.q$e):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x009e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(com.facetec.sdk.FaceTecSessionResult r5, java.lang.String r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x009b }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r4)
            return
        L_0x0009:
            com.facetec.sdk.ba.d()     // Catch:{ all -> 0x009b }
            com.facetec.sdk.eo r0 = new com.facetec.sdk.eo     // Catch:{ all -> 0x009b }
            r0.<init>()     // Catch:{ all -> 0x009b }
            java.lang.String r1 = "faceScan"
            java.lang.String r2 = r5.getFaceScanBase64()     // Catch:{ all -> 0x009b }
            r0.b(r1, r2)     // Catch:{ all -> 0x009b }
            java.lang.String r1 = "auditTrailImage"
            java.lang.String[] r2 = r5.getAuditTrailCompressedBase64()     // Catch:{ all -> 0x009b }
            r3 = 0
            r2 = r2[r3]     // Catch:{ all -> 0x009b }
            r0.b(r1, r2)     // Catch:{ all -> 0x009b }
            java.lang.String r1 = "lowQualityAuditTrailImage"
            java.lang.String[] r2 = r5.getLowQualityAuditTrailCompressedBase64()     // Catch:{ all -> 0x009b }
            r2 = r2[r3]     // Catch:{ all -> 0x009b }
            r0.b(r1, r2)     // Catch:{ all -> 0x009b }
            boolean r1 = com.facetec.sdk.C0497q.e()     // Catch:{ all -> 0x009b }
            if (r1 == 0) goto L_0x009d
            com.facetec.sdk.on$c r1 = new com.facetec.sdk.on$c     // Catch:{ all -> 0x009b }
            r1.<init>()     // Catch:{ all -> 0x009b }
            java.lang.String r2 = "https://api.facetec.com/api/v3.1/biometrics/liveness-3d"
            com.facetec.sdk.on$c r1 = r1.b(r2)     // Catch:{ all -> 0x009b }
            java.lang.String r2 = "Content-Type"
            java.lang.String r3 = "application/json"
            com.facetec.sdk.on$c r1 = r1.a(r2, r3)     // Catch:{ all -> 0x009b }
            java.lang.String r2 = "X-Device-Key"
            com.facetec.sdk.on$c r6 = r1.a(r2, r6)     // Catch:{ all -> 0x009b }
            java.lang.String r1 = "User-Agent"
            java.lang.String r2 = r5.getSessionId()     // Catch:{ all -> 0x009b }
            java.lang.String r2 = com.facetec.sdk.FaceTecSDK.createFaceTecAPIUserAgentString(r2)     // Catch:{ all -> 0x009b }
            com.facetec.sdk.on$c r6 = r6.a(r1, r2)     // Catch:{ all -> 0x009b }
            java.lang.String r1 = "X-User-Agent"
            java.lang.String r5 = r5.getSessionId()     // Catch:{ all -> 0x009b }
            java.lang.String r5 = com.facetec.sdk.FaceTecSDK.createFaceTecAPIUserAgentString(r5)     // Catch:{ all -> 0x009b }
            com.facetec.sdk.on$c r5 = r6.a(r1, r5)     // Catch:{ all -> 0x009b }
            java.lang.String r6 = "x-on-device-retry"
            java.lang.String r1 = "true"
            com.facetec.sdk.on$c r5 = r5.a(r6, r1)     // Catch:{ all -> 0x009b }
            java.lang.String r6 = "application/json; charset=utf-8"
            com.facetec.sdk.og r6 = com.facetec.sdk.og.a(r6)     // Catch:{ all -> 0x009b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x009b }
            com.facetec.sdk.om r6 = com.facetec.sdk.om.a(r6, r0)     // Catch:{ all -> 0x009b }
            com.facetec.sdk.on$c r5 = r5.e(r6)     // Catch:{ all -> 0x009b }
            com.facetec.sdk.on r5 = r5.a()     // Catch:{ all -> 0x009b }
            com.facetec.sdk.of r6 = e()     // Catch:{ all -> 0x009b }
            com.facetec.sdk.no r5 = r6.b(r5)     // Catch:{ all -> 0x009b }
            com.facetec.sdk.n$5 r6 = new com.facetec.sdk.n$5     // Catch:{ all -> 0x009b }
            r6.<init>()     // Catch:{ all -> 0x009b }
            r5.d(r6)     // Catch:{ all -> 0x009b }
            goto L_0x009d
        L_0x009b:
            r5 = move-exception
            goto L_0x009f
        L_0x009d:
            monitor-exit(r4)
            return
        L_0x009f:
            monitor-exit(r4)     // Catch:{ all -> 0x009b }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0491n.c(com.facetec.sdk.FaceTecSessionResult, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Context context, al alVar) {
        Process.setThreadPriority(19);
        C0497q.e(context, alVar, true, bn.c.FRONT, ch.f10491d);
        this.f11982d.release();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(C0497q.e eVar, ArrayList arrayList, C0501s sVar, String str, String str2, boolean z9) {
        if (eVar != C0497q.e.USER_CANCELLED) {
            Process.setThreadPriority(19);
        }
        int c9 = FaceTecFeedbackCustomization.c();
        int b9 = ao.AnonymousClass4.b();
        C0497q.b(c9, b9, ps.f.a(), 1571055529, new Object[]{this.f11981c, arrayList, "", sVar, str, str2, Boolean.valueOf(z9)}, FaceTecVocalGuidanceCustomization.a(), -1571055527);
        this.f11982d.release();
    }

    public final void d() {
        if (f11979a || !Thread.currentThread().equals(Looper.getMainLooper().getThread())) {
            Semaphore semaphore = this.f11982d;
            if (semaphore != null) {
                try {
                    if (semaphore.tryAcquire(5, TimeUnit.SECONDS)) {
                        this.f11982d.release();
                    }
                } catch (InterruptedException e9) {
                    e9.printStackTrace();
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(C0497q.e eVar, ArrayList arrayList, String str) {
        if (eVar != C0497q.e.USER_CANCELLED) {
            Process.setThreadPriority(19);
        }
        Object[] objArr = {this.f11981c, arrayList, "", C0501s.FACE_SCAN, str, "", Boolean.FALSE};
        C0497q.b(FaceTecFeedbackCustomization.c(), ao.AnonymousClass4.b(), ps.f.a(), 1571055529, objArr, FaceTecVocalGuidanceCustomization.a(), -1571055527);
        this.f11982d.release();
    }
}
