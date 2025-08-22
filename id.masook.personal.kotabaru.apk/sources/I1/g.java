package i1;

import c1.G;
import c1.x;
import j1.C1280f;
import kotlin.jvm.internal.k;
import l1.q;

public final class g extends C1109c {

    /* renamed from: b  reason: collision with root package name */
    public final int f17422b = 7;

    static {
        k.e(G.c("NetworkNotRoamingCtrlr"), "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(C1280f fVar) {
        super(fVar);
        k.f(fVar, "tracker");
    }

    public final boolean b(q qVar) {
        k.f(qVar, "workSpec");
        if (qVar.j.f9018a == x.f9060d) {
            return true;
        }
        return false;
    }

    public final int d() {
        return this.f17422b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x001a A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(java.lang.Object r6) {
        /*
            r5 = this;
            h1.h r6 = (h1.C1033h) r6
            java.lang.String r0 = "value"
            kotlin.jvm.internal.k.f(r6, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            r2 = 0
            r3 = 1
            boolean r4 = r6.f16883a
            if (r0 >= r1) goto L_0x001c
            c1.G r6 = c1.G.b()
            r6.getClass()
            if (r4 != 0) goto L_0x0023
        L_0x001a:
            r2 = 1
            goto L_0x0023
        L_0x001c:
            if (r4 == 0) goto L_0x001a
            boolean r6 = r6.f16886d
            if (r6 != 0) goto L_0x0023
            goto L_0x001a
        L_0x0023:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.g.e(java.lang.Object):boolean");
    }
}
