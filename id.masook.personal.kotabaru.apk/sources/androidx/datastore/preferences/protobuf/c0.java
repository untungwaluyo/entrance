package androidx.datastore.preferences.protobuf;

public final class c0 {
    public static b0 a(Object obj) {
        C0296u uVar = (C0296u) obj;
        b0 b0Var = uVar.unknownFields;
        if (b0Var != b0.f7410f) {
            return b0Var;
        }
        b0 b0Var2 = new b0(0, new int[8], new Object[8], true);
        uVar.unknownFields = b0Var2;
        return b0Var2;
    }

    public static void b(Object obj) {
        b0 b0Var = ((C0296u) obj).unknownFields;
        if (b0Var.f7415e) {
            b0Var.f7415e = false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049 A[LOOP:0: B:17:0x0049->B:20:0x0056, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(int r8, H0.C0024w r9, java.lang.Object r10) {
        /*
            int r0 = r9.f1836b
            int r1 = r0 >>> 3
            r0 = r0 & 7
            r2 = 1
            r3 = 0
            r4 = 3
            java.lang.Object r5 = r9.f1839e
            androidx.datastore.preferences.protobuf.j r5 = (androidx.datastore.preferences.protobuf.C0286j) r5
            if (r0 == 0) goto L_0x009b
            if (r0 == r2) goto L_0x0087
            r6 = 2
            if (r0 == r6) goto L_0x007a
            if (r0 == r4) goto L_0x0036
            r8 = 4
            if (r0 == r8) goto L_0x0035
            r8 = 5
            if (r0 != r8) goto L_0x0030
            r9.U(r8)
            int r9 = r5.j()
            androidx.datastore.preferences.protobuf.b0 r10 = (androidx.datastore.preferences.protobuf.b0) r10
            int r0 = r1 << 3
            r8 = r8 | r0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.c(r8, r9)
            return r2
        L_0x0030:
            androidx.datastore.preferences.protobuf.x r8 = androidx.datastore.preferences.protobuf.C0300y.b()
            throw r8
        L_0x0035:
            return r3
        L_0x0036:
            androidx.datastore.preferences.protobuf.b0 r0 = new androidx.datastore.preferences.protobuf.b0
            r5 = 8
            int[] r6 = new int[r5]
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r0.<init>(r3, r6, r5, r2)
            int r1 = r1 << r4
            r5 = r1 | 4
            int r8 = r8 + r2
            r6 = 100
            if (r8 >= r6) goto L_0x0072
        L_0x0049:
            int r6 = r9.d()
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L_0x0058
            boolean r6 = c(r8, r9, r0)
            if (r6 != 0) goto L_0x0049
        L_0x0058:
            int r8 = r9.f1836b
            if (r5 != r8) goto L_0x006a
            boolean r8 = r0.f7415e
            if (r8 == 0) goto L_0x0062
            r0.f7415e = r3
        L_0x0062:
            androidx.datastore.preferences.protobuf.b0 r10 = (androidx.datastore.preferences.protobuf.b0) r10
            r8 = r1 | 3
            r10.c(r8, r0)
            return r2
        L_0x006a:
            androidx.datastore.preferences.protobuf.y r8 = new androidx.datastore.preferences.protobuf.y
            java.lang.String r9 = "Protocol message end-group tag did not match expected tag."
            r8.<init>(r9)
            throw r8
        L_0x0072:
            androidx.datastore.preferences.protobuf.y r8 = new androidx.datastore.preferences.protobuf.y
            java.lang.String r9 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r8.<init>(r9)
            throw r8
        L_0x007a:
            androidx.datastore.preferences.protobuf.g r8 = r9.k()
            androidx.datastore.preferences.protobuf.b0 r10 = (androidx.datastore.preferences.protobuf.b0) r10
            int r9 = r1 << 3
            r9 = r9 | r6
            r10.c(r9, r8)
            return r2
        L_0x0087:
            r9.U(r2)
            long r8 = r5.k()
            androidx.datastore.preferences.protobuf.b0 r10 = (androidx.datastore.preferences.protobuf.b0) r10
            int r0 = r1 << 3
            r0 = r0 | r2
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r10.c(r0, r8)
            return r2
        L_0x009b:
            r9.U(r3)
            long r8 = r5.n()
            androidx.datastore.preferences.protobuf.b0 r10 = (androidx.datastore.preferences.protobuf.b0) r10
            int r0 = r1 << 3
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r10.c(r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.c0.c(int, H0.w, java.lang.Object):boolean");
    }
}
