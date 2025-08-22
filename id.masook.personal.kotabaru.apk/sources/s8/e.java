package s8;

import V7.a;
import t8.C1743a;

public final class e extends C1743a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f23295e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f23296f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, String str, int i6) {
        super(str);
        this.f23295e = i6;
        this.f23296f = obj;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [I8.F, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0.f23316p = true;
        r1 = r0.f23309h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002a, code lost:
        if (r1 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002c, code lost:
        r8.C1681c.b(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002f, code lost:
        r0.f23309h = com.bumptech.glide.d.a(new java.lang.Object());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003d, code lost:
        return -1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0017 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0026 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final long b() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f23296f
            s8.g r0 = (s8.g) r0
            monitor-enter(r0)
            boolean r1 = r0.f23313m     // Catch:{ all -> 0x0015 }
            r2 = -1
            if (r1 == 0) goto L_0x003c
            boolean r1 = r0.f23314n     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0010
            goto L_0x003c
        L_0x0010:
            r1 = 1
            r0.n0()     // Catch:{ IOException -> 0x0017 }
            goto L_0x0019
        L_0x0015:
            r1 = move-exception
            goto L_0x003e
        L_0x0017:
            r0.f23315o = r1     // Catch:{ all -> 0x0015 }
        L_0x0019:
            boolean r4 = r0.p()     // Catch:{ IOException -> 0x0026 }
            if (r4 == 0) goto L_0x003a
            r0.x()     // Catch:{ IOException -> 0x0026 }
            r4 = 0
            r0.j = r4     // Catch:{ IOException -> 0x0026 }
            goto L_0x003a
        L_0x0026:
            r0.f23316p = r1     // Catch:{ all -> 0x0015 }
            I8.A r1 = r0.f23309h     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x002f
            r8.C1681c.b(r1)     // Catch:{ all -> 0x0015 }
        L_0x002f:
            I8.f r1 = new I8.f     // Catch:{ all -> 0x0015 }
            r1.<init>()     // Catch:{ all -> 0x0015 }
            I8.A r1 = com.bumptech.glide.d.a(r1)     // Catch:{ all -> 0x0015 }
            r0.f23309h = r1     // Catch:{ all -> 0x0015 }
        L_0x003a:
            monitor-exit(r0)
            return r2
        L_0x003c:
            monitor-exit(r0)
            return r2
        L_0x003e:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.e.b():long");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e3, code lost:
        if (r4.get(r13.f23563d.f22500a) != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e5, code lost:
        r8.C1683e.c(r13.f23565f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00f0, code lost:
        if (r0.f23584f.isEmpty() == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00f2, code lost:
        r0.f23582d.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00fd, code lost:
        throw new java.lang.ClassCastException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:?, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a() {
        /*
            r20 = this;
            r1 = r20
            int r0 = r1.f23295e
            switch(r0) {
                case 0: goto L_0x011d;
                case 1: goto L_0x0113;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f23296f
            u8.q r0 = (u8.q) r0
            long r2 = java.lang.System.nanoTime()
            java.util.Map r4 = r0.f23581c
            java.util.Collection r5 = r4.values()
            java.util.Iterator r5 = r5.iterator()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L_0x010e
            java.util.concurrent.ConcurrentLinkedQueue r5 = r0.f23584f
            java.util.Iterator r5 = r5.iterator()
            java.lang.String r6 = "iterator(...)"
            kotlin.jvm.internal.k.e(r5, r6)
        L_0x002a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0047
            java.lang.Object r6 = r5.next()
            u8.p r6 = (u8.p) r6
            q8.Q r6 = r6.f23563d
            q8.a r6 = r6.f22500a
            java.lang.Object r6 = r4.get(r6)
            if (r6 != 0) goto L_0x0041
            goto L_0x002a
        L_0x0041:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x0047:
            long r5 = r0.f23580b
            long r5 = r2 - r5
            r7 = 1
            long r5 = r5 + r7
            java.util.concurrent.ConcurrentLinkedQueue r7 = r0.f23584f
            java.util.Iterator r7 = r7.iterator()
            java.lang.String r8 = "iterator(...)"
            kotlin.jvm.internal.k.e(r7, r8)
            r9 = 0
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = r10
            r10 = 0
            r13 = 0
            r14 = 0
        L_0x0063:
            boolean r15 = r7.hasNext()
            if (r15 == 0) goto L_0x00aa
            java.lang.Object r15 = r7.next()
            u8.p r15 = (u8.p) r15
            kotlin.jvm.internal.k.c(r15)
            monitor-enter(r15)
            int r16 = r0.a(r15, r2)     // Catch:{ all -> 0x00a7 }
            if (r16 <= 0) goto L_0x007c
            int r10 = r10 + 1
            goto L_0x009f
        L_0x007c:
            r17 = r9
            long r8 = r15.f23578t     // Catch:{ all -> 0x00a7 }
            int r18 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r18 >= 0) goto L_0x0088
            r18 = r8
            r13 = r15
            goto L_0x008a
        L_0x0088:
            r18 = r5
        L_0x008a:
            q8.Q r5 = r15.f23563d     // Catch:{ all -> 0x00a7 }
            q8.a r5 = r5.f22500a     // Catch:{ all -> 0x00a7 }
            java.lang.Object r5 = r4.get(r5)     // Catch:{ all -> 0x00a7 }
            if (r5 != 0) goto L_0x00a1
            int r5 = r17 + 1
            int r6 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r6 >= 0) goto L_0x009c
            r11 = r8
            r14 = r15
        L_0x009c:
            r9 = r5
            r5 = r18
        L_0x009f:
            monitor-exit(r15)
            goto L_0x0063
        L_0x00a1:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch:{ all -> 0x00a7 }
            r0.<init>()     // Catch:{ all -> 0x00a7 }
            throw r0     // Catch:{ all -> 0x00a7 }
        L_0x00a7:
            r0 = move-exception
            monitor-exit(r15)
            throw r0
        L_0x00aa:
            r17 = r9
            r7 = -1
            if (r13 == 0) goto L_0x00b1
            goto L_0x00bb
        L_0x00b1:
            r5 = 5
            r9 = r17
            if (r9 <= r5) goto L_0x00b9
            r5 = r11
            r13 = r14
            goto L_0x00bb
        L_0x00b9:
            r5 = r7
            r13 = 0
        L_0x00bb:
            if (r13 == 0) goto L_0x0101
            monitor-enter(r13)
            java.util.ArrayList r2 = r13.f23577s     // Catch:{ all -> 0x00fe }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x00fe }
            r7 = 0
            if (r2 != 0) goto L_0x00ca
            monitor-exit(r13)
            goto L_0x010d
        L_0x00ca:
            long r2 = r13.f23578t     // Catch:{ all -> 0x00fe }
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 == 0) goto L_0x00d2
            monitor-exit(r13)
            goto L_0x010d
        L_0x00d2:
            r2 = 1
            r13.f23571m = r2     // Catch:{ all -> 0x00fe }
            java.util.concurrent.ConcurrentLinkedQueue r2 = r0.f23584f     // Catch:{ all -> 0x00fe }
            r2.remove(r13)     // Catch:{ all -> 0x00fe }
            monitor-exit(r13)
            q8.Q r2 = r13.f23563d
            q8.a r2 = r2.f22500a
            java.lang.Object r2 = r4.get(r2)
            if (r2 != 0) goto L_0x00f8
            java.net.Socket r2 = r13.f23565f
            r8.C1683e.c(r2)
            java.util.concurrent.ConcurrentLinkedQueue r2 = r0.f23584f
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x010d
            t8.b r0 = r0.f23582d
            r0.a()
            goto L_0x010d
        L_0x00f8:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x00fe:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
        L_0x0101:
            if (r14 == 0) goto L_0x0109
            long r4 = r0.f23580b
            long r11 = r11 + r4
            long r7 = r11 - r2
            goto L_0x010d
        L_0x0109:
            if (r10 <= 0) goto L_0x010d
            long r7 = r0.f23580b
        L_0x010d:
            return r7
        L_0x010e:
            java.lang.ClassCastException r0 = A1.c.f(r5)
            throw r0
        L_0x0113:
            java.lang.Object r0 = r1.f23296f
            V7.a r0 = (V7.a) r0
            r0.invoke()
            r2 = -1
            return r2
        L_0x011d:
            long r2 = r20.b()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.e.a():long");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(String str, a aVar) {
        super(str);
        this.f23295e = 1;
        this.f23296f = aVar;
    }
}
