package h0;

import I8.v;
import I8.y;
import f0.C0894a;
import f0.W;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import n8.C1472d;
import n8.C1473e;

/* renamed from: h0.i  reason: case insensitive filesystem */
public final class C1023i implements C0894a {

    /* renamed from: a  reason: collision with root package name */
    public final v f16859a;

    /* renamed from: b  reason: collision with root package name */
    public final y f16860b;

    /* renamed from: c  reason: collision with root package name */
    public final W f16861c;

    /* renamed from: d  reason: collision with root package name */
    public final C1019e f16862d;

    /* renamed from: e  reason: collision with root package name */
    public final C1015a f16863e = new C1015a(0);

    /* renamed from: f  reason: collision with root package name */
    public final C1472d f16864f = C1473e.a();

    public C1023i(v vVar, y yVar, W w7, C1019e eVar) {
        k.f(vVar, "fileSystem");
        k.f(yVar, "path");
        k.f(w7, "coordinator");
        this.f16859a = vVar;
        this.f16860b = yVar;
        this.f16861c = w7;
        this.f16862d = eVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007f, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x008b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        android.support.v4.media.session.i.a(r10, r1);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:33:0x007e, B:38:0x0087] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007e A[SYNTHETIC, Splitter:B:33:0x007e] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(M4.H r9, N7.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof h0.C1021g
            if (r0 == 0) goto L_0x0013
            r0 = r10
            h0.g r0 = (h0.C1021g) r0
            int r1 = r0.f16852i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16852i = r1
            goto L_0x0018
        L_0x0013:
            h0.g r0 = new h0.g
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f16850g
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16852i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            boolean r9 = r0.f16849f
            h0.c r1 = r0.f16848e
            h0.i r0 = r0.f16847d
            com.bumptech.glide.c.p(r10)     // Catch:{ all -> 0x002e }
            goto L_0x006e
        L_0x002e:
            r10 = move-exception
            goto L_0x0087
        L_0x0030:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0038:
            com.bumptech.glide.c.p(r10)
            h0.a r10 = r8.f16863e
            java.lang.Object r10 = r10.f16829a
            java.util.concurrent.atomic.AtomicBoolean r10 = (java.util.concurrent.atomic.AtomicBoolean) r10
            boolean r10 = r10.get()
            if (r10 != 0) goto L_0x009f
            n8.d r10 = r8.f16864f
            boolean r10 = r10.f()
            h0.c r2 = new h0.c     // Catch:{ all -> 0x0095 }
            I8.v r5 = r8.f16859a     // Catch:{ all -> 0x0095 }
            I8.y r6 = r8.f16860b     // Catch:{ all -> 0x0095 }
            r2.<init>(r5, r6)     // Catch:{ all -> 0x0095 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r10)     // Catch:{ all -> 0x0081 }
            r0.f16847d = r8     // Catch:{ all -> 0x0081 }
            r0.f16848e = r2     // Catch:{ all -> 0x0081 }
            r0.f16849f = r10     // Catch:{ all -> 0x0081 }
            r0.f16852i = r4     // Catch:{ all -> 0x0081 }
            java.lang.Object r9 = r9.a(r2, r5, r0)     // Catch:{ all -> 0x0081 }
            if (r9 != r1) goto L_0x0069
            return r1
        L_0x0069:
            r0 = r8
            r1 = r2
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x006e:
            r1.close()     // Catch:{ all -> 0x0073 }
            r1 = r3
            goto L_0x0074
        L_0x0073:
            r1 = move-exception
        L_0x0074:
            if (r1 != 0) goto L_0x007e
            if (r9 == 0) goto L_0x007d
            n8.d r9 = r0.f16864f
            r9.a(r3)
        L_0x007d:
            return r10
        L_0x007e:
            throw r1     // Catch:{ all -> 0x007f }
        L_0x007f:
            r10 = move-exception
            goto L_0x0097
        L_0x0081:
            r9 = move-exception
            r0 = r8
            r1 = r2
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x0087:
            r1.close()     // Catch:{ all -> 0x008b }
            goto L_0x008f
        L_0x008b:
            r1 = move-exception
            android.support.v4.media.session.i.a(r10, r1)     // Catch:{ all -> 0x007f }
        L_0x008f:
            throw r10     // Catch:{ all -> 0x007f }
        L_0x0090:
            r0 = r8
            r7 = r10
            r10 = r9
            r9 = r7
            goto L_0x0097
        L_0x0095:
            r9 = move-exception
            goto L_0x0090
        L_0x0097:
            if (r9 == 0) goto L_0x009e
            n8.d r9 = r0.f16864f
            r9.a(r3)
        L_0x009e:
            throw r10
        L_0x009f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "StorageConnection has already been disposed."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1023i.a(M4.H, N7.c):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v27, resolved type: n8.d} */
    /* JADX WARNING: type inference failed for: r5v5, types: [V7.p] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x00fa */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00af A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00bb A[SYNTHETIC, Splitter:B:42:0x00bb] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d8 A[SYNTHETIC, Splitter:B:52:0x00d8] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(f0.L r10, N7.c r11) {
        /*
            r9 = this;
            java.lang.String r0 = ".tmp"
            boolean r1 = r11 instanceof h0.C1022h
            if (r1 == 0) goto L_0x0015
            r1 = r11
            h0.h r1 = (h0.C1022h) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.j = r2
            goto L_0x001a
        L_0x0015:
            h0.h r1 = new h0.h
            r1.<init>(r9, r11)
        L_0x001a:
            java.lang.Object r11 = r1.f16857h
            M7.a r2 = M7.a.f4149a
            int r3 = r1.j
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L_0x0057
            if (r3 == r5) goto L_0x0045
            if (r3 != r4) goto L_0x003d
            java.lang.Object r10 = r1.f16856g
            f0.a r10 = (f0.C0894a) r10
            I8.y r0 = r1.f16855f
            java.lang.Object r2 = r1.f16854e
            n8.a r2 = (n8.C1469a) r2
            h0.i r1 = r1.f16853d
            com.bumptech.glide.c.p(r11)     // Catch:{ all -> 0x003a }
            goto L_0x00b3
        L_0x003a:
            r11 = move-exception
            goto L_0x00de
        L_0x003d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0045:
            java.lang.Object r10 = r1.f16856g
            n8.a r10 = (n8.C1469a) r10
            I8.y r3 = r1.f16855f
            java.lang.Object r5 = r1.f16854e
            V7.p r5 = (V7.p) r5
            h0.i r7 = r1.f16853d
            com.bumptech.glide.c.p(r11)
            r11 = r10
            r10 = r5
            goto L_0x0087
        L_0x0057:
            com.bumptech.glide.c.p(r11)
            h0.a r11 = r9.f16863e
            java.lang.Object r11 = r11.f16829a
            java.util.concurrent.atomic.AtomicBoolean r11 = (java.util.concurrent.atomic.AtomicBoolean) r11
            boolean r11 = r11.get()
            if (r11 != 0) goto L_0x0107
            I8.y r11 = r9.f16860b
            I8.y r3 = r11.c()
            if (r3 == 0) goto L_0x00ff
            I8.v r11 = r9.f16859a
            r11.a(r3)
            r1.f16853d = r9
            r1.f16854e = r10
            r1.f16855f = r3
            n8.d r11 = r9.f16864f
            r1.f16856g = r11
            r1.j = r5
            java.lang.Object r5 = r11.b(r1)
            if (r5 != r2) goto L_0x0086
            return r2
        L_0x0086:
            r7 = r9
        L_0x0087:
            I8.y r5 = r7.f16860b     // Catch:{ all -> 0x00e7 }
            I8.v r8 = r7.f16859a
            java.lang.String r5 = r5.b()     // Catch:{ all -> 0x00e7 }
            java.lang.String r0 = r5.concat(r0)     // Catch:{ all -> 0x00e7 }
            I8.y r0 = r3.e(r0)     // Catch:{ all -> 0x00e7 }
            r8.c(r0)     // Catch:{ IOException -> 0x00e9 }
            h0.k r3 = new h0.k     // Catch:{ IOException -> 0x00e9 }
            r3.<init>(r8, r0)     // Catch:{ IOException -> 0x00e9 }
            r1.f16853d = r7     // Catch:{ all -> 0x00d9 }
            r1.f16854e = r11     // Catch:{ all -> 0x00d9 }
            r1.f16855f = r0     // Catch:{ all -> 0x00d9 }
            r1.f16856g = r3     // Catch:{ all -> 0x00d9 }
            r1.j = r4     // Catch:{ all -> 0x00d9 }
            java.lang.Object r10 = r10.invoke(r3, r1)     // Catch:{ all -> 0x00d9 }
            if (r10 != r2) goto L_0x00b0
            return r2
        L_0x00b0:
            r2 = r11
            r10 = r3
            r1 = r7
        L_0x00b3:
            r10.close()     // Catch:{ all -> 0x00b8 }
            r10 = r6
            goto L_0x00b9
        L_0x00b8:
            r10 = move-exception
        L_0x00b9:
            if (r10 != 0) goto L_0x00d8
            I8.v r10 = r1.f16859a     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
            boolean r10 = r10.d(r0)     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
            if (r10 == 0) goto L_0x00d2
            I8.v r10 = r1.f16859a     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
            I8.y r11 = r1.f16860b     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
            r10.p(r0, r11)     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
            goto L_0x00d2
        L_0x00cb:
            r10 = move-exception
            r11 = r2
            goto L_0x00fb
        L_0x00ce:
            r10 = move-exception
            r7 = r1
            r11 = r2
            goto L_0x00ea
        L_0x00d2:
            r2.a(r6)
            H7.r r10 = H7.r.f2055a
            return r10
        L_0x00d8:
            throw r10     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
        L_0x00d9:
            r10 = move-exception
            r2 = r11
            r1 = r7
            r11 = r10
            r10 = r3
        L_0x00de:
            r10.close()     // Catch:{ all -> 0x00e2 }
            goto L_0x00e6
        L_0x00e2:
            r10 = move-exception
            android.support.v4.media.session.i.a(r11, r10)     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
        L_0x00e6:
            throw r11     // Catch:{ IOException -> 0x00ce, all -> 0x00cb }
        L_0x00e7:
            r10 = move-exception
            goto L_0x00fb
        L_0x00e9:
            r10 = move-exception
        L_0x00ea:
            I8.v r1 = r7.f16859a     // Catch:{ all -> 0x00e7 }
            boolean r1 = r1.d(r0)     // Catch:{ all -> 0x00e7 }
            if (r1 == 0) goto L_0x00fa
            I8.v r1 = r7.f16859a     // Catch:{ IOException -> 0x00fa }
            r1.getClass()     // Catch:{ IOException -> 0x00fa }
            r1.c(r0)     // Catch:{ IOException -> 0x00fa }
        L_0x00fa:
            throw r10     // Catch:{ all -> 0x00e7 }
        L_0x00fb:
            r11.a(r6)
            throw r10
        L_0x00ff:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "must have a parent path"
            r10.<init>(r11)
            throw r10
        L_0x0107:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "StorageConnection has already been disposed."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1023i.b(f0.L, N7.c):java.lang.Object");
    }

    public final void close() {
        ((AtomicBoolean) this.f16863e.f16829a).set(true);
        this.f16862d.invoke();
    }
}
