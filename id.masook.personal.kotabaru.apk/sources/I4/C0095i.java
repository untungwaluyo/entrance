package I4;

import java.util.concurrent.Callable;

/* renamed from: I4.i  reason: case insensitive filesystem */
public final /* synthetic */ class C0095i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2646a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2647b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2648c;

    public /* synthetic */ C0095i(Object obj, Object obj2, int i6) {
        this.f2646a = i6;
        this.f2647b = obj;
        this.f2648c = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            int r2 = r10.f2646a
            switch(r2) {
                case 0: goto L_0x02ab;
                case 1: goto L_0x0187;
                case 2: goto L_0x014b;
                case 3: goto L_0x010f;
                case 4: goto L_0x00d3;
                case 5: goto L_0x0097;
                case 6: goto L_0x0088;
                case 7: goto L_0x0035;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r10.f2647b
            com.airbnb.lottie.LottieAnimationView r0 = (com.airbnb.lottie.LottieAnimationView) r0
            boolean r2 = r0.f9210m
            java.lang.Object r3 = r10.f2648c
            java.lang.String r3 = (java.lang.String) r3
            if (r2 == 0) goto L_0x002c
            android.content.Context r0 = r0.getContext()
            java.util.HashMap r1 = p1.l.f22023a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "asset_"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            p1.z r0 = p1.l.b(r0, r3, r1)
            goto L_0x0034
        L_0x002c:
            android.content.Context r0 = r0.getContext()
            p1.z r0 = p1.l.b(r0, r3, r1)
        L_0x0034:
            return r0
        L_0x0035:
            java.lang.Object r2 = r10.f2647b
            io.sentry.android.core.ScreenshotEventProcessor r2 = (io.sentry.android.core.ScreenshotEventProcessor) r2
            io.sentry.android.core.SentryAndroidOptions r2 = r2.f18335a
            io.sentry.ILogger r2 = r2.getLogger()
            java.lang.Object r3 = r10.f2648c
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            boolean r4 = r3.isRecycled()
            if (r4 == 0) goto L_0x004a
            goto L_0x0087
        L_0x004a:
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x006a }
            r4.<init>()     // Catch:{ all -> 0x006a }
            android.graphics.Bitmap$CompressFormat r5 = android.graphics.Bitmap.CompressFormat.PNG     // Catch:{ all -> 0x006c }
            r3.compress(r5, r0, r4)     // Catch:{ all -> 0x006c }
            r3.recycle()     // Catch:{ all -> 0x006c }
            int r3 = r4.size()     // Catch:{ all -> 0x006c }
            if (r3 > 0) goto L_0x006e
            io.sentry.S1 r3 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x006c }
            java.lang.String r5 = "Screenshot is 0 bytes, not attaching the image."
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ all -> 0x006c }
            r2.h(r3, r5, r0)     // Catch:{ all -> 0x006c }
            r4.close()     // Catch:{ all -> 0x006a }
            goto L_0x0087
        L_0x006a:
            r0 = move-exception
            goto L_0x0080
        L_0x006c:
            r0 = move-exception
            goto L_0x0077
        L_0x006e:
            byte[] r0 = r4.toByteArray()     // Catch:{ all -> 0x006c }
            r4.close()     // Catch:{ all -> 0x006a }
            r1 = r0
            goto L_0x0087
        L_0x0077:
            r4.close()     // Catch:{ all -> 0x007b }
            goto L_0x007f
        L_0x007b:
            r3 = move-exception
            r0.addSuppressed(r3)     // Catch:{ all -> 0x006a }
        L_0x007f:
            throw r0     // Catch:{ all -> 0x006a }
        L_0x0080:
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r4 = "Compressing bitmap failed."
            r2.q(r3, r4, r0)
        L_0x0087:
            return r1
        L_0x0088:
            java.lang.Object r0 = r10.f2647b
            io.sentry.android.core.E r0 = (io.sentry.android.core.E) r0
            android.content.Context r0 = r0.f18267a
            java.lang.Object r1 = r10.f2648c
            io.sentry.android.core.SentryAndroidOptions r1 = (io.sentry.android.core.SentryAndroidOptions) r1
            io.sentry.android.core.G r0 = io.sentry.android.core.G.c(r0, r1)
            return r0
        L_0x0097:
            java.lang.Object r0 = r10.f2647b
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0
            java.lang.Object r1 = r10.f2648c
            io.sentry.V1 r1 = (io.sentry.V1) r1
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            java.io.BufferedWriter r3 = new java.io.BufferedWriter     // Catch:{ all -> 0x00be }
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00be }
            java.nio.charset.Charset r5 = io.sentry.K1.f18104d     // Catch:{ all -> 0x00be }
            r4.<init>(r2, r5)     // Catch:{ all -> 0x00be }
            r3.<init>(r4)     // Catch:{ all -> 0x00be }
            r0.e(r1, r3)     // Catch:{ all -> 0x00c0 }
            byte[] r0 = r2.toByteArray()     // Catch:{ all -> 0x00c0 }
            r3.close()     // Catch:{ all -> 0x00be }
            r2.close()
            return r0
        L_0x00be:
            r0 = move-exception
            goto L_0x00ca
        L_0x00c0:
            r0 = move-exception
            r3.close()     // Catch:{ all -> 0x00c5 }
            goto L_0x00c9
        L_0x00c5:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ all -> 0x00be }
        L_0x00c9:
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00ca:
            r2.close()     // Catch:{ all -> 0x00ce }
            goto L_0x00d2
        L_0x00ce:
            r1 = move-exception
            r0.addSuppressed(r1)
        L_0x00d2:
            throw r0
        L_0x00d3:
            java.lang.Object r0 = r10.f2647b
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0
            java.lang.Object r1 = r10.f2648c
            io.sentry.clientreport.b r1 = (io.sentry.clientreport.b) r1
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            java.io.BufferedWriter r3 = new java.io.BufferedWriter     // Catch:{ all -> 0x00fa }
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00fa }
            java.nio.charset.Charset r5 = io.sentry.K1.f18104d     // Catch:{ all -> 0x00fa }
            r4.<init>(r2, r5)     // Catch:{ all -> 0x00fa }
            r3.<init>(r4)     // Catch:{ all -> 0x00fa }
            r0.e(r1, r3)     // Catch:{ all -> 0x00fc }
            byte[] r0 = r2.toByteArray()     // Catch:{ all -> 0x00fc }
            r3.close()     // Catch:{ all -> 0x00fa }
            r2.close()
            return r0
        L_0x00fa:
            r0 = move-exception
            goto L_0x0106
        L_0x00fc:
            r0 = move-exception
            r3.close()     // Catch:{ all -> 0x0101 }
            goto L_0x0105
        L_0x0101:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ all -> 0x00fa }
        L_0x0105:
            throw r0     // Catch:{ all -> 0x00fa }
        L_0x0106:
            r2.close()     // Catch:{ all -> 0x010a }
            goto L_0x010e
        L_0x010a:
            r1 = move-exception
            r0.addSuppressed(r1)
        L_0x010e:
            throw r0
        L_0x010f:
            java.lang.Object r0 = r10.f2647b
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0
            java.lang.Object r1 = r10.f2648c
            io.sentry.A1 r1 = (io.sentry.A1) r1
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            java.io.BufferedWriter r3 = new java.io.BufferedWriter     // Catch:{ all -> 0x0136 }
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0136 }
            java.nio.charset.Charset r5 = io.sentry.K1.f18104d     // Catch:{ all -> 0x0136 }
            r4.<init>(r2, r5)     // Catch:{ all -> 0x0136 }
            r3.<init>(r4)     // Catch:{ all -> 0x0136 }
            r0.e(r1, r3)     // Catch:{ all -> 0x0138 }
            byte[] r0 = r2.toByteArray()     // Catch:{ all -> 0x0138 }
            r3.close()     // Catch:{ all -> 0x0136 }
            r2.close()
            return r0
        L_0x0136:
            r0 = move-exception
            goto L_0x0142
        L_0x0138:
            r0 = move-exception
            r3.close()     // Catch:{ all -> 0x013d }
            goto L_0x0141
        L_0x013d:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ all -> 0x0136 }
        L_0x0141:
            throw r0     // Catch:{ all -> 0x0136 }
        L_0x0142:
            r2.close()     // Catch:{ all -> 0x0146 }
            goto L_0x014a
        L_0x0146:
            r1 = move-exception
            r0.addSuppressed(r1)
        L_0x014a:
            throw r0
        L_0x014b:
            java.lang.Object r0 = r10.f2647b
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0
            java.lang.Object r1 = r10.f2648c
            io.sentry.v2 r1 = (io.sentry.v2) r1
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            java.io.BufferedWriter r3 = new java.io.BufferedWriter     // Catch:{ all -> 0x0172 }
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0172 }
            java.nio.charset.Charset r5 = io.sentry.K1.f18104d     // Catch:{ all -> 0x0172 }
            r4.<init>(r2, r5)     // Catch:{ all -> 0x0172 }
            r3.<init>(r4)     // Catch:{ all -> 0x0172 }
            r0.e(r1, r3)     // Catch:{ all -> 0x0174 }
            byte[] r0 = r2.toByteArray()     // Catch:{ all -> 0x0174 }
            r3.close()     // Catch:{ all -> 0x0172 }
            r2.close()
            return r0
        L_0x0172:
            r0 = move-exception
            goto L_0x017e
        L_0x0174:
            r0 = move-exception
            r3.close()     // Catch:{ all -> 0x0179 }
            goto L_0x017d
        L_0x0179:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ all -> 0x0172 }
        L_0x017d:
            throw r0     // Catch:{ all -> 0x0172 }
        L_0x017e:
            r2.close()     // Catch:{ all -> 0x0182 }
            goto L_0x0186
        L_0x0182:
            r1 = move-exception
            r0.addSuppressed(r1)
        L_0x0186:
            throw r0
        L_0x0187:
            java.lang.Object r1 = r10.f2647b
            d1.y r1 = (d1.y) r1
            boolean r2 = r1 instanceof d1.w
            c1.I r3 = c1.I.f8974a
            java.lang.Object r4 = r10.f2648c
            d1.E r4 = (d1.E) r4
            java.lang.String r5 = r4.f15567c
            l1.r r6 = r4.f15573i
            r7 = 1
            if (r2 == 0) goto L_0x025a
            d1.w r1 = (d1.w) r1
            c1.v r1 = r1.f15647a
            g6.j r6 = (g6.C0994j) r6
            c1.I r2 = r6.getState(r5)
            androidx.work.impl.WorkDatabase r8 = r4.f15572h
            l1.n r8 = r8.z()
            I4.w r8 = (I4.w) r8
            r8.delete(r5)
            if (r2 != 0) goto L_0x01b3
            goto L_0x02a0
        L_0x01b3:
            c1.I r8 = c1.I.f8975b
            if (r2 != r8) goto L_0x024e
            boolean r2 = r1 instanceof c1.u
            l1.q r8 = r4.f15565a
            if (r2 == 0) goto L_0x0223
            int r2 = d1.F.f15577a
            c1.G r2 = c1.G.b()
            r2.getClass()
            boolean r2 = r8.d()
            if (r2 == 0) goto L_0x01d1
            r4.c()
            goto L_0x02a0
        L_0x01d1:
            c1.I r2 = c1.I.f8976c
            r6.setState(r2, r5)
            c1.u r1 = (c1.u) r1
            java.lang.String r2 = "success.outputData"
            c1.l r1 = r1.f9052a
            kotlin.jvm.internal.k.e(r1, r2)
            r6.setOutput(r5, r1)
            c1.G r1 = r4.f15570f
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            l1.b r4 = r4.j
            io.sentry.j1 r4 = (io.sentry.C1219j1) r4
            java.util.List r5 = r4.getDependentWorkIds(r5)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x01f9:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x02a0
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            c1.I r8 = r6.getState(r7)
            c1.I r9 = c1.I.f8978e
            if (r8 != r9) goto L_0x01f9
            boolean r8 = r4.hasCompletedAllPrerequisites(r7)
            if (r8 == 0) goto L_0x01f9
            int r8 = d1.F.f15577a
            c1.G r8 = c1.G.b()
            r8.getClass()
            r6.setState(r3, r7)
            r6.setLastEnqueueTime(r7, r1)
            goto L_0x01f9
        L_0x0223:
            boolean r2 = r1 instanceof c1.t
            if (r2 == 0) goto L_0x0237
            int r0 = d1.F.f15577a
            c1.G r0 = c1.G.b()
            r0.getClass()
            r0 = -256(0xffffffffffffff00, float:NaN)
            r4.b(r0)
        L_0x0235:
            r0 = 1
            goto L_0x02a0
        L_0x0237:
            int r2 = d1.F.f15577a
            c1.G r2 = c1.G.b()
            r2.getClass()
            boolean r2 = r8.d()
            if (r2 == 0) goto L_0x024a
            r4.c()
            goto L_0x02a0
        L_0x024a:
            r4.d(r1)
            goto L_0x02a0
        L_0x024e:
            boolean r1 = r2.a()
            if (r1 != 0) goto L_0x02a0
            r0 = -512(0xfffffffffffffe00, float:NaN)
            r4.b(r0)
            goto L_0x0235
        L_0x025a:
            boolean r2 = r1 instanceof d1.v
            if (r2 == 0) goto L_0x0266
            d1.v r1 = (d1.v) r1
            c1.v r1 = r1.f15646a
            r4.d(r1)
            goto L_0x02a0
        L_0x0266:
            boolean r2 = r1 instanceof d1.x
            if (r2 == 0) goto L_0x02a5
            d1.x r1 = (d1.x) r1
            int r1 = r1.f15648a
            g6.j r6 = (g6.C0994j) r6
            c1.I r2 = r6.getState(r5)
            if (r2 == 0) goto L_0x0294
            boolean r4 = r2.a()
            if (r4 != 0) goto L_0x0294
            int r0 = d1.F.f15577a
            c1.G r0 = c1.G.b()
            r2.toString()
            r0.getClass()
            r6.setState(r3, r5)
            r6.setStopReason(r5, r1)
            r0 = -1
            r6.markWorkSpecScheduled(r5, r0)
            goto L_0x0235
        L_0x0294:
            int r1 = d1.F.f15577a
            c1.G r1 = c1.G.b()
            java.util.Objects.toString(r2)
            r1.getClass()
        L_0x02a0:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L_0x02a5:
            A1.a r0 = new A1.a
            r0.<init>()
            throw r0
        L_0x02ab:
            java.lang.Object r2 = r10.f2647b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r3 = r10.f2648c
            android.content.Intent r3 = (android.content.Intent) r3
            I4.w r4 = I4.w.k()
            r4.getClass()
            java.lang.String r5 = "FirebaseMessaging"
            r6 = 3
            android.util.Log.isLoggable(r5, r6)
            java.lang.Object r5 = r4.f2686e
            java.util.ArrayDeque r5 = (java.util.ArrayDeque) r5
            r5.offer(r3)
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r5 = "com.google.firebase.MESSAGING_EVENT"
            r3.<init>(r5)
            java.lang.String r5 = r2.getPackageName()
            r3.setPackage(r5)
            monitor-enter(r4)
            java.lang.Object r5 = r4.f2683b     // Catch:{ all -> 0x031f }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x031f }
            if (r5 == 0) goto L_0x02df
            monitor-exit(r4)
            r1 = r5
            goto L_0x032f
        L_0x02df:
            android.content.pm.PackageManager r5 = r2.getPackageManager()     // Catch:{ all -> 0x031f }
            android.content.pm.ResolveInfo r0 = r5.resolveService(r3, r0)     // Catch:{ all -> 0x031f }
            if (r0 == 0) goto L_0x032e
            android.content.pm.ServiceInfo r0 = r0.serviceInfo     // Catch:{ all -> 0x031f }
            if (r0 != 0) goto L_0x02ee
            goto L_0x032e
        L_0x02ee:
            java.lang.String r5 = r2.getPackageName()     // Catch:{ all -> 0x031f }
            java.lang.String r7 = r0.packageName     // Catch:{ all -> 0x031f }
            boolean r5 = r5.equals(r7)     // Catch:{ all -> 0x031f }
            if (r5 == 0) goto L_0x032c
            java.lang.String r5 = r0.name     // Catch:{ all -> 0x031f }
            if (r5 != 0) goto L_0x02ff
            goto L_0x032c
        L_0x02ff:
            java.lang.String r1 = "."
            boolean r1 = r5.startsWith(r1)     // Catch:{ all -> 0x031f }
            if (r1 == 0) goto L_0x0321
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x031f }
            r1.<init>()     // Catch:{ all -> 0x031f }
            java.lang.String r5 = r2.getPackageName()     // Catch:{ all -> 0x031f }
            r1.append(r5)     // Catch:{ all -> 0x031f }
            java.lang.String r0 = r0.name     // Catch:{ all -> 0x031f }
            r1.append(r0)     // Catch:{ all -> 0x031f }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x031f }
            r4.f2683b = r0     // Catch:{ all -> 0x031f }
            goto L_0x0325
        L_0x031f:
            r0 = move-exception
            goto L_0x0362
        L_0x0321:
            java.lang.String r0 = r0.name     // Catch:{ all -> 0x031f }
            r4.f2683b = r0     // Catch:{ all -> 0x031f }
        L_0x0325:
            java.lang.Object r0 = r4.f2683b     // Catch:{ all -> 0x031f }
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x031f }
            monitor-exit(r4)
            goto L_0x032f
        L_0x032c:
            monitor-exit(r4)
            goto L_0x032f
        L_0x032e:
            monitor-exit(r4)
        L_0x032f:
            if (r1 == 0) goto L_0x033d
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r6)
            java.lang.String r0 = r2.getPackageName()
            r3.setClassName(r0, r1)
        L_0x033d:
            boolean r0 = r4.n(r2)     // Catch:{ SecurityException -> 0x035b, IllegalStateException -> 0x0348 }
            if (r0 == 0) goto L_0x034a
            android.content.ComponentName r0 = I4.G.d(r2, r3)     // Catch:{ SecurityException -> 0x035b, IllegalStateException -> 0x0348 }
            goto L_0x034e
        L_0x0348:
            r0 = move-exception
            goto L_0x0355
        L_0x034a:
            android.content.ComponentName r0 = r2.startService(r3)     // Catch:{ SecurityException -> 0x035b, IllegalStateException -> 0x0348 }
        L_0x034e:
            if (r0 != 0) goto L_0x0353
            r0 = 404(0x194, float:5.66E-43)
            goto L_0x035d
        L_0x0353:
            r0 = -1
            goto L_0x035d
        L_0x0355:
            r0.toString()
            r0 = 402(0x192, float:5.63E-43)
            goto L_0x035d
        L_0x035b:
            r0 = 401(0x191, float:5.62E-43)
        L_0x035d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L_0x0362:
            monitor-exit(r4)     // Catch:{ all -> 0x031f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.C0095i.call():java.lang.Object");
    }
}
