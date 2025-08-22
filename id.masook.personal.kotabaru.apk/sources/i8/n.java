package I8;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

public final class n implements G {

    /* renamed from: a  reason: collision with root package name */
    public final u f2901a;

    /* renamed from: b  reason: collision with root package name */
    public long f2902b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2903c;

    public n(u uVar, long j) {
        k.f(uVar, "fileHandle");
        this.f2901a = uVar;
        this.f2902b = j;
    }

    public final I G() {
        return I.f2865d;
    }

    public final void close() {
        if (!this.f2903c) {
            this.f2903c = true;
            u uVar = this.f2901a;
            ReentrantLock reentrantLock = uVar.f2920d;
            reentrantLock.lock();
            try {
                int i6 = uVar.f2919c - 1;
                uVar.f2919c = i6;
                if (i6 != 0 || !uVar.f2918b) {
                    reentrantLock.unlock();
                    return;
                }
                synchronized (uVar) {
                    uVar.f2921e.close();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0083, code lost:
        r7 = r7 - r5;
        r2 = -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h(I8.C0109i r17, long r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            java.lang.String r4 = "sink"
            kotlin.jvm.internal.k.f(r0, r4)
            boolean r4 = r1.f2903c
            if (r4 != 0) goto L_0x00a0
            I8.u r4 = r1.f2901a
            long r5 = r1.f2902b
            r4.getClass()
            r7 = 0
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 < 0) goto L_0x0090
            long r2 = r2 + r5
            r7 = r5
        L_0x001e:
            int r11 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r11 >= 0) goto L_0x0083
            r11 = 1
            I8.C r11 = r0.E0(r11)
            byte[] r12 = r11.f2853a
            int r13 = r11.f2855c
            long r14 = r2 - r7
            int r9 = 8192 - r13
            long r9 = (long) r9
            long r9 = java.lang.Math.min(r14, r9)
            int r10 = (int) r9
            monitor-enter(r4)
            java.lang.String r9 = "array"
            kotlin.jvm.internal.k.f(r12, r9)     // Catch:{ all -> 0x0056 }
            java.io.RandomAccessFile r9 = r4.f2921e     // Catch:{ all -> 0x0056 }
            r9.seek(r7)     // Catch:{ all -> 0x0056 }
            r9 = 0
        L_0x0041:
            if (r9 >= r10) goto L_0x0058
            java.io.RandomAccessFile r15 = r4.f2921e     // Catch:{ all -> 0x0056 }
            int r14 = r10 - r9
            int r14 = r15.read(r12, r13, r14)     // Catch:{ all -> 0x0056 }
            r15 = -1
            if (r14 != r15) goto L_0x0054
            if (r9 != 0) goto L_0x0058
            monitor-exit(r4)
            r9 = -1
        L_0x0052:
            r10 = -1
            goto L_0x005a
        L_0x0054:
            int r9 = r9 + r14
            goto L_0x0041
        L_0x0056:
            r0 = move-exception
            goto L_0x0081
        L_0x0058:
            monitor-exit(r4)
            goto L_0x0052
        L_0x005a:
            if (r9 != r10) goto L_0x0074
            int r2 = r11.f2854b
            int r3 = r11.f2855c
            if (r2 != r3) goto L_0x006b
            I8.C r2 = r11.a()
            r0.f2892a = r2
            I8.D.a(r11)
        L_0x006b:
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto L_0x0083
            r2 = -1
            r7 = -1
            goto L_0x0086
        L_0x0074:
            int r10 = r11.f2855c
            int r10 = r10 + r9
            r11.f2855c = r10
            long r9 = (long) r9
            long r7 = r7 + r9
            long r11 = r0.f2893b
            long r11 = r11 + r9
            r0.f2893b = r11
            goto L_0x001e
        L_0x0081:
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            throw r0
        L_0x0083:
            long r7 = r7 - r5
            r2 = -1
        L_0x0086:
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x008f
            long r2 = r1.f2902b
            long r2 = r2 + r7
            r1.f2902b = r2
        L_0x008f:
            return r7
        L_0x0090:
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r0 = A1.c.h(r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L_0x00a0:
            java.lang.String r0 = "closed"
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.n.h(I8.i, long):long");
    }
}
