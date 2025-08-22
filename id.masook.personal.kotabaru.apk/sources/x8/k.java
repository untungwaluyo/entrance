package x8;

import V7.a;
import java.util.List;

public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24250a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f24251b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f24252c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f24253d;

    public /* synthetic */ k(q qVar, int i6, Object obj, int i9) {
        this.f24250a = i9;
        this.f24251b = qVar;
        this.f24252c = i6;
        this.f24253d = obj;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object c() {
        /*
            r4 = this;
            x8.q r0 = r4.f24251b
            int r1 = r4.f24252c
            x8.B r2 = r0.f24272k
            r2.getClass()
            x8.z r2 = r0.f24284w     // Catch:{ IOException -> 0x001f }
            x8.b r3 = x8.C1846b.CANCEL     // Catch:{ IOException -> 0x001f }
            r2.o(r1, r3)     // Catch:{ IOException -> 0x001f }
            monitor-enter(r0)     // Catch:{ IOException -> 0x001f }
            java.util.LinkedHashSet r2 = r0.f24285y     // Catch:{ all -> 0x001c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x001c }
            r2.remove(r1)     // Catch:{ all -> 0x001c }
            monitor-exit(r0)     // Catch:{ IOException -> 0x001f }
            goto L_0x001f
        L_0x001c:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ IOException -> 0x001f }
            throw r1     // Catch:{ IOException -> 0x001f }
        L_0x001f:
            H7.r r0 = H7.r.f2055a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.k.c():java.lang.Object");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            int r0 = r4.f24250a
            switch(r0) {
                case 0: goto L_0x0021;
                case 1: goto L_0x001c;
                default: goto L_0x0005;
            }
        L_0x0005:
            x8.q r0 = r4.f24251b
            int r1 = r4.f24252c
            java.lang.Object r2 = r4.f24253d
            x8.b r2 = (x8.C1846b) r2
            x8.z r3 = r0.f24284w     // Catch:{ IOException -> 0x0013 }
            r3.o(r1, r2)     // Catch:{ IOException -> 0x0013 }
            goto L_0x0019
        L_0x0013:
            r1 = move-exception
            x8.b r2 = x8.C1846b.PROTOCOL_ERROR
            r0.a(r2, r2, r1)
        L_0x0019:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x001c:
            java.lang.Object r0 = r4.c()
            return r0
        L_0x0021:
            x8.q r0 = r4.f24251b
            int r1 = r4.f24252c
            x8.B r2 = r0.f24272k
            r2.getClass()
            x8.z r2 = r0.f24284w     // Catch:{ IOException -> 0x0040 }
            x8.b r3 = x8.C1846b.CANCEL     // Catch:{ IOException -> 0x0040 }
            r2.o(r1, r3)     // Catch:{ IOException -> 0x0040 }
            monitor-enter(r0)     // Catch:{ IOException -> 0x0040 }
            java.util.LinkedHashSet r2 = r0.f24285y     // Catch:{ all -> 0x003d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x003d }
            r2.remove(r1)     // Catch:{ all -> 0x003d }
            monitor-exit(r0)     // Catch:{ IOException -> 0x0040 }
            goto L_0x0040
        L_0x003d:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ IOException -> 0x0040 }
            throw r1     // Catch:{ IOException -> 0x0040 }
        L_0x0040:
            H7.r r0 = H7.r.f2055a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.k.invoke():java.lang.Object");
    }

    public /* synthetic */ k(q qVar, int i6, List list, boolean z9) {
        this.f24250a = 1;
        this.f24251b = qVar;
        this.f24252c = i6;
        this.f24253d = list;
    }
}
