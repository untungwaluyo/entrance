package io.sentry.android.core;

import I2.C0075g;
import io.sentry.A;
import io.sentry.A2;
import io.sentry.C0;
import io.sentry.C1245q;
import io.sentry.F;
import io.sentry.M1;
import io.sentry.android.core.internal.util.d;
import io.sentry.android.core.performance.e;
import io.sentry.android.core.performance.f;
import io.sentry.android.core.performance.g;
import io.sentry.o2;
import io.sentry.protocol.C1238a;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.j;
import io.sentry.protocol.t;
import io.sentry.protocol.w;
import io.sentry.util.a;
import io.sentry.x2;
import io.sentry.z2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class Q implements A {

    /* renamed from: a  reason: collision with root package name */
    public final C0075g f18328a;

    /* renamed from: b  reason: collision with root package name */
    public final SentryAndroidOptions f18329b;

    /* renamed from: c  reason: collision with root package name */
    public final a f18330c = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public Q(SentryAndroidOptions sentryAndroidOptions, C0075g gVar) {
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18329b = sentryAndroidOptions;
        this.f18328a = gVar;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [io.sentry.android.core.performance.g, java.lang.Object] */
    public static void d(f fVar, io.sentry.protocol.A a3) {
        x2 h5;
        z2 z2Var;
        if (fVar.f18580a == e.COLD && (h5 = a3.f17964b.h()) != null) {
            ArrayList arrayList = a3.f19087s;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2Var = null;
                    break;
                }
                w wVar = (w) it.next();
                if (wVar.f19263f.contentEquals("app.start.cold")) {
                    z2Var = wVar.f19261d;
                    break;
                }
            }
            ? obj = new Object();
            g gVar = fVar.f18582c;
            long j = gVar.f18594b;
            long j5 = gVar.f18595c;
            long j9 = f.f18577o;
            obj.f18593a = "Process Initialization";
            obj.f18594b = j;
            obj.f18595c = j5;
            obj.f18596d = j9;
            boolean b9 = obj.b();
            t tVar = h5.f19542a;
            if (b9 && Math.abs(obj.a()) <= 10000) {
                arrayList.add(g(obj, z2Var, tVar, "process.load"));
            }
            ArrayList arrayList2 = new ArrayList(fVar.f18585f.values());
            Collections.sort(arrayList2);
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(g((g) it2.next(), z2Var, tVar, "contentprovider.load"));
                }
            }
            g gVar2 = fVar.f18584e;
            if (gVar2.f18596d != 0) {
                arrayList.add(g(gVar2, z2Var, tVar, "application.load"));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0011  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(io.sentry.protocol.A r6) {
        /*
            java.util.ArrayList r0 = r6.f19087s
            java.util.Iterator r0 = r0.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            r2 = 1
            java.lang.String r3 = "app.start.warm"
            java.lang.String r4 = "app.start.cold"
            if (r1 == 0) goto L_0x0028
            java.lang.Object r1 = r0.next()
            io.sentry.protocol.w r1 = (io.sentry.protocol.w) r1
            java.lang.String r5 = r1.f19263f
            boolean r4 = r5.contentEquals(r4)
            if (r4 != 0) goto L_0x0027
            java.lang.String r1 = r1.f19263f
            boolean r1 = r1.contentEquals(r3)
            if (r1 == 0) goto L_0x0006
        L_0x0027:
            return r2
        L_0x0028:
            io.sentry.protocol.c r6 = r6.f17964b
            io.sentry.x2 r6 = r6.h()
            if (r6 == 0) goto L_0x003f
            java.lang.String r6 = r6.f19546e
            boolean r0 = r6.equals(r4)
            if (r0 != 0) goto L_0x0040
            boolean r6 = r6.equals(r3)
            if (r6 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r2 = 0
        L_0x0040:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.Q.e(io.sentry.protocol.A):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0038 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(io.sentry.protocol.A r12) {
        /*
            java.util.ArrayList r12 = r12.f19087s
            java.util.Iterator r0 = r12.iterator()
            r1 = 0
            r2 = r1
        L_0x0008:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x002f
            java.lang.Object r3 = r0.next()
            io.sentry.protocol.w r3 = (io.sentry.protocol.w) r3
            java.lang.String r4 = r3.f19263f
            java.lang.String r5 = "ui.load.initial_display"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x0020
            r1 = r3
            goto L_0x002b
        L_0x0020:
            java.lang.String r4 = "ui.load.full_display"
            java.lang.String r5 = r3.f19263f
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x002b
            r2 = r3
        L_0x002b:
            if (r1 == 0) goto L_0x0008
            if (r2 == 0) goto L_0x0008
        L_0x002f:
            if (r1 != 0) goto L_0x0034
            if (r2 != 0) goto L_0x0034
            return
        L_0x0034:
            java.util.Iterator r12 = r12.iterator()
        L_0x0038:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x00c6
            java.lang.Object r0 = r12.next()
            io.sentry.protocol.w r0 = (io.sentry.protocol.w) r0
            if (r0 == r1) goto L_0x0038
            if (r0 != r2) goto L_0x0049
            goto L_0x0038
        L_0x0049:
            java.util.Map r3 = r0.f19267k
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0062
            java.lang.String r6 = "thread.name"
            java.lang.Object r3 = r3.get(r6)
            if (r3 == 0) goto L_0x0062
            java.lang.String r6 = "main"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r3 = 0
            goto L_0x0063
        L_0x0062:
            r3 = 1
        L_0x0063:
            java.lang.Double r6 = r0.f19258a
            if (r1 == 0) goto L_0x0085
            double r7 = r6.doubleValue()
            java.lang.Double r9 = r1.f19258a
            double r9 = r9.doubleValue()
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 < 0) goto L_0x0085
            java.lang.Double r9 = r1.f19259b
            if (r9 == 0) goto L_0x0081
            double r9 = r9.doubleValue()
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 > 0) goto L_0x0085
        L_0x0081:
            if (r3 == 0) goto L_0x0085
            r3 = 1
            goto L_0x0086
        L_0x0085:
            r3 = 0
        L_0x0086:
            if (r2 == 0) goto L_0x00a3
            double r6 = r6.doubleValue()
            java.lang.Double r8 = r2.f19258a
            double r8 = r8.doubleValue()
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x00a3
            java.lang.Double r8 = r2.f19259b
            if (r8 == 0) goto L_0x00a2
            double r8 = r8.doubleValue()
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 > 0) goto L_0x00a3
        L_0x00a2:
            r4 = 1
        L_0x00a3:
            if (r3 != 0) goto L_0x00a7
            if (r4 == 0) goto L_0x0038
        L_0x00a7:
            java.util.Map r5 = r0.f19267k
            if (r5 != 0) goto L_0x00b2
            java.util.concurrent.ConcurrentHashMap r5 = new java.util.concurrent.ConcurrentHashMap
            r5.<init>()
            r0.f19267k = r5
        L_0x00b2:
            if (r3 == 0) goto L_0x00bb
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.String r3 = "ui.contributes_to_ttid"
            r5.put(r3, r0)
        L_0x00bb:
            if (r4 == 0) goto L_0x0038
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.String r3 = "ui.contributes_to_ttfd"
            r5.put(r3, r0)
            goto L_0x0038
        L_0x00c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.Q.f(io.sentry.protocol.A):void");
    }

    public static w g(g gVar, z2 z2Var, t tVar, String str) {
        long j;
        g gVar2 = gVar;
        HashMap hashMap = new HashMap(2);
        hashMap.put("thread.id", Long.valueOf(d.f18507b));
        hashMap.put("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        hashMap.put("ui.contributes_to_ttid", bool);
        hashMap.put("ui.contributes_to_ttfd", bool);
        Double valueOf = Double.valueOf(((double) gVar2.f18594b) / 1000.0d);
        if (gVar.b()) {
            j = gVar.a() + gVar2.f18594b;
        } else {
            j = 0;
        }
        return new w(valueOf, Double.valueOf(((double) j) / 1000.0d), tVar, new z2(), z2Var, str, gVar2.f18593a, A2.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), hashMap);
    }

    public final o2 a(o2 o2Var, F f9) {
        return o2Var;
    }

    /* JADX WARNING: type inference failed for: r11v10, types: [io.sentry.protocol.a, java.lang.Object] */
    public final io.sentry.protocol.A b(io.sentry.protocol.A a3, F f9) {
        C1245q a7;
        Map map;
        String str;
        String str2;
        SentryAndroidOptions sentryAndroidOptions = this.f18329b;
        C1245q a9 = this.f18330c.a();
        try {
            if (!sentryAndroidOptions.isTracingEnabled()) {
                a9.close();
                return a3;
            }
            f d9 = f.d();
            boolean e9 = e(a3);
            HashMap hashMap = a3.f19088t;
            C1240c cVar = a3.f17964b;
            if (e9) {
                if (d9.f18590l && d9.f18581b) {
                    long a10 = d9.c(sentryAndroidOptions).a();
                    if (a10 != 0) {
                        j jVar = new j(C0.MILLISECOND.apiName(), Float.valueOf((float) a10));
                        if (d9.f18580a == e.COLD) {
                            str2 = "app_start_cold";
                        } else {
                            str2 = "app_start_warm";
                        }
                        hashMap.put(str2, jVar);
                        d(d9, a3);
                        d9.f18590l = false;
                        d9.f18585f.clear();
                        d9.f18586g.clear();
                    }
                }
                C1238a d10 = cVar.d();
                C1238a aVar = d10;
                if (d10 == null) {
                    ? obj = new Object();
                    cVar.l(obj);
                    aVar = obj;
                }
                if (d9.f18580a == e.COLD) {
                    str = "cold";
                } else {
                    str = "warm";
                }
                aVar.j = str;
            }
            f(a3);
            t tVar = a3.f17963a;
            x2 h5 = cVar.h();
            if (!(tVar == null || h5 == null || !h5.f19546e.contentEquals("ui.load"))) {
                C0075g gVar = this.f18328a;
                a7 = ((a) gVar.f2504f).a();
                if (!gVar.o()) {
                    a7.close();
                    map = null;
                } else {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) gVar.f2501c;
                    Map map2 = (Map) concurrentHashMap.get(tVar);
                    concurrentHashMap.remove(tVar);
                    a7.close();
                    map = map2;
                }
                if (map != null) {
                    hashMap.putAll(map);
                }
            }
            a9.close();
            return a3;
            throw th;
            throw th;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
    }

    public final M1 c(M1 m12, F f9) {
        return m12;
    }
}
