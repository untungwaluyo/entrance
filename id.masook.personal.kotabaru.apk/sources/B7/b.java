package B7;

import kotlin.jvm.internal.l;

public final class b extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f429h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f430i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i6) {
        super(1);
        this.f429h = i6;
        this.f430i = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c6, code lost:
        android.support.v4.media.session.i.i(r1, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c9, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f429h
            switch(r0) {
                case 0: goto L_0x0199;
                case 1: goto L_0x017d;
                case 2: goto L_0x015e;
                case 3: goto L_0x0149;
                case 4: goto L_0x0121;
                case 5: goto L_0x00fd;
                case 6: goto L_0x00ca;
                case 7: goto L_0x00a8;
                case 8: goto L_0x0078;
                case 9: goto L_0x0033;
                case 10: goto L_0x0012;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r4.f430i
            U3.b r5 = (U3.b) r5
            r0 = 0
            r5.cancel(r0)
            H7.r r5 = H7.r.f2055a
            return r5
        L_0x0012:
            s7.i r5 = (s7.C1731i) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.k.g(r5, r0)
            int r0 = r5.f23250a
            int r5 = r5.f23251b
            int r0 = r0 * r5
            java.lang.Object r5 = r4.f430i
            s7.i r5 = (s7.C1731i) r5
            int r1 = r5.f23250a
            int r5 = r5.f23251b
            int r1 = r1 * r5
            if (r0 > r1) goto L_0x002d
            r5 = 1
            goto L_0x002e
        L_0x002d:
            r5 = 0
        L_0x002e:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        L_0x0033:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r0 = r5 % 90
            r1 = 45
            if (r0 <= r1) goto L_0x0041
            r0 = 1
            goto L_0x0042
        L_0x0041:
            r0 = 0
        L_0x0042:
            int r5 = r5 / 90
            int r5 = r5 + r0
            int r5 = r5 * 90
            int r5 = r5 % 360
            S0.b r5 = B8.g.x(r5)
            java.lang.Object r0 = r4.f430i
            q7.e r0 = (q7.e) r0
            o7.e r1 = r0.f22378d
            S0.b r1 = r1.b()
            q7.f r2 = new q7.f
            r2.<init>(r5, r1)
            q7.f r5 = r0.f22376b
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0075
            r0.f22376b = r2
            B7.b r5 = r0.f22375a
            if (r5 == 0) goto L_0x006e
            r5.invoke(r2)
            goto L_0x0075
        L_0x006e:
            java.lang.String r5 = "listener"
            kotlin.jvm.internal.k.m(r5)
            r5 = 0
            throw r5
        L_0x0075:
            H7.r r5 = H7.r.f2055a
            return r5
        L_0x0078:
            n7.a r5 = (n7.C1467a) r5
            java.lang.String r0 = "cameraException"
            kotlin.jvm.internal.k.g(r5, r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.k.a(r0, r1)
            if (r0 == 0) goto L_0x0095
            java.lang.Object r0 = r4.f430i
            V7.l r0 = (V7.l) r0
            r0.invoke(r5)
            goto L_0x00a5
        L_0x0095:
            B7.a r0 = new B7.a
            r1 = 4
            r0.<init>(r4, r5, r1)
            android.os.Handler r5 = o7.f.f21357b
            io.sentry.android.replay.capture.c r1 = new io.sentry.android.replay.capture.c
            r1.<init>(r0)
            r5.post(r1)
        L_0x00a5:
            H7.r r5 = H7.r.f2055a
            return r5
        L_0x00a8:
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.String r0 = "mViews"
            kotlin.jvm.internal.k.f(r5, r0)
            java.lang.Object r0 = r4.f430i
            io.sentry.android.replay.s r0 = (io.sentry.android.replay.s) r0
            io.sentry.util.a r1 = r0.f18765b
            io.sentry.q r1 = r1.a()
            io.sentry.android.replay.q r0 = r0.f18767d     // Catch:{ all -> 0x00c3 }
            r0.addAll(r5)     // Catch:{ all -> 0x00c3 }
            r5 = 0
            android.support.v4.media.session.i.i(r1, r5)
            return r0
        L_0x00c3:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x00c5 }
        L_0x00c5:
            r0 = move-exception
            android.support.v4.media.session.i.i(r1, r5)
            throw r0
        L_0x00ca:
            java.util.Date r5 = (java.util.Date) r5
            java.lang.String r0 = "newTimestamp"
            kotlin.jvm.internal.k.f(r5, r0)
            java.lang.Object r0 = r4.f430i
            io.sentry.android.replay.ReplayIntegration r0 = (io.sentry.android.replay.ReplayIntegration) r0
            io.sentry.android.replay.capture.n r1 = r0.f18649l
            if (r1 != 0) goto L_0x00da
            goto L_0x00f0
        L_0x00da:
            r2 = r1
            io.sentry.android.replay.capture.d r2 = (io.sentry.android.replay.capture.d) r2
            int r2 = r2.k()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r2 = r2.intValue()
            int r2 = r2 + 1
            io.sentry.android.replay.capture.d r1 = (io.sentry.android.replay.capture.d) r1
            r1.m(r2)
        L_0x00f0:
            io.sentry.android.replay.capture.n r0 = r0.f18649l
            if (r0 != 0) goto L_0x00f5
            goto L_0x00fa
        L_0x00f5:
            io.sentry.android.replay.capture.d r0 = (io.sentry.android.replay.capture.d) r0
            r0.n(r5)
        L_0x00fa:
            H7.r r5 = H7.r.f2055a
            return r5
        L_0x00fd:
            java.util.concurrent.Future r5 = (java.util.concurrent.Future) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.k.g(r5, r0)
            java.lang.Object r0 = r4.f430i
            V2.n r0 = (V2.n) r0
            r0.getClass()
            boolean r0 = r5.isCancelled()
            r1 = 1
            if (r0 != 0) goto L_0x011a
            boolean r5 = r5.isDone()
            if (r5 != 0) goto L_0x011a
            r5 = 1
            goto L_0x011b
        L_0x011a:
            r5 = 0
        L_0x011b:
            r5 = r5 ^ r1
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        L_0x0121:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r0 = r4.f430i
            f0.M r0 = (f0.M) r0
            if (r5 == 0) goto L_0x0133
            y1.e r1 = r0.f15992h
            f0.N r2 = new f0.N
            r2.<init>(r5)
            r1.s(r2)
        L_0x0133:
            H7.j r5 = r0.j
            java.lang.Object r5 = r5.f2051b
            H7.p r1 = H7.p.f2054a
            if (r5 == r1) goto L_0x0146
            H7.j r5 = r0.j
            java.lang.Object r5 = r5.getValue()
            h0.i r5 = (h0.C1023i) r5
            r5.close()
        L_0x0146:
            H7.r r5 = H7.r.f2055a
            return r5
        L_0x0149:
            android.graphics.SurfaceTexture r5 = (android.graphics.SurfaceTexture) r5
            java.lang.String r0 = "receiver$0"
            kotlin.jvm.internal.k.g(r5, r0)
            java.lang.Object r0 = r4.f430i
            io.fotoapparat.view.CameraView r0 = (io.fotoapparat.view.CameraView) r0
            r0.f17958d = r5
            java.util.concurrent.CountDownLatch r5 = r0.f17955a
            r5.countDown()
            H7.r r5 = H7.r.f2055a
            return r5
        L_0x015e:
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.k.f(r5, r0)
            E0.c r5 = new E0.c
            java.lang.String r0 = "context"
            java.lang.Object r1 = r4.f430i
            android.content.Context r1 = (android.content.Context) r1
            kotlin.jvm.internal.k.f(r1, r0)
            android.adservices.measurement.MeasurementManager r0 = android.adservices.measurement.MeasurementManager.get(r1)
            java.lang.String r1 = "get(context)"
            kotlin.jvm.internal.k.e(r0, r1)
            r5.<init>(r0)
            return r5
        L_0x017d:
            D7.c r0 = new D7.c
            r1 = 0
            r0.<init>(r5, r1)
            java.lang.Object r5 = r4.f430i
            V7.l[] r5 = (V7.l[]) r5
            int r1 = r5.length
            r2 = 0
        L_0x0189:
            if (r2 >= r1) goto L_0x0197
            r3 = r5[r2]
            java.lang.Object r3 = r0.invoke(r3)
            if (r3 == 0) goto L_0x0194
            goto L_0x0198
        L_0x0194:
            int r2 = r2 + 1
            goto L_0x0189
        L_0x0197:
            r3 = 0
        L_0x0198:
            return r3
        L_0x0199:
            q7.f r5 = (q7.f) r5
            java.lang.String r0 = "orientationState"
            kotlin.jvm.internal.k.g(r5, r0)
            java.lang.Object r0 = r4.f430i
            o7.e r0 = (o7.e) r0
            V2.n r0 = r0.f21355i
            i7.a r1 = new i7.a
            B7.a r2 = new B7.a
            r3 = 0
            r2.<init>(r4, r5, r3)
            r5 = 1
            r1.<init>(r5, r2)
            r0.g(r1)
            H7.r r5 = H7.r.f2055a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: B7.b.invoke(java.lang.Object):java.lang.Object");
    }
}
