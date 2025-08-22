package e7;

import V7.a;
import kotlin.jvm.internal.l;

public final class c extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f15891h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f15892i;
    public final /* synthetic */ Object j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Object f15893k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i6) {
        super(0);
        this.f15891h = i6;
        this.f15892i = obj;
        this.j = obj2;
        this.f15893k = obj3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: o7.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v32, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v38 */
    /* JADX WARNING: type inference failed for: r0v39 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r8 = this;
            r0 = 0
            int r1 = r8.f15891h
            switch(r1) {
                case 0: goto L_0x011e;
                case 1: goto L_0x00ff;
                case 2: goto L_0x00d0;
                case 3: goto L_0x00b8;
                case 4: goto L_0x00a0;
                case 5: goto L_0x0088;
                case 6: goto L_0x003d;
                case 7: goto L_0x001e;
                default: goto L_0x0006;
            }
        L_0x0006:
            java.lang.Object r0 = r8.f15893k
            io.sentry.android.replay.capture.d r0 = (io.sentry.android.replay.capture.d) r0
            io.sentry.android.replay.i r0 = r0.f18686h
            if (r0 == 0) goto L_0x001b
            java.lang.Object r1 = r8.j
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "replay.screen-at-start"
            r0.c(r2, r1)
        L_0x001b:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x001e:
            java.lang.Object r1 = r8.f15892i
            java.util.Date r1 = (java.util.Date) r1
            java.lang.Object r1 = r8.f15893k
            io.sentry.android.replay.capture.d r1 = (io.sentry.android.replay.capture.d) r1
            io.sentry.android.replay.i r1 = r1.f18686h
            if (r1 == 0) goto L_0x003a
            java.lang.Object r2 = r8.j
            java.util.Date r2 = (java.util.Date) r2
            if (r2 != 0) goto L_0x0031
            goto L_0x0035
        L_0x0031:
            java.lang.String r0 = k4.u0.l(r2)
        L_0x0035:
            java.lang.String r2 = "segment.timestamp"
            r1.c(r2, r0)
        L_0x003a:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x003d:
            java.lang.Object r0 = r8.j
            io.sentry.android.replay.v r0 = (io.sentry.android.replay.v) r0
            java.lang.Object r1 = r8.f15892i
            io.sentry.android.replay.v r1 = (io.sentry.android.replay.v) r1
            java.lang.Object r1 = r8.f15893k
            io.sentry.android.replay.capture.d r1 = (io.sentry.android.replay.capture.d) r1
            io.sentry.android.replay.i r2 = r1.f18686h
            if (r2 == 0) goto L_0x0058
            int r3 = r0.f18790b
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "config.height"
            r2.c(r4, r3)
        L_0x0058:
            io.sentry.android.replay.i r2 = r1.f18686h
            if (r2 == 0) goto L_0x0067
            int r3 = r0.f18789a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "config.width"
            r2.c(r4, r3)
        L_0x0067:
            io.sentry.android.replay.i r2 = r1.f18686h
            if (r2 == 0) goto L_0x0076
            int r3 = r0.f18793e
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "config.frame-rate"
            r2.c(r4, r3)
        L_0x0076:
            io.sentry.android.replay.i r1 = r1.f18686h
            if (r1 == 0) goto L_0x0085
            int r0 = r0.f18794f
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "config.bit-rate"
            r1.c(r2, r0)
        L_0x0085:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x0088:
            java.lang.Object r0 = r8.f15893k
            io.sentry.android.replay.capture.d r0 = (io.sentry.android.replay.capture.d) r0
            io.sentry.android.replay.i r0 = r0.f18686h
            if (r0 == 0) goto L_0x009d
            java.lang.Object r1 = r8.j
            io.sentry.n2 r1 = (io.sentry.n2) r1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "replay.type"
            r0.c(r2, r1)
        L_0x009d:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x00a0:
            java.lang.Object r0 = r8.f15893k
            io.sentry.android.replay.capture.d r0 = (io.sentry.android.replay.capture.d) r0
            io.sentry.android.replay.i r0 = r0.f18686h
            if (r0 == 0) goto L_0x00b5
            java.lang.Object r1 = r8.j
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "segment.id"
            r0.c(r2, r1)
        L_0x00b5:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x00b8:
            java.lang.Object r0 = r8.f15893k
            io.sentry.android.replay.capture.d r0 = (io.sentry.android.replay.capture.d) r0
            io.sentry.android.replay.i r0 = r0.f18686h
            if (r0 == 0) goto L_0x00cd
            java.lang.Object r1 = r8.j
            io.sentry.protocol.t r1 = (io.sentry.protocol.t) r1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "replay.id"
            r0.c(r2, r1)
        L_0x00cd:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x00d0:
            java.lang.Object r0 = h1.C1035j.f16888b
            java.lang.Object r1 = r8.f15892i
            C0.b r1 = (C0.b) r1
            java.lang.Object r2 = r8.j
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
            java.lang.Object r3 = r8.f15893k
            h1.j r3 = (h1.C1035j) r3
            monitor-enter(r0)
            java.util.LinkedHashMap r4 = h1.C1035j.f16889c     // Catch:{ all -> 0x00f7 }
            r4.remove(r1)     // Catch:{ all -> 0x00f7 }
            boolean r1 = r4.isEmpty()     // Catch:{ all -> 0x00f7 }
            if (r1 == 0) goto L_0x00f9
            c1.G r1 = c1.G.b()     // Catch:{ all -> 0x00f7 }
            int r4 = h1.p.f16901a     // Catch:{ all -> 0x00f7 }
            r1.getClass()     // Catch:{ all -> 0x00f7 }
            r2.unregisterNetworkCallback(r3)     // Catch:{ all -> 0x00f7 }
            goto L_0x00f9
        L_0x00f7:
            r1 = move-exception
            goto L_0x00fd
        L_0x00f9:
            monitor-exit(r0)
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x00fd:
            monitor-exit(r0)
            throw r1
        L_0x00ff:
            java.lang.Object r0 = r8.f15892i
            kotlin.jvm.internal.q r0 = (kotlin.jvm.internal.q) r0
            boolean r0 = r0.f20327a
            if (r0 == 0) goto L_0x011b
            c1.G r0 = c1.G.b()
            int r1 = h1.p.f16901a
            r0.getClass()
            java.lang.Object r0 = r8.j
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            java.lang.Object r1 = r8.f15893k
            W1.q r1 = (W1.q) r1
            r0.unregisterNetworkCallback(r1)
        L_0x011b:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x011e:
            java.lang.Object r1 = r8.f15892i
            e7.e r1 = (e7.e) r1
            o7.e r2 = r1.f15897b
            b8.h[] r3 = e7.e.f15894f
            r4 = 0
            r3 = r3[r4]
            H7.j r3 = r1.f15898c
            java.lang.Object r3 = r3.getValue()
            q7.e r3 = (q7.e) r3
            java.lang.String r4 = "receiver$0"
            kotlin.jvm.internal.k.g(r2, r4)
            java.lang.Object r4 = r8.j
            D7.c r4 = (D7.c) r4
            java.lang.Object r5 = r8.f15893k
            j7.a r5 = (j7.C1300a) r5
            java.lang.String r6 = "mainThreadErrorCallback"
            B7.b r1 = r1.f15896a
            kotlin.jvm.internal.k.g(r1, r6)
            java.lang.String r6 = "orientationSensor"
            kotlin.jvm.internal.k.g(r3, r6)
            o7.b r0 = r2.c()     // Catch:{ IllegalStateException -> 0x014f }
            goto L_0x0150
        L_0x014f:
        L_0x0150:
            b3.A r6 = r2.f21351e
            if (r0 != 0) goto L_0x0160
            r6.getClass()
            b3.C0334A.h()
            r2.f21348b = r4
            r2.d(r5)
            goto L_0x017e
        L_0x0160:
            V7.l r7 = r2.f21348b
            boolean r7 = kotlin.jvm.internal.k.a(r7, r4)
            if (r7 != 0) goto L_0x017e
            r6.getClass()
            b3.C0334A.h()
            r2.f21348b = r4
            r2.d(r5)
            O2.a.k(r2, r0)
            androidx.datastore.preferences.protobuf.i0.y(r2, r3)     // Catch:{ a -> 0x017a }
            goto L_0x017e
        L_0x017a:
            r0 = move-exception
            r1.invoke(r0)
        L_0x017e:
            H7.r r0 = H7.r.f2055a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e7.c.invoke():java.lang.Object");
    }
}
