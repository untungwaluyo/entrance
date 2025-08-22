package N1;

import d2.m;
import java.util.ArrayDeque;

public final class p {

    /* renamed from: b  reason: collision with root package name */
    public static final ArrayDeque f4234b = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public Object f4235a;

    static {
        char[] cArr = m.f15672a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: N1.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: N1.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: N1.p} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static N1.p a(java.lang.Object r2) {
        /*
            java.util.ArrayDeque r0 = f4234b
            monitor-enter(r0)
            java.lang.Object r1 = r0.poll()     // Catch:{ all -> 0x0014 }
            N1.p r1 = (N1.p) r1     // Catch:{ all -> 0x0014 }
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            if (r1 != 0) goto L_0x0011
            N1.p r1 = new N1.p
            r1.<init>()
        L_0x0011:
            r1.f4235a = r2
            return r1
        L_0x0014:
            r2 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.p.a(java.lang.Object):N1.p");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        pVar.getClass();
        return this.f4235a.equals(pVar.f4235a);
    }

    public final int hashCode() {
        return this.f4235a.hashCode();
    }
}
