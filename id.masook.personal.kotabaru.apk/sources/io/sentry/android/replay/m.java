package io.sentry.android.replay;

import V7.p;
import android.graphics.Bitmap;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

public final class m extends l implements p {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Bitmap f18758h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ t f18759i;
    public final /* synthetic */ ReplayIntegration j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(Bitmap bitmap, t tVar, ReplayIntegration replayIntegration) {
        super(2);
        this.f18758h = bitmap;
        this.f18759i = tVar;
        this.j = replayIntegration;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0075, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0076, code lost:
        w.C1807a.d(r5, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0079, code lost:
        throw r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            io.sentry.android.replay.i r9 = (io.sentry.android.replay.i) r9
            java.lang.Number r10 = (java.lang.Number) r10
            long r0 = r10.longValue()
            java.lang.String r10 = "$this$onScreenshotRecorded"
            kotlin.jvm.internal.k.f(r9, r10)
            kotlin.jvm.internal.t r10 = r8.f18759i
            java.lang.Object r10 = r10.f20330a
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r2 = "bitmap"
            android.graphics.Bitmap r3 = r8.f18758h
            kotlin.jvm.internal.k.f(r3, r2)
            java.io.File r2 = r9.b()
            r4 = 0
            if (r2 == 0) goto L_0x007a
            boolean r2 = r3.isRecycled()
            if (r2 == 0) goto L_0x0028
            goto L_0x007a
        L_0x0028:
            java.io.File r2 = r9.b()
            if (r2 == 0) goto L_0x0031
            r2.mkdirs()
        L_0x0031:
            java.io.File r2 = new java.io.File
            java.io.File r5 = r9.b()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r0)
            java.lang.String r7 = ".jpg"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r2.<init>(r5, r6)
            r2.createNewFile()
            java.io.FileOutputStream r5 = new java.io.FileOutputStream
            r5.<init>(r2)
            android.graphics.Bitmap$CompressFormat r6 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ all -> 0x0073 }
            io.sentry.m2 r7 = r9.f18744a     // Catch:{ all -> 0x0073 }
            io.sentry.q2 r7 = r7.getSessionReplay()     // Catch:{ all -> 0x0073 }
            io.sentry.p2 r7 = r7.f19311e     // Catch:{ all -> 0x0073 }
            int r7 = r7.screenshotQuality     // Catch:{ all -> 0x0073 }
            r3.compress(r6, r7, r5)     // Catch:{ all -> 0x0073 }
            r5.flush()     // Catch:{ all -> 0x0073 }
            w.C1807a.d(r5, r4)
            io.sentry.android.replay.j r3 = new io.sentry.android.replay.j
            r3.<init>(r2, r0, r10)
            java.util.ArrayList r9 = r9.f18751h
            r9.add(r3)
            goto L_0x007a
        L_0x0073:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x0075 }
        L_0x0075:
            r10 = move-exception
            w.C1807a.d(r5, r9)
            throw r10
        L_0x007a:
            io.sentry.android.replay.ReplayIntegration r9 = r8.j
            io.sentry.android.replay.capture.n r10 = r9.f18649l
            boolean r10 = r10 instanceof io.sentry.android.replay.capture.q
            if (r10 == 0) goto L_0x00c2
            io.sentry.m2 r10 = r9.f18641c
            if (r10 == 0) goto L_0x00bc
            io.sentry.M r10 = r10.getConnectionStatusProvider()
            io.sentry.K r10 = r10.a()
            io.sentry.K r0 = io.sentry.K.DISCONNECTED
            if (r10 == r0) goto L_0x00b8
            io.sentry.t1 r10 = r9.f18642d
            r0 = 1
            if (r10 == 0) goto L_0x00a6
            io.sentry.transport.o r10 = r10.A()
            if (r10 == 0) goto L_0x00a6
            io.sentry.m r1 = io.sentry.C1226m.All
            boolean r10 = r10.b(r1)
            if (r10 != r0) goto L_0x00a6
            goto L_0x00b8
        L_0x00a6:
            io.sentry.t1 r10 = r9.f18642d
            if (r10 == 0) goto L_0x00c2
            io.sentry.transport.o r10 = r10.A()
            if (r10 == 0) goto L_0x00c2
            io.sentry.m r1 = io.sentry.C1226m.Replay
            boolean r10 = r10.b(r1)
            if (r10 != r0) goto L_0x00c2
        L_0x00b8:
            r9.x()
            goto L_0x00c2
        L_0x00bc:
            java.lang.String r9 = "options"
            kotlin.jvm.internal.k.m(r9)
            throw r4
        L_0x00c2:
            H7.r r9 = H7.r.f2055a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.m.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
