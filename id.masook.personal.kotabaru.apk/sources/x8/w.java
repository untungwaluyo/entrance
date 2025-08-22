package x8;

import I8.C0109i;
import I8.G;
import I8.I;
import java.util.TimeZone;
import r8.C1683e;

public final class w implements G {

    /* renamed from: a  reason: collision with root package name */
    public final long f24308a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f24309b;

    /* renamed from: c  reason: collision with root package name */
    public final C0109i f24310c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final C0109i f24311d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public boolean f24312e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ y f24313f;

    /* JADX WARNING: type inference failed for: r1v1, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [I8.i, java.lang.Object] */
    public w(y yVar, long j, boolean z9) {
        this.f24313f = yVar;
        this.f24308a = j;
        this.f24309b = z9;
    }

    public final I G() {
        return this.f24313f.j;
    }

    public final void close() {
        long j;
        y yVar = this.f24313f;
        synchronized (yVar) {
            this.f24312e = true;
            C0109i iVar = this.f24311d;
            j = iVar.f2893b;
            iVar.b();
            yVar.notifyAll();
        }
        if (j > 0) {
            TimeZone timeZone = C1683e.f22887a;
            this.f24313f.f24316b.p(j);
        }
        this.f24313f.a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002a A[Catch:{ all -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003d A[Catch:{ all -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0051 A[Catch:{ all -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0056 A[Catch:{ all -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b8 A[SYNTHETIC, Splitter:B:45:0x00b8] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00d6 A[SYNTHETIC, Splitter:B:57:0x00d6] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h(I8.C0109i r25, long r26) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            r2 = r26
            java.lang.String r4 = "sink"
            kotlin.jvm.internal.k.f(r0, r4)
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x00e8
        L_0x0011:
            x8.y r6 = r1.f24313f
            monitor-enter(r6)
            x8.q r7 = r6.f24316b     // Catch:{ all -> 0x0030 }
            r7.getClass()     // Catch:{ all -> 0x0030 }
            x8.v r7 = r6.f24323i     // Catch:{ all -> 0x0030 }
            boolean r8 = r7.f24306c     // Catch:{ all -> 0x0030 }
            r9 = 1
            if (r8 != 0) goto L_0x0027
            boolean r7 = r7.f24304a     // Catch:{ all -> 0x0030 }
            if (r7 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r7 = 0
            goto L_0x0028
        L_0x0027:
            r7 = 1
        L_0x0028:
            if (r7 == 0) goto L_0x0033
            x8.x r8 = r6.j     // Catch:{ all -> 0x0030 }
            r8.h()     // Catch:{ all -> 0x0030 }
            goto L_0x0033
        L_0x0030:
            r0 = move-exception
            goto L_0x00e6
        L_0x0033:
            x8.b r8 = r6.f()     // Catch:{ all -> 0x004e }
            if (r8 == 0) goto L_0x0051
            boolean r8 = r1.f24309b     // Catch:{ all -> 0x004e }
            if (r8 != 0) goto L_0x0051
            java.io.IOException r8 = r6.f24326m     // Catch:{ all -> 0x004e }
            if (r8 != 0) goto L_0x0052
            x8.D r8 = new x8.D     // Catch:{ all -> 0x004e }
            x8.b r11 = r6.f()     // Catch:{ all -> 0x004e }
            kotlin.jvm.internal.k.c(r11)     // Catch:{ all -> 0x004e }
            r8.<init>(r11)     // Catch:{ all -> 0x004e }
            goto L_0x0052
        L_0x004e:
            r0 = move-exception
            goto L_0x00de
        L_0x0051:
            r8 = 0
        L_0x0052:
            boolean r11 = r1.f24312e     // Catch:{ all -> 0x004e }
            if (r11 != 0) goto L_0x00d6
            I8.i r11 = r1.f24311d     // Catch:{ all -> 0x004e }
            long r12 = r11.f2893b     // Catch:{ all -> 0x004e }
            r14 = -1
            int r16 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r16 <= 0) goto L_0x00a9
            long r12 = java.lang.Math.min(r2, r12)     // Catch:{ all -> 0x004e }
            long r11 = r11.h(r0, r12)     // Catch:{ all -> 0x004e }
            i.F r9 = r6.f24317c     // Catch:{ all -> 0x004e }
            r21 = 2
            r19 = 0
            r16 = r9
            r17 = r11
            i.C1069F.c(r16, r17, r19, r21)     // Catch:{ all -> 0x004e }
            i.F r9 = r6.f24317c     // Catch:{ all -> 0x004e }
            long r4 = r9.b()     // Catch:{ all -> 0x004e }
            if (r8 != 0) goto L_0x00a3
            x8.q r9 = r6.f24316b     // Catch:{ all -> 0x004e }
            x8.C r9 = r9.f24278q     // Catch:{ all -> 0x004e }
            int r9 = r9.a()     // Catch:{ all -> 0x004e }
            int r9 = r9 / 2
            r22 = r11
            long r10 = (long) r9     // Catch:{ all -> 0x004e }
            int r9 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r9 < 0) goto L_0x00a5
            x8.q r9 = r6.f24316b     // Catch:{ all -> 0x004e }
            int r10 = r6.f24315a     // Catch:{ all -> 0x004e }
            r9.u(r10, r4)     // Catch:{ all -> 0x004e }
            i.F r9 = r6.f24317c     // Catch:{ all -> 0x004e }
            r21 = 1
            r17 = 0
            r16 = r9
            r19 = r4
            i.C1069F.c(r16, r17, r19, r21)     // Catch:{ all -> 0x004e }
            goto L_0x00a5
        L_0x00a3:
            r22 = r11
        L_0x00a5:
            r11 = r22
        L_0x00a7:
            r9 = 0
            goto L_0x00b6
        L_0x00a9:
            boolean r4 = r1.f24309b     // Catch:{ all -> 0x004e }
            if (r4 != 0) goto L_0x00b4
            if (r8 != 0) goto L_0x00b4
            r6.k()     // Catch:{ all -> 0x004e }
            r11 = r14
            goto L_0x00b6
        L_0x00b4:
            r11 = r14
            goto L_0x00a7
        L_0x00b6:
            if (r7 == 0) goto L_0x00bd
            x8.x r4 = r6.j     // Catch:{ all -> 0x0030 }
            r4.k()     // Catch:{ all -> 0x0030 }
        L_0x00bd:
            monitor-exit(r6)
            x8.y r4 = r1.f24313f
            x8.q r4 = r4.f24316b
            x8.c r4 = r4.f24277p
            r4.getClass()
            if (r9 == 0) goto L_0x00cd
            r4 = 0
            goto L_0x0011
        L_0x00cd:
            int r0 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r0 == 0) goto L_0x00d2
            return r11
        L_0x00d2:
            if (r8 != 0) goto L_0x00d5
            return r14
        L_0x00d5:
            throw r8
        L_0x00d6:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x004e }
            java.lang.String r2 = "stream closed"
            r0.<init>(r2)     // Catch:{ all -> 0x004e }
            throw r0     // Catch:{ all -> 0x004e }
        L_0x00de:
            if (r7 == 0) goto L_0x00e5
            x8.x r2 = r6.j     // Catch:{ all -> 0x0030 }
            r2.k()     // Catch:{ all -> 0x0030 }
        L_0x00e5:
            throw r0     // Catch:{ all -> 0x0030 }
        L_0x00e6:
            monitor-exit(r6)
            throw r0
        L_0x00e8:
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r0 = A1.c.h(r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.w.h(I8.i, long):long");
    }
}
