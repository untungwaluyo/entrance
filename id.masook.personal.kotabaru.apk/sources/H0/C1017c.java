package h0;

import I8.v;
import I8.y;
import f0.C0894a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

/* renamed from: h0.c  reason: case insensitive filesystem */
public class C1017c implements C0894a {

    /* renamed from: a  reason: collision with root package name */
    public final v f16835a;

    /* renamed from: b  reason: collision with root package name */
    public final y f16836b;

    /* renamed from: c  reason: collision with root package name */
    public final C1015a f16837c = new C1015a(0);

    public C1017c(v vVar, y yVar) {
        k.f(vVar, "fileSystem");
        k.f(yVar, "path");
        this.f16835a = vVar;
        this.f16836b = yVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0077 A[SYNTHETIC, Splitter:B:30:0x0077] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0098 A[Catch:{ FileNotFoundException -> 0x0091 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009c A[Catch:{ FileNotFoundException -> 0x0091 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00c1 A[SYNTHETIC, Splitter:B:57:0x00c1] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object a(h0.C1017c r8, N7.c r9) {
        /*
            boolean r0 = r9 instanceof h0.C1016b
            if (r0 == 0) goto L_0x0013
            r0 = r9
            h0.b r0 = (h0.C1016b) r0
            int r1 = r0.f16834h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16834h = r1
            goto L_0x0018
        L_0x0013:
            h0.b r0 = new h0.b
            r0.<init>(r8, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f16832f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16834h
            j0.e r3 = j0.e.f19584a
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L_0x0049
            if (r2 == r4) goto L_0x003d
            if (r2 != r5) goto L_0x0035
            java.lang.Object r8 = r0.f16830d
            java.io.Closeable r8 = (java.io.Closeable) r8
            com.bumptech.glide.c.p(r9)     // Catch:{ all -> 0x0032 }
            goto L_0x00bf
        L_0x0032:
            r9 = move-exception
            goto L_0x00c7
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003d:
            I8.B r8 = r0.f16831e
            java.lang.Object r2 = r0.f16830d
            h0.c r2 = (h0.C1017c) r2
            com.bumptech.glide.c.p(r9)     // Catch:{ all -> 0x0047 }
            goto L_0x0075
        L_0x0047:
            r9 = move-exception
            goto L_0x0086
        L_0x0049:
            com.bumptech.glide.c.p(r9)
            h0.a r9 = r8.f16837c
            java.lang.Object r9 = r9.f16829a
            java.util.concurrent.atomic.AtomicBoolean r9 = (java.util.concurrent.atomic.AtomicBoolean) r9
            boolean r9 = r9.get()
            if (r9 != 0) goto L_0x00e2
            I8.v r9 = r8.f16835a     // Catch:{ FileNotFoundException -> 0x009d }
            I8.y r2 = r8.f16836b     // Catch:{ FileNotFoundException -> 0x009d }
            I8.G r9 = r9.r(r2)     // Catch:{ FileNotFoundException -> 0x009d }
            I8.B r9 = com.bumptech.glide.d.b(r9)     // Catch:{ FileNotFoundException -> 0x009d }
            r0.f16830d = r8     // Catch:{ all -> 0x0084 }
            r0.f16831e = r9     // Catch:{ all -> 0x0084 }
            r0.f16834h = r4     // Catch:{ all -> 0x0084 }
            j0.b r2 = r3.b(r9)     // Catch:{ all -> 0x0084 }
            if (r2 != r1) goto L_0x0071
            return r1
        L_0x0071:
            r7 = r2
            r2 = r8
            r8 = r9
            r9 = r7
        L_0x0075:
            if (r8 == 0) goto L_0x007d
            r8.close()     // Catch:{ all -> 0x007b }
            goto L_0x007d
        L_0x007b:
            r8 = move-exception
            goto L_0x0096
        L_0x007d:
            r8 = r6
            goto L_0x0096
        L_0x007f:
            r7 = r2
            r2 = r8
            r8 = r9
            r9 = r7
            goto L_0x0086
        L_0x0084:
            r2 = move-exception
            goto L_0x007f
        L_0x0086:
            if (r8 == 0) goto L_0x0094
            r8.close()     // Catch:{ all -> 0x008c }
            goto L_0x0094
        L_0x008c:
            r8 = move-exception
            android.support.v4.media.session.i.a(r9, r8)     // Catch:{ FileNotFoundException -> 0x0091 }
            goto L_0x0094
        L_0x0091:
            r8 = r2
            goto L_0x009e
        L_0x0094:
            r8 = r9
            r9 = r6
        L_0x0096:
            if (r8 != 0) goto L_0x009c
            kotlin.jvm.internal.k.c(r9)     // Catch:{ FileNotFoundException -> 0x0091 }
            goto L_0x00e1
        L_0x009c:
            throw r8     // Catch:{ FileNotFoundException -> 0x0091 }
        L_0x009d:
        L_0x009e:
            I8.v r9 = r8.f16835a
            I8.y r2 = r8.f16836b
            boolean r9 = r9.d(r2)
            if (r9 == 0) goto L_0x00db
            I8.v r8 = r8.f16835a
            I8.G r8 = r8.r(r2)
            I8.B r8 = com.bumptech.glide.d.b(r8)
            r0.f16830d = r8     // Catch:{ all -> 0x0032 }
            r0.f16831e = r6     // Catch:{ all -> 0x0032 }
            r0.f16834h = r5     // Catch:{ all -> 0x0032 }
            j0.b r9 = r3.b(r8)     // Catch:{ all -> 0x0032 }
            if (r9 != r1) goto L_0x00bf
            return r1
        L_0x00bf:
            if (r8 == 0) goto L_0x00d4
            r8.close()     // Catch:{ all -> 0x00c5 }
            goto L_0x00d4
        L_0x00c5:
            r6 = move-exception
            goto L_0x00d4
        L_0x00c7:
            if (r8 == 0) goto L_0x00d1
            r8.close()     // Catch:{ all -> 0x00cd }
            goto L_0x00d1
        L_0x00cd:
            r8 = move-exception
            android.support.v4.media.session.i.a(r9, r8)
        L_0x00d1:
            r7 = r6
            r6 = r9
            r9 = r7
        L_0x00d4:
            if (r6 != 0) goto L_0x00da
            kotlin.jvm.internal.k.c(r9)
            goto L_0x00e1
        L_0x00da:
            throw r6
        L_0x00db:
            j0.b r8 = new j0.b
            r8.<init>(r4)
            r9 = r8
        L_0x00e1:
            return r9
        L_0x00e2:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "This scope has already been closed."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1017c.a(h0.c, N7.c):java.lang.Object");
    }

    public final void close() {
        ((AtomicBoolean) this.f16837c.f16829a).set(true);
    }
}
