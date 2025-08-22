package com.facetec.sdk;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public final class qq {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f12895b = new String[0];

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f12896c = {42};

    /* renamed from: d  reason: collision with root package name */
    private static final qq f12897d = new qq();

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f12898e = {"*"};

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f12899a = new AtomicBoolean(false);

    /* renamed from: g  reason: collision with root package name */
    private byte[] f12900g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f12901h;

    /* renamed from: i  reason: collision with root package name */
    private final CountDownLatch f12902i = new CountDownLatch(1);

    public static qq b() {
        return f12897d;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00d5 A[LOOP:4: B:71:0x00d5->B:76:0x00e3, LOOP_START, PHI: r1 
      PHI: (r1v2 int) = (r1v0 int), (r1v3 int) binds: [B:70:0x00d3, B:76:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00f5  */
    public final java.lang.String[] d(java.lang.String[] r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f12899a
            boolean r0 = r0.get()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x007d
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f12899a
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L_0x007d
            r0 = 0
        L_0x0013:
            java.lang.Class<com.facetec.sdk.qq> r3 = com.facetec.sdk.qq.class
            java.lang.String r4 = "publicsuffixes.gz"
            java.io.InputStream r3 = r3.getResourceAsStream(r4)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            if (r3 == 0) goto L_0x0057
            com.facetec.sdk.rg r4 = new com.facetec.sdk.rg     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            com.facetec.sdk.rq r3 = com.facetec.sdk.rl.b((java.io.InputStream) r3)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            r4.<init>(r3)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            com.facetec.sdk.qy r3 = com.facetec.sdk.rl.c((com.facetec.sdk.rq) r4)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            int r4 = r3.g()     // Catch:{ all -> 0x0052 }
            byte[] r4 = new byte[r4]     // Catch:{ all -> 0x0052 }
            r3.a((byte[]) r4)     // Catch:{ all -> 0x0052 }
            int r5 = r3.g()     // Catch:{ all -> 0x0052 }
            byte[] r5 = new byte[r5]     // Catch:{ all -> 0x0052 }
            r3.a((byte[]) r5)     // Catch:{ all -> 0x0052 }
            com.facetec.sdk.or.b((java.io.Closeable) r3)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            monitor-enter(r8)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            r8.f12901h = r4     // Catch:{ all -> 0x004f }
            r8.f12900g = r5     // Catch:{ all -> 0x004f }
            monitor-exit(r8)     // Catch:{ all -> 0x004f }
            java.util.concurrent.CountDownLatch r3 = r8.f12902i     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            r3.countDown()     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            goto L_0x0057
        L_0x004b:
            r9 = move-exception
            goto L_0x0073
        L_0x004d:
            r3 = move-exception
            goto L_0x0061
        L_0x004f:
            r3 = move-exception
            monitor-exit(r8)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            throw r3     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
        L_0x0052:
            r4 = move-exception
            com.facetec.sdk.or.b((java.io.Closeable) r3)     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
            throw r4     // Catch:{ InterruptedIOException -> 0x006e, IOException -> 0x004d }
        L_0x0057:
            if (r0 == 0) goto L_0x008a
        L_0x0059:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L_0x008a
        L_0x0061:
            com.facetec.sdk.qp r4 = com.facetec.sdk.qp.f()     // Catch:{ all -> 0x004b }
            java.lang.String r5 = "Failed to read public suffix list"
            r6 = 5
            r4.a(r6, r5, r3)     // Catch:{ all -> 0x004b }
            if (r0 == 0) goto L_0x008a
            goto L_0x0059
        L_0x006e:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x004b }
            r0 = 1
            goto L_0x0013
        L_0x0073:
            if (r0 == 0) goto L_0x007c
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x007c:
            throw r9
        L_0x007d:
            java.util.concurrent.CountDownLatch r0 = r8.f12902i     // Catch:{ InterruptedException -> 0x0083 }
            r0.await()     // Catch:{ InterruptedException -> 0x0083 }
            goto L_0x008a
        L_0x0083:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x008a:
            monitor-enter(r8)
            byte[] r0 = r8.f12901h     // Catch:{ all -> 0x0118 }
            if (r0 == 0) goto L_0x011a
            monitor-exit(r8)     // Catch:{ all -> 0x0118 }
            int r0 = r9.length
            byte[][] r3 = new byte[r0][]
            r4 = 0
        L_0x0094:
            int r5 = r9.length
            if (r4 >= r5) goto L_0x00a4
            r5 = r9[r4]
            java.nio.charset.Charset r6 = com.facetec.sdk.or.f12339c
            byte[] r5 = r5.getBytes(r6)
            r3[r4] = r5
            int r4 = r4 + 1
            goto L_0x0094
        L_0x00a4:
            r9 = 0
        L_0x00a5:
            r4 = 0
            if (r9 >= r0) goto L_0x00b4
            byte[] r5 = r8.f12901h
            java.lang.String r5 = d(r5, r3, r9)
            if (r5 == 0) goto L_0x00b1
            goto L_0x00b5
        L_0x00b1:
            int r9 = r9 + 1
            goto L_0x00a5
        L_0x00b4:
            r5 = r4
        L_0x00b5:
            if (r0 <= r2) goto L_0x00d2
            java.lang.Object r9 = r3.clone()
            byte[][] r9 = (byte[][]) r9
            r6 = 0
        L_0x00be:
            int r7 = r9.length
            int r7 = r7 - r2
            if (r6 >= r7) goto L_0x00d2
            byte[] r7 = f12896c
            r9[r6] = r7
            byte[] r7 = r8.f12901h
            java.lang.String r7 = d(r7, r9, r6)
            if (r7 == 0) goto L_0x00cf
            goto L_0x00d3
        L_0x00cf:
            int r6 = r6 + 1
            goto L_0x00be
        L_0x00d2:
            r7 = r4
        L_0x00d3:
            if (r7 == 0) goto L_0x00e6
        L_0x00d5:
            int r9 = r0 + -1
            if (r1 >= r9) goto L_0x00e6
            byte[] r9 = r8.f12900g
            java.lang.String r9 = d(r9, r3, r1)
            if (r9 == 0) goto L_0x00e3
            r4 = r9
            goto L_0x00e6
        L_0x00e3:
            int r1 = r1 + 1
            goto L_0x00d5
        L_0x00e6:
            if (r4 == 0) goto L_0x00f5
            java.lang.String r9 = "!"
            java.lang.String r9 = r9.concat(r4)
            java.lang.String r0 = "\\."
            java.lang.String[] r9 = r9.split(r0)
            return r9
        L_0x00f5:
            if (r5 != 0) goto L_0x00fc
            if (r7 != 0) goto L_0x00fc
            java.lang.String[] r9 = f12898e
            return r9
        L_0x00fc:
            if (r5 == 0) goto L_0x0105
            java.lang.String r9 = "\\."
            java.lang.String[] r9 = r5.split(r9)
            goto L_0x0107
        L_0x0105:
            java.lang.String[] r9 = f12895b
        L_0x0107:
            if (r7 == 0) goto L_0x0110
            java.lang.String r0 = "\\."
            java.lang.String[] r0 = r7.split(r0)
            goto L_0x0112
        L_0x0110:
            java.lang.String[] r0 = f12895b
        L_0x0112:
            int r1 = r9.length
            int r2 = r0.length
            if (r1 <= r2) goto L_0x0117
            return r9
        L_0x0117:
            return r0
        L_0x0118:
            r9 = move-exception
            goto L_0x0122
        L_0x011a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0118 }
            java.lang.String r0 = "Unable to load publicsuffixes.gz resource from the classpath."
            r9.<init>(r0)     // Catch:{ all -> 0x0118 }
            throw r9     // Catch:{ all -> 0x0118 }
        L_0x0122:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qq.d(java.lang.String[]):java.lang.String[]");
    }

    private static String d(byte[] bArr, byte[][] bArr2, int i6) {
        int i9;
        boolean z9;
        byte b9;
        int i10;
        byte[] bArr3 = bArr;
        byte[][] bArr4 = bArr2;
        int length = bArr3.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = (i11 + length) / 2;
            while (i12 >= 0 && bArr3[i12] != 10) {
                i12--;
            }
            int i13 = i12 + 1;
            int i14 = 1;
            while (true) {
                i9 = i13 + i14;
                if (bArr3[i9] == 10) {
                    break;
                }
                i14++;
            }
            int i15 = i9 - i13;
            int i16 = i6;
            boolean z10 = false;
            int i17 = 0;
            int i18 = 0;
            while (true) {
                if (z10) {
                    b9 = 46;
                    z9 = false;
                } else {
                    z9 = z10;
                    b9 = bArr4[i16][i17] & 255;
                }
                i10 = b9 - (bArr3[i13 + i18] & 255);
                if (i10 != 0) {
                    break;
                }
                i18++;
                i17++;
                if (i18 == i15) {
                    break;
                } else if (bArr4[i16].length == i17) {
                    if (i16 == bArr4.length - 1) {
                        break;
                    }
                    i16++;
                    z10 = true;
                    i17 = -1;
                } else {
                    z10 = z9;
                }
            }
            if (i10 >= 0) {
                if (i10 <= 0) {
                    int i19 = i15 - i18;
                    int length2 = bArr4[i16].length - i17;
                    while (true) {
                        i16++;
                        if (i16 >= bArr4.length) {
                            break;
                        }
                        length2 += bArr4[i16].length;
                    }
                    if (length2 >= i19) {
                        if (length2 <= i19) {
                            return new String(bArr3, i13, i15, or.f12339c);
                        }
                    }
                }
                i11 = i9 + 1;
            }
            length = i12;
        }
        return null;
    }
}
