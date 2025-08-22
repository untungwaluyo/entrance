package io.sentry.android.core;

import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.A;
import io.sentry.F;
import io.sentry.android.core.internal.util.f;
import io.sentry.o2;
import k4.u0;

public final class ScreenshotEventProcessor implements A {

    /* renamed from: a  reason: collision with root package name */
    public final SentryAndroidOptions f18335a;

    /* renamed from: b  reason: collision with root package name */
    public final D f18336b;

    /* renamed from: c  reason: collision with root package name */
    public final f f18337c = new f(3, 2000);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, D d9) {
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18335a = sentryAndroidOptions;
        this.f18336b = d9;
        if (sentryAndroidOptions.isAttachScreenshot()) {
            C0540e2.d("Screenshot");
        }
    }

    public final o2 a(o2 o2Var, F f9) {
        return o2Var;
    }

    public final io.sentry.protocol.A b(io.sentry.protocol.A a3, F f9) {
        return a3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00fe, code lost:
        if (r4 == false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x012e, code lost:
        if (r15.await(r5, java.util.concurrent.TimeUnit.MILLISECONDS) == false) goto L_0x006d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0154 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0155  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.M1 c(io.sentry.M1 r17, io.sentry.F r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = r18
            boolean r0 = r17.d()
            if (r0 != 0) goto L_0x000b
            return r17
        L_0x000b:
            io.sentry.android.core.SentryAndroidOptions r0 = r1.f18335a
            boolean r3 = r0.isAttachScreenshot()
            r4 = 0
            if (r3 != 0) goto L_0x0022
            io.sentry.ILogger r0 = r0.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.DEBUG
            java.lang.String r3 = "attachScreenshot is disabled."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r0.h(r2, r3, r4)
            return r17
        L_0x0022:
            io.sentry.android.core.D r3 = io.sentry.android.core.D.f18265b
            java.lang.Object r3 = r3.f18266a
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            if (r3 == 0) goto L_0x0031
            java.lang.Object r3 = r3.get()
            android.app.Activity r3 = (android.app.Activity) r3
            goto L_0x0032
        L_0x0031:
            r3 = 0
        L_0x0032:
            if (r3 == 0) goto L_0x0167
            boolean r6 = com.google.android.gms.internal.measurement.A1.q(r18)
            if (r6 == 0) goto L_0x003c
            goto L_0x0167
        L_0x003c:
            io.sentry.android.core.internal.util.f r6 = r1.f18337c
            boolean r6 = r6.a()
            r0.getBeforeScreenshotCaptureCallback()
            if (r6 == 0) goto L_0x0048
            return r17
        L_0x0048:
            io.sentry.util.thread.a r6 = r0.getThreadChecker()
            io.sentry.ILogger r13 = r0.getLogger()
            io.sentry.android.core.D r0 = r1.f18336b
            boolean r7 = r3.isFinishing()
            if (r7 != 0) goto L_0x0147
            boolean r7 = r3.isDestroyed()
            if (r7 != 0) goto L_0x0147
            android.view.Window r7 = r3.getWindow()
            if (r7 != 0) goto L_0x0070
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            java.lang.String r6 = "Activity window is null, not taking screenshot."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r13.h(r0, r6, r4)
        L_0x006d:
            r5 = 0
            goto L_0x0152
        L_0x0070:
            android.view.View r8 = r7.peekDecorView()
            if (r8 != 0) goto L_0x0080
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            java.lang.String r6 = "DecorView is null, not taking screenshot."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r13.h(r0, r6, r4)
            goto L_0x006d
        L_0x0080:
            android.view.View r8 = r8.getRootView()
            if (r8 != 0) goto L_0x0090
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            java.lang.String r6 = "Root view is null, not taking screenshot."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r13.h(r0, r6, r4)
            goto L_0x006d
        L_0x0090:
            int r9 = r8.getWidth()
            if (r9 <= 0) goto L_0x013c
            int r9 = r8.getHeight()
            if (r9 > 0) goto L_0x009e
            goto L_0x013c
        L_0x009e:
            int r9 = r8.getWidth()     // Catch:{ all -> 0x00f4 }
            int r10 = r8.getHeight()     // Catch:{ all -> 0x00f4 }
            android.graphics.Bitmap$Config r11 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ all -> 0x00f4 }
            android.graphics.Bitmap r14 = android.graphics.Bitmap.createBitmap(r9, r10, r11)     // Catch:{ all -> 0x00f4 }
            java.util.concurrent.CountDownLatch r15 = new java.util.concurrent.CountDownLatch     // Catch:{ all -> 0x00f4 }
            r9 = 1
            r15.<init>(r9)     // Catch:{ all -> 0x00f4 }
            r0.getClass()     // Catch:{ all -> 0x00f4 }
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x00f4 }
            r10 = 26
            r11 = 1000(0x3e8, double:4.94E-321)
            if (r0 < r10) goto L_0x0107
            android.os.HandlerThread r6 = new android.os.HandlerThread     // Catch:{ all -> 0x00f4 }
            java.lang.String r0 = "SentryScreenshot"
            r6.<init>(r0)     // Catch:{ all -> 0x00f4 }
            r6.start()     // Catch:{ all -> 0x00f4 }
            android.os.Handler r0 = new android.os.Handler     // Catch:{ all -> 0x00ee }
            android.os.Looper r8 = r6.getLooper()     // Catch:{ all -> 0x00ee }
            r0.<init>(r8)     // Catch:{ all -> 0x00ee }
            java.util.concurrent.atomic.AtomicBoolean r8 = new java.util.concurrent.atomic.AtomicBoolean     // Catch:{ all -> 0x00ee }
            r8.<init>(r4)     // Catch:{ all -> 0x00ee }
            io.sentry.android.core.internal.util.j r10 = new io.sentry.android.core.internal.util.j     // Catch:{ all -> 0x00ee }
            r5 = 0
            r10.<init>(r8, r15, r5)     // Catch:{ all -> 0x00ee }
            android.view.PixelCopy.request(r7, r14, r10, r0)     // Catch:{ all -> 0x00ee }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x00ee }
            boolean r0 = r15.await(r11, r0)     // Catch:{ all -> 0x00ee }
            if (r0 == 0) goto L_0x00f0
            boolean r0 = r8.get()     // Catch:{ all -> 0x00ee }
            if (r0 == 0) goto L_0x00f0
            r4 = 1
            goto L_0x00f0
        L_0x00ee:
            r0 = move-exception
            goto L_0x00f6
        L_0x00f0:
            r6.quit()     // Catch:{ all -> 0x00f4 }
            goto L_0x00fe
        L_0x00f4:
            r0 = move-exception
            goto L_0x0133
        L_0x00f6:
            io.sentry.S1 r5 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0102 }
            java.lang.String r7 = "Taking screenshot using PixelCopy failed."
            r13.q(r5, r7, r0)     // Catch:{ all -> 0x0102 }
            goto L_0x00f0
        L_0x00fe:
            if (r4 != 0) goto L_0x0131
        L_0x0100:
            goto L_0x006d
        L_0x0102:
            r0 = move-exception
            r6.quit()     // Catch:{ all -> 0x00f4 }
            throw r0     // Catch:{ all -> 0x00f4 }
        L_0x0107:
            android.graphics.Canvas r9 = new android.graphics.Canvas     // Catch:{ all -> 0x00f4 }
            r9.<init>(r14)     // Catch:{ all -> 0x00f4 }
            boolean r0 = r6.c()     // Catch:{ all -> 0x00f4 }
            if (r0 == 0) goto L_0x011a
            r8.draw(r9)     // Catch:{ all -> 0x00f4 }
            r15.countDown()     // Catch:{ all -> 0x00f4 }
            r5 = r11
            goto L_0x0128
        L_0x011a:
            d1.g r0 = new d1.g     // Catch:{ all -> 0x00f4 }
            r4 = 2
            r7 = r0
            r10 = r13
            r5 = r11
            r11 = r15
            r12 = r4
            r7.<init>(r8, r9, r10, r11, r12)     // Catch:{ all -> 0x00f4 }
            r3.runOnUiThread(r0)     // Catch:{ all -> 0x00f4 }
        L_0x0128:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x00f4 }
            boolean r0 = r15.await(r5, r0)     // Catch:{ all -> 0x00f4 }
            if (r0 != 0) goto L_0x0131
            goto L_0x0100
        L_0x0131:
            r5 = r14
            goto L_0x0152
        L_0x0133:
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r5 = "Taking screenshot failed."
            r13.q(r4, r5, r0)
            goto L_0x006d
        L_0x013c:
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            java.lang.String r5 = "View's width and height is zeroed, not taking screenshot."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r13.h(r0, r5, r4)
            goto L_0x006d
        L_0x0147:
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            java.lang.String r5 = "Activity isn't valid, not taking screenshot."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r13.h(r0, r5, r4)
            goto L_0x006d
        L_0x0152:
            if (r5 != 0) goto L_0x0155
            return r17
        L_0x0155:
            I4.i r0 = new I4.i
            r4 = 7
            r0.<init>(r1, r5, r4)
            io.sentry.a r4 = new io.sentry.a
            r4.<init>((I4.C0095i) r0)
            r2.f18048d = r4
            java.lang.String r0 = "android:activity"
            r2.c(r3, r0)
        L_0x0167:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ScreenshotEventProcessor.c(io.sentry.M1, io.sentry.F):io.sentry.M1");
    }
}
