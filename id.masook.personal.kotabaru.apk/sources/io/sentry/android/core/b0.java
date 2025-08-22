package io.sentry.android.core;

import android.content.Intent;

public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f18406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f18407b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Intent f18408c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f18409d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f18410e;

    public /* synthetic */ b0(c0 c0Var, long j, Intent intent, String str, boolean z9) {
        this.f18406a = c0Var;
        this.f18407b = j;
        this.f18408c = intent;
        this.f18409d = str;
        this.f18410e = z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0053, code lost:
        r0 = r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r17 = this;
            r1 = r17
            r2 = 1
            io.sentry.android.core.c0 r3 = r1.f18406a
            io.sentry.e r4 = new io.sentry.e
            long r5 = r1.f18407b
            r4.<init>((long) r5)
            java.lang.String r0 = "system"
            r4.f18932e = r0
            java.lang.String r0 = "device.event"
            r4.f18934g = r0
            java.lang.String r5 = r1.f18409d
            if (r5 != 0) goto L_0x001a
            r0 = 0
            goto L_0x0054
        L_0x001a:
            int r0 = r5.length()
            char[] r6 = r3.f18417d
            int r7 = r6.length
            int r0 = r0 - r2
        L_0x0022:
            if (r0 < 0) goto L_0x0053
            char r8 = r5.charAt(r0)
            r9 = 46
            if (r8 != r9) goto L_0x0034
            java.lang.String r0 = new java.lang.String
            int r8 = r6.length
            int r8 = r8 - r7
            r0.<init>(r6, r7, r8)
            goto L_0x0054
        L_0x0034:
            if (r7 != 0) goto L_0x004c
            java.nio.charset.Charset r0 = io.sentry.util.j.f19469a
            java.lang.String r0 = "."
            int r0 = r5.lastIndexOf(r0)
            if (r0 < 0) goto L_0x0053
            int r6 = r5.length()
            int r0 = r0 + r2
            if (r6 <= r0) goto L_0x0053
            java.lang.String r0 = r5.substring(r0)
            goto L_0x0054
        L_0x004c:
            int r7 = r7 + -1
            r6[r7] = r8
            int r0 = r0 + -1
            goto L_0x0022
        L_0x0053:
            r0 = r5
        L_0x0054:
            if (r0 == 0) goto L_0x005b
            java.lang.String r6 = "action"
            r4.b(r0, r6)
        L_0x005b:
            android.content.Intent r6 = r1.f18408c
            boolean r0 = r1.f18410e
            io.sentry.android.core.SentryAndroidOptions r7 = r3.f18415b
            if (r0 == 0) goto L_0x007a
            java.lang.Float r0 = io.sentry.android.core.G.b(r6, r7)
            if (r0 == 0) goto L_0x006e
            java.lang.String r2 = "level"
            r4.b(r0, r2)
        L_0x006e:
            java.lang.Boolean r0 = io.sentry.android.core.G.d(r6, r7)
            if (r0 == 0) goto L_0x00c9
            java.lang.String r2 = "charging"
            r4.b(r0, r2)
            goto L_0x00c9
        L_0x007a:
            android.os.Bundle r8 = r6.getExtras()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            if (r8 == 0) goto L_0x00c9
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L_0x00c9
            java.util.Set r0 = r8.keySet()
            java.util.Iterator r10 = r0.iterator()
        L_0x0093:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x00c4
            java.lang.Object r0 = r10.next()
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r0 = r8.get(r11)     // Catch:{ all -> 0x00ae }
            if (r0 == 0) goto L_0x0093
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00ae }
            r9.put(r11, r0)     // Catch:{ all -> 0x00ae }
            goto L_0x0093
        L_0x00ae:
            r0 = move-exception
            io.sentry.ILogger r12 = r7.getLogger()
            io.sentry.S1 r13 = io.sentry.S1.ERROR
            java.lang.String r14 = "%s key of the %s action threw an error."
            r15 = 2
            java.lang.Object[] r15 = new java.lang.Object[r15]
            r16 = 0
            r15[r16] = r11
            r15[r2] = r5
            r12.m(r13, r0, r14, r15)
            goto L_0x0093
        L_0x00c4:
            java.lang.String r0 = "extras"
            r4.b(r9, r0)
        L_0x00c9:
            io.sentry.S1 r0 = io.sentry.S1.INFO
            r4.f18936i = r0
            io.sentry.F r0 = new io.sentry.F
            r0.<init>()
            java.lang.String r2 = "android:intent"
            r0.c(r6, r2)
            io.sentry.t1 r2 = r3.f18414a
            r2.c(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.b0.run():void");
    }
}
