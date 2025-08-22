package f0;

import kotlin.jvm.internal.q;
import kotlin.jvm.internal.t;
import n8.C1469a;

/* renamed from: f0.k  reason: case insensitive filesystem */
public final class C0904k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1469a f16054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f16055b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f16056c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ M f16057d;

    public C0904k(C1469a aVar, q qVar, t tVar, M m4) {
        this.f16054a = aVar;
        this.f16055b = qVar;
        this.f16056c = tVar;
        this.f16057d = m4;
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [V7.p] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0094 A[Catch:{ all -> 0x00d2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b4 A[Catch:{ all -> 0x0054 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00cb A[Catch:{ all -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(f0.C0900g r11, N7.c r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof f0.C0903j
            if (r0 == 0) goto L_0x0013
            r0 = r12
            f0.j r0 = (f0.C0903j) r0
            int r1 = r0.f16053k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16053k = r1
            goto L_0x0018
        L_0x0013:
            f0.j r0 = new f0.j
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f16052i
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16053k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0070
            if (r2 == r5) goto L_0x0058
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r11 = r0.f16049f
            java.lang.Object r1 = r0.f16048e
            kotlin.jvm.internal.t r1 = (kotlin.jvm.internal.t) r1
            java.lang.Object r0 = r0.f16047d
            n8.a r0 = (n8.C1469a) r0
            com.bumptech.glide.c.p(r12)     // Catch:{ all -> 0x0039 }
            goto L_0x00c7
        L_0x0039:
            r11 = move-exception
            goto L_0x00dd
        L_0x003c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0044:
            java.lang.Object r11 = r0.f16049f
            f0.M r11 = (f0.M) r11
            java.lang.Object r2 = r0.f16048e
            kotlin.jvm.internal.t r2 = (kotlin.jvm.internal.t) r2
            java.lang.Object r4 = r0.f16047d
            n8.a r4 = (n8.C1469a) r4
            com.bumptech.glide.c.p(r12)     // Catch:{ all -> 0x0054 }
            goto L_0x00ac
        L_0x0054:
            r11 = move-exception
            r0 = r4
            goto L_0x00dd
        L_0x0058:
            f0.M r11 = r0.f16051h
            kotlin.jvm.internal.t r2 = r0.f16050g
            java.lang.Object r5 = r0.f16049f
            kotlin.jvm.internal.q r5 = (kotlin.jvm.internal.q) r5
            java.lang.Object r7 = r0.f16048e
            n8.a r7 = (n8.C1469a) r7
            java.lang.Object r8 = r0.f16047d
            V7.p r8 = (V7.p) r8
            com.bumptech.glide.c.p(r12)
            r12 = r7
            r9 = r8
            r8 = r11
            r11 = r9
            goto L_0x0090
        L_0x0070:
            com.bumptech.glide.c.p(r12)
            r0.f16047d = r11
            n8.a r12 = r10.f16054a
            r0.f16048e = r12
            kotlin.jvm.internal.q r2 = r10.f16055b
            r0.f16049f = r2
            kotlin.jvm.internal.t r7 = r10.f16056c
            r0.f16050g = r7
            f0.M r8 = r10.f16057d
            r0.f16051h = r8
            r0.f16053k = r5
            java.lang.Object r5 = r12.b(r0)
            if (r5 != r1) goto L_0x008e
            return r1
        L_0x008e:
            r5 = r2
            r2 = r7
        L_0x0090:
            boolean r5 = r5.f20327a     // Catch:{ all -> 0x00d2 }
            if (r5 != 0) goto L_0x00d5
            java.lang.Object r5 = r2.f20330a     // Catch:{ all -> 0x00d2 }
            r0.f16047d = r12     // Catch:{ all -> 0x00d2 }
            r0.f16048e = r2     // Catch:{ all -> 0x00d2 }
            r0.f16049f = r8     // Catch:{ all -> 0x00d2 }
            r0.f16050g = r6     // Catch:{ all -> 0x00d2 }
            r0.f16051h = r6     // Catch:{ all -> 0x00d2 }
            r0.f16053k = r4     // Catch:{ all -> 0x00d2 }
            java.lang.Object r11 = r11.invoke(r5, r0)     // Catch:{ all -> 0x00d2 }
            if (r11 != r1) goto L_0x00a9
            return r1
        L_0x00a9:
            r4 = r12
            r12 = r11
            r11 = r8
        L_0x00ac:
            java.lang.Object r5 = r2.f20330a     // Catch:{ all -> 0x0054 }
            boolean r5 = kotlin.jvm.internal.k.a(r12, r5)     // Catch:{ all -> 0x0054 }
            if (r5 != 0) goto L_0x00cb
            r0.f16047d = r4     // Catch:{ all -> 0x0054 }
            r0.f16048e = r2     // Catch:{ all -> 0x0054 }
            r0.f16049f = r12     // Catch:{ all -> 0x0054 }
            r0.f16053k = r3     // Catch:{ all -> 0x0054 }
            r3 = 0
            java.lang.Object r11 = r11.k(r12, r3, r0)     // Catch:{ all -> 0x0054 }
            if (r11 != r1) goto L_0x00c4
            return r1
        L_0x00c4:
            r11 = r12
            r1 = r2
            r0 = r4
        L_0x00c7:
            r1.f20330a = r11     // Catch:{ all -> 0x0039 }
            r2 = r1
            goto L_0x00cc
        L_0x00cb:
            r0 = r4
        L_0x00cc:
            java.lang.Object r11 = r2.f20330a     // Catch:{ all -> 0x0039 }
            r0.a(r6)
            return r11
        L_0x00d2:
            r11 = move-exception
            r0 = r12
            goto L_0x00dd
        L_0x00d5:
            java.lang.String r11 = "InitializerApi.updateData should not be called after initialization is complete."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00d2 }
            r0.<init>(r11)     // Catch:{ all -> 0x00d2 }
            throw r0     // Catch:{ all -> 0x00d2 }
        L_0x00dd:
            r0.a(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0904k.a(f0.g, N7.c):java.lang.Object");
    }
}
