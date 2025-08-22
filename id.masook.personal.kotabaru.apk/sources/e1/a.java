package E1;

import b3.C0397w;
import b3.C0402y0;
import java.util.Objects;
import java.util.concurrent.Callable;

public final class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f903a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f904b;

    public /* synthetic */ a(Object obj, int i6) {
        this.f903a = i6;
        this.f904b = obj;
    }

    /* JADX WARNING: type inference failed for: r0v13, types: [V7.a, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r3 = this;
            int r0 = r3.f903a
            switch(r0) {
                case 0: goto L_0x0037;
                case 1: goto L_0x002b;
                case 2: goto L_0x0010;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r3.f904b
            i7.a r0 = (i7.C1121a) r0
            java.lang.Object r0 = r0.f17451b
            java.lang.Object r0 = r0.invoke()
            return r0
        L_0x0010:
            java.lang.Object r0 = r3.f904b
            b3.y0 r0 = (b3.C0402y0) r0
            b3.K1 r1 = r0.f8814g
            r1.A()
            b3.K1 r0 = r0.f8814g
            b3.c0 r0 = r0.f8243h
            b3.K1.S(r0)
            r0.m()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unexpected call on client side"
            r0.<init>(r1)
            throw r0
        L_0x002b:
            com.google.android.gms.internal.measurement.L1 r0 = new com.google.android.gms.internal.measurement.L1
            java.lang.Object r1 = r3.f904b
            b3.l0 r1 = (b3.C0369l0) r1
            L8.h r1 = r1.f8641l
            r0.<init>((L8.h) r1)
            return r0
        L_0x0037:
            java.lang.Object r0 = r3.f904b
            E1.e r0 = (E1.e) r0
            monitor-enter(r0)
            java.lang.Object r1 = r3.f904b     // Catch:{ all -> 0x0046 }
            E1.e r1 = (E1.e) r1     // Catch:{ all -> 0x0046 }
            java.io.BufferedWriter r2 = r1.f925i     // Catch:{ all -> 0x0046 }
            if (r2 != 0) goto L_0x0048
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
            goto L_0x0064
        L_0x0046:
            r1 = move-exception
            goto L_0x0066
        L_0x0048:
            r1.n0()     // Catch:{ all -> 0x0046 }
            java.lang.Object r1 = r3.f904b     // Catch:{ all -> 0x0046 }
            E1.e r1 = (E1.e) r1     // Catch:{ all -> 0x0046 }
            boolean r1 = r1.p()     // Catch:{ all -> 0x0046 }
            if (r1 == 0) goto L_0x0063
            java.lang.Object r1 = r3.f904b     // Catch:{ all -> 0x0046 }
            E1.e r1 = (E1.e) r1     // Catch:{ all -> 0x0046 }
            r1.x()     // Catch:{ all -> 0x0046 }
            java.lang.Object r1 = r3.f904b     // Catch:{ all -> 0x0046 }
            E1.e r1 = (E1.e) r1     // Catch:{ all -> 0x0046 }
            r2 = 0
            r1.f926k = r2     // Catch:{ all -> 0x0046 }
        L_0x0063:
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
        L_0x0064:
            r0 = 0
            return r0
        L_0x0066:
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.a.call():java.lang.Object");
    }

    public a(C0402y0 y0Var, C0397w wVar, String str) {
        this.f903a = 2;
        Objects.requireNonNull(y0Var);
        this.f904b = y0Var;
    }
}
