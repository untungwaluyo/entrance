package V4;

import S4.B;
import S4.n;
import a5.C0263a;
import java.lang.reflect.Type;

public final class A extends B {

    /* renamed from: a  reason: collision with root package name */
    public final n f5998a;

    /* renamed from: b  reason: collision with root package name */
    public final B f5999b;

    /* renamed from: c  reason: collision with root package name */
    public final Type f6000c;

    public A(n nVar, B b9, Type type) {
        this.f5998a = nVar;
        this.f5999b = b9;
        this.f6000c = type;
    }

    public final Object b(C0263a aVar) {
        return this.f5999b.b(aVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        if ((r1 instanceof V4.C0236s) == false) goto L_0x003d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(a5.b r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.reflect.Type r0 = r4.f6000c
            if (r6 == 0) goto L_0x0011
            boolean r1 = r0 instanceof java.lang.Class
            if (r1 != 0) goto L_0x000c
            boolean r1 = r0 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto L_0x0011
        L_0x000c:
            java.lang.Class r1 = r6.getClass()
            goto L_0x0012
        L_0x0011:
            r1 = r0
        L_0x0012:
            S4.B r2 = r4.f5999b
            if (r1 == r0) goto L_0x003d
            Z4.a r0 = new Z4.a
            r0.<init>(r1)
            S4.n r1 = r4.f5998a
            S4.B r0 = r1.c(r0)
            boolean r1 = r0 instanceof V4.C0236s
            if (r1 != 0) goto L_0x0026
            goto L_0x003c
        L_0x0026:
            r1 = r2
        L_0x0027:
            boolean r3 = r1 instanceof V4.C0241x
            if (r3 == 0) goto L_0x0037
            r3 = r1
            V4.x r3 = (V4.C0241x) r3
            S4.B r3 = r3.d()
            if (r3 != r1) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r1 = r3
            goto L_0x0027
        L_0x0037:
            boolean r1 = r1 instanceof V4.C0236s
            if (r1 != 0) goto L_0x003c
            goto L_0x003d
        L_0x003c:
            r2 = r0
        L_0x003d:
            r2.c(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: V4.A.c(a5.b, java.lang.Object):void");
    }
}
