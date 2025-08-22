package v8;

import q8.C1658x;

public final class a implements C1658x {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v16, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v19, resolved type: q8.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v22, resolved type: java.io.IOException} */
    /* JADX WARNING: type inference failed for: r13v15, types: [q8.K] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x016c A[Catch:{ IOException -> 0x00da }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x016d A[Catch:{ IOException -> 0x00da }] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0198  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0110 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00fb A[Catch:{ IOException -> 0x00da }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x010d A[Catch:{ IOException -> 0x00da }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final q8.C1628L intercept(q8.C1657w r18) {
        /*
            r17 = this;
            java.lang.String r1 = "Connection"
            java.lang.String r2 = "close"
            java.lang.String r3 = "call"
            r0 = r18
            v8.f r0 = (v8.f) r0
            E1.c r4 = r0.f23793d
            kotlin.jvm.internal.k.c(r4)
            java.lang.Object r5 = r4.f908d
            u8.o r5 = (u8.o) r5
            java.lang.Object r6 = r4.f909e
            v8.d r6 = (v8.d) r6
            q8.E r7 = r0.f23794e
            long r8 = java.lang.System.currentTimeMillis()
            r12 = 1
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x00b6 }
            r6.i(r7)     // Catch:{ IOException -> 0x00b6 }
            java.lang.String r0 = r7.f22451b     // Catch:{ IOException -> 0x00b3 }
            boolean r0 = O3.b.q(r0)     // Catch:{ IOException -> 0x00b3 }
            if (r0 == 0) goto L_0x009e
            q8.I r0 = r7.f22453d
            if (r0 == 0) goto L_0x009e
            java.lang.String r13 = "100-continue"
            java.lang.String r14 = "Expect"
            java.lang.String r14 = r7.a(r14)     // Catch:{ IOException -> 0x004e }
            boolean r13 = r13.equalsIgnoreCase(r14)     // Catch:{ IOException -> 0x004e }
            if (r13 == 0) goto L_0x005c
            r6.c()     // Catch:{ IOException -> 0x0053 }
            q8.K r13 = r4.p(r12)     // Catch:{ IOException -> 0x004e }
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x004a }
            r14 = 0
            goto L_0x005e
        L_0x004a:
            r0 = move-exception
        L_0x004b:
            r10 = r0
            goto L_0x00bf
        L_0x004e:
            r0 = move-exception
            r10 = r0
            r13 = 0
            goto L_0x00bf
        L_0x0053:
            r0 = move-exception
            r13 = r0
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x004e }
            r4.q(r13)     // Catch:{ IOException -> 0x004e }
            throw r13     // Catch:{ IOException -> 0x004e }
        L_0x005c:
            r13 = 0
            r14 = 1
        L_0x005e:
            if (r13 != 0) goto L_0x0083
            kotlin.jvm.internal.k.c(r0)     // Catch:{ IOException -> 0x0081 }
            long r10 = r0.a()     // Catch:{ IOException -> 0x0081 }
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x0081 }
            I8.F r12 = r6.h(r7, r10)     // Catch:{ IOException -> 0x0081 }
            u8.g r15 = new u8.g     // Catch:{ IOException -> 0x0081 }
            r15.<init>(r4, r12, r10)     // Catch:{ IOException -> 0x0081 }
            I8.A r10 = com.bumptech.glide.d.a(r15)     // Catch:{ IOException -> 0x0081 }
            r0.d(r10)     // Catch:{ IOException -> 0x0081 }
            r10.close()     // Catch:{ IOException -> 0x0081 }
            goto L_0x009b
        L_0x007e:
            r10 = r0
            r12 = r14
            goto L_0x00bf
        L_0x0081:
            r0 = move-exception
            goto L_0x007e
        L_0x0083:
            r10 = 0
            r11 = 0
            r5.f(r4, r12, r11, r10)     // Catch:{ IOException -> 0x0081 }
            u8.p r0 = r4.g()     // Catch:{ IOException -> 0x0081 }
            x8.q r0 = r0.f23570l     // Catch:{ IOException -> 0x0081 }
            if (r0 == 0) goto L_0x0091
            goto L_0x0092
        L_0x0091:
            r12 = 0
        L_0x0092:
            if (r12 != 0) goto L_0x009b
            v8.c r0 = r6.e()     // Catch:{ IOException -> 0x0081 }
            r0.g()     // Catch:{ IOException -> 0x0081 }
        L_0x009b:
            r12 = r14
            r10 = 0
            goto L_0x00a4
        L_0x009e:
            r10 = 0
            r11 = 0
            r5.f(r4, r12, r11, r10)     // Catch:{ IOException -> 0x00b0 }
            r13 = r10
        L_0x00a4:
            r6.a()     // Catch:{ IOException -> 0x00aa }
        L_0x00a7:
            r16 = r12
            goto L_0x00c8
        L_0x00aa:
            r0 = move-exception
            r10 = r0
            r4.q(r10)     // Catch:{ IOException -> 0x004a }
            throw r10     // Catch:{ IOException -> 0x004a }
        L_0x00b0:
            r0 = move-exception
        L_0x00b1:
            r13 = r10
            goto L_0x004b
        L_0x00b3:
            r0 = move-exception
            r10 = 0
            goto L_0x00b1
        L_0x00b6:
            r0 = move-exception
            r10 = 0
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x00b0 }
            r4.q(r0)     // Catch:{ IOException -> 0x00b0 }
            throw r0     // Catch:{ IOException -> 0x00b0 }
        L_0x00bf:
            boolean r0 = r10 instanceof x8.C1845a
            if (r0 != 0) goto L_0x0198
            boolean r0 = r4.f907c
            if (r0 == 0) goto L_0x0197
            goto L_0x00a7
        L_0x00c8:
            if (r13 != 0) goto L_0x00dd
            r11 = 0
            q8.K r13 = r4.p(r11)     // Catch:{ IOException -> 0x00da }
            kotlin.jvm.internal.k.c(r13)     // Catch:{ IOException -> 0x00da }
            if (r16 == 0) goto L_0x00dd
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x00da }
            r16 = 0
            goto L_0x00dd
        L_0x00da:
            r0 = move-exception
            goto L_0x0190
        L_0x00dd:
            r13.f22465a = r7     // Catch:{ IOException -> 0x00da }
            u8.p r0 = r4.g()     // Catch:{ IOException -> 0x00da }
            q8.s r0 = r0.f23566g     // Catch:{ IOException -> 0x00da }
            r13.f22469e = r0     // Catch:{ IOException -> 0x00da }
            r13.f22474k = r8     // Catch:{ IOException -> 0x00da }
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x00da }
            r13.f22475l = r11     // Catch:{ IOException -> 0x00da }
            q8.L r0 = r13.a()     // Catch:{ IOException -> 0x00da }
            int r11 = r0.f22481d     // Catch:{ IOException -> 0x00da }
        L_0x00f5:
            r12 = 100
            if (r11 != r12) goto L_0x00fb
        L_0x00f9:
            r11 = 0
            goto L_0x0104
        L_0x00fb:
            r12 = 102(0x66, float:1.43E-43)
            if (r12 > r11) goto L_0x012a
            r12 = 200(0xc8, float:2.8E-43)
            if (r11 >= r12) goto L_0x012a
            goto L_0x00f9
        L_0x0104:
            q8.K r0 = r4.p(r11)     // Catch:{ IOException -> 0x00da }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ IOException -> 0x00da }
            if (r16 == 0) goto L_0x0110
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x00da }
        L_0x0110:
            r0.f22465a = r7     // Catch:{ IOException -> 0x00da }
            u8.p r12 = r4.g()     // Catch:{ IOException -> 0x00da }
            q8.s r12 = r12.f23566g     // Catch:{ IOException -> 0x00da }
            r0.f22469e = r12     // Catch:{ IOException -> 0x00da }
            r0.f22474k = r8     // Catch:{ IOException -> 0x00da }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x00da }
            r0.f22475l = r12     // Catch:{ IOException -> 0x00da }
            q8.L r0 = r0.a()     // Catch:{ IOException -> 0x00da }
            int r12 = r0.f22481d     // Catch:{ IOException -> 0x00da }
            r11 = r12
            goto L_0x00f5
        L_0x012a:
            kotlin.jvm.internal.k.f(r5, r3)     // Catch:{ IOException -> 0x00da }
            q8.K r3 = r0.e()     // Catch:{ IOException -> 0x00da }
            v8.g r0 = r4.n(r0)     // Catch:{ IOException -> 0x00da }
            r3.f22471g = r0     // Catch:{ IOException -> 0x00da }
            q8.L r0 = r3.a()     // Catch:{ IOException -> 0x00da }
            q8.P r3 = r0.f22484g
            q8.E r4 = r0.f22478a     // Catch:{ IOException -> 0x00da }
            java.lang.String r4 = r4.a(r1)     // Catch:{ IOException -> 0x00da }
            boolean r4 = r2.equalsIgnoreCase(r4)     // Catch:{ IOException -> 0x00da }
            if (r4 != 0) goto L_0x0153
            java.lang.String r1 = q8.C1628L.c(r1, r0)     // Catch:{ IOException -> 0x00da }
            boolean r1 = r2.equalsIgnoreCase(r1)     // Catch:{ IOException -> 0x00da }
            if (r1 == 0) goto L_0x015a
        L_0x0153:
            v8.c r1 = r6.e()     // Catch:{ IOException -> 0x00da }
            r1.g()     // Catch:{ IOException -> 0x00da }
        L_0x015a:
            r1 = 204(0xcc, float:2.86E-43)
            if (r11 == r1) goto L_0x0162
            r1 = 205(0xcd, float:2.87E-43)
            if (r11 != r1) goto L_0x016c
        L_0x0162:
            long r1 = r3.contentLength()     // Catch:{ IOException -> 0x00da }
            r4 = 0
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x016d
        L_0x016c:
            return r0
        L_0x016d:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch:{ IOException -> 0x00da }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00da }
            r1.<init>()     // Catch:{ IOException -> 0x00da }
            java.lang.String r2 = "HTTP "
            r1.append(r2)     // Catch:{ IOException -> 0x00da }
            r1.append(r11)     // Catch:{ IOException -> 0x00da }
            java.lang.String r2 = " had non-zero Content-Length: "
            r1.append(r2)     // Catch:{ IOException -> 0x00da }
            long r2 = r3.contentLength()     // Catch:{ IOException -> 0x00da }
            r1.append(r2)     // Catch:{ IOException -> 0x00da }
            java.lang.String r1 = r1.toString()     // Catch:{ IOException -> 0x00da }
            r0.<init>(r1)     // Catch:{ IOException -> 0x00da }
            throw r0     // Catch:{ IOException -> 0x00da }
        L_0x0190:
            if (r10 == 0) goto L_0x0196
            android.support.v4.media.session.i.a(r10, r0)
            throw r10
        L_0x0196:
            throw r0
        L_0x0197:
            throw r10
        L_0x0198:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.a.intercept(q8.w):q8.L");
    }
}
