package h0;

/* renamed from: h0.k  reason: case insensitive filesystem */
public final class C1025k extends C1017c {
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008f A[SYNTHETIC, Splitter:B:28:0x008f] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b2 A[SYNTHETIC, Splitter:B:45:0x00b2] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c0 A[SYNTHETIC, Splitter:B:53:0x00c0] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.lang.Object r10, N7.c r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof h0.C1024j
            if (r0 == 0) goto L_0x0013
            r0 = r11
            h0.j r0 = (h0.C1024j) r0
            int r1 = r0.f16870i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16870i = r1
            goto L_0x0018
        L_0x0013:
            h0.j r0 = new h0.j
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f16868g
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16870i
            H7.r r3 = H7.r.f2055a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            I8.A r10 = r0.f16867f
            I8.u r1 = r0.f16866e
            I8.u r0 = r0.f16865d
            com.bumptech.glide.c.p(r11)     // Catch:{ all -> 0x0030 }
            goto L_0x008a
        L_0x0030:
            r11 = move-exception
            goto L_0x009f
        L_0x0033:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003b:
            com.bumptech.glide.c.p(r11)
            h0.a r11 = r9.f16837c
            java.lang.Object r11 = r11.f16829a
            java.util.concurrent.atomic.AtomicBoolean r11 = (java.util.concurrent.atomic.AtomicBoolean) r11
            boolean r11 = r11.get()
            if (r11 != 0) goto L_0x00d5
            I8.v r11 = r9.f16835a
            r11.getClass()
            I8.y r2 = r9.f16836b
            java.lang.String r6 = "file"
            kotlin.jvm.internal.k.f(r2, r6)
            r11.getClass()
            java.lang.String r11 = "file"
            kotlin.jvm.internal.k.f(r2, r11)
            I8.u r11 = new I8.u
            java.io.RandomAccessFile r6 = new java.io.RandomAccessFile
            java.io.File r2 = r2.f()
            java.lang.String r7 = "rw"
            r6.<init>(r2, r7)
            r2 = 1
            r11.<init>(r2, r6)
            I8.m r2 = I8.u.a(r11)     // Catch:{ all -> 0x00be }
            I8.A r2 = com.bumptech.glide.d.a(r2)     // Catch:{ all -> 0x00be }
            j0.e r6 = j0.e.f19584a     // Catch:{ all -> 0x009d }
            r0.f16865d = r11     // Catch:{ all -> 0x009d }
            r0.f16866e = r11     // Catch:{ all -> 0x009d }
            r0.f16867f = r2     // Catch:{ all -> 0x009d }
            r0.f16870i = r4     // Catch:{ all -> 0x009d }
            r6.c(r10, r2)     // Catch:{ all -> 0x009d }
            if (r3 != r1) goto L_0x0087
            return r1
        L_0x0087:
            r0 = r11
            r1 = r0
            r10 = r2
        L_0x008a:
            r1.flush()     // Catch:{ all -> 0x0030 }
            if (r10 == 0) goto L_0x0095
            r10.close()     // Catch:{ all -> 0x0093 }
            goto L_0x0095
        L_0x0093:
            r10 = move-exception
            goto L_0x0096
        L_0x0095:
            r10 = r5
        L_0x0096:
            r11 = r0
            r0 = r3
            goto L_0x00b0
        L_0x0099:
            r0 = r11
            r11 = r10
            r10 = r2
            goto L_0x009f
        L_0x009d:
            r10 = move-exception
            goto L_0x0099
        L_0x009f:
            if (r10 == 0) goto L_0x00ad
            r10.close()     // Catch:{ all -> 0x00a5 }
            goto L_0x00ad
        L_0x00a5:
            r10 = move-exception
            android.support.v4.media.session.i.a(r11, r10)     // Catch:{ all -> 0x00aa }
            goto L_0x00ad
        L_0x00aa:
            r10 = move-exception
            r11 = r0
            goto L_0x00c1
        L_0x00ad:
            r10 = r11
            r11 = r0
            r0 = r5
        L_0x00b0:
            if (r10 != 0) goto L_0x00c0
            kotlin.jvm.internal.k.c(r0)     // Catch:{ all -> 0x00be }
            if (r11 == 0) goto L_0x00bc
            r11.close()     // Catch:{ all -> 0x00bb }
            goto L_0x00bc
        L_0x00bb:
            r5 = move-exception
        L_0x00bc:
            r10 = r3
            goto L_0x00ce
        L_0x00be:
            r10 = move-exception
            goto L_0x00c1
        L_0x00c0:
            throw r10     // Catch:{ all -> 0x00be }
        L_0x00c1:
            if (r11 == 0) goto L_0x00cb
            r11.close()     // Catch:{ all -> 0x00c7 }
            goto L_0x00cb
        L_0x00c7:
            r11 = move-exception
            android.support.v4.media.session.i.a(r10, r11)
        L_0x00cb:
            r8 = r5
            r5 = r10
            r10 = r8
        L_0x00ce:
            if (r5 != 0) goto L_0x00d4
            kotlin.jvm.internal.k.c(r10)
            return r3
        L_0x00d4:
            throw r5
        L_0x00d5:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "This scope has already been closed."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1025k.b(java.lang.Object, N7.c):java.lang.Object");
    }
}
