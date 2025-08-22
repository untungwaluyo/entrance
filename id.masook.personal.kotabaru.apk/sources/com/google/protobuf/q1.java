package com.google.protobuf;

public final class q1 {
    public static p1 a(Object obj) {
        C0656b0 b0Var = (C0656b0) obj;
        p1 p1Var = b0Var.unknownFields;
        if (p1Var != p1.f14523f) {
            return p1Var;
        }
        p1 p1Var2 = new p1();
        b0Var.unknownFields = p1Var2;
        return p1Var2;
    }

    public static void b(Object obj) {
        p1 p1Var = ((C0656b0) obj).unknownFields;
        if (p1Var.f14528e) {
            p1Var.f14528e = false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e A[LOOP:0: B:16:0x003e->B:19:0x004b, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(java.lang.Object r8, H0.C0024w r9) {
        /*
            int r0 = r9.f1836b
            int r1 = r0 >>> 3
            r0 = r0 & 7
            r2 = 1
            r3 = 0
            r4 = 3
            java.lang.Object r5 = r9.f1839e
            com.google.protobuf.t r5 = (com.google.protobuf.C0700t) r5
            if (r0 == 0) goto L_0x0088
            if (r0 == r2) goto L_0x0074
            r6 = 2
            if (r0 == r6) goto L_0x0067
            if (r0 == r4) goto L_0x0036
            r6 = 4
            if (r0 == r6) goto L_0x0035
            r3 = 5
            if (r0 != r3) goto L_0x0030
            r9.U(r3)
            int r9 = r5.p()
            com.google.protobuf.p1 r8 = (com.google.protobuf.p1) r8
            int r0 = r1 << 3
            r0 = r0 | r3
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.f(r0, r9)
            return r2
        L_0x0030:
            com.google.protobuf.o0 r8 = com.google.protobuf.C0694p0.c()
            throw r8
        L_0x0035:
            return r3
        L_0x0036:
            com.google.protobuf.p1 r0 = new com.google.protobuf.p1
            r0.<init>()
            int r1 = r1 << r4
            r5 = r1 | 4
        L_0x003e:
            int r6 = r9.d()
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L_0x004d
            boolean r6 = c(r0, r9)
            if (r6 != 0) goto L_0x003e
        L_0x004d:
            int r9 = r9.f1836b
            if (r5 != r9) goto L_0x005f
            boolean r9 = r0.f14528e
            if (r9 == 0) goto L_0x0057
            r0.f14528e = r3
        L_0x0057:
            com.google.protobuf.p1 r8 = (com.google.protobuf.p1) r8
            r9 = r1 | 3
            r8.f(r9, r0)
            return r2
        L_0x005f:
            com.google.protobuf.p0 r8 = new com.google.protobuf.p0
            java.lang.String r9 = "Protocol message end-group tag did not match expected tag."
            r8.<init>(r9)
            throw r8
        L_0x0067:
            com.google.protobuf.o r9 = r9.l()
            com.google.protobuf.p1 r8 = (com.google.protobuf.p1) r8
            int r0 = r1 << 3
            r0 = r0 | r6
            r8.f(r0, r9)
            return r2
        L_0x0074:
            r9.U(r2)
            long r5 = r5.q()
            com.google.protobuf.p1 r8 = (com.google.protobuf.p1) r8
            int r9 = r1 << 3
            r9 = r9 | r2
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r8.f(r9, r0)
            return r2
        L_0x0088:
            r9.U(r3)
            long r5 = r5.u()
            com.google.protobuf.p1 r8 = (com.google.protobuf.p1) r8
            int r9 = r1 << 3
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r8.f(r9, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.q1.c(java.lang.Object, H0.w):boolean");
    }

    public static void d(Object obj, Object obj2) {
        ((C0656b0) obj).unknownFields = (p1) obj2;
    }
}
