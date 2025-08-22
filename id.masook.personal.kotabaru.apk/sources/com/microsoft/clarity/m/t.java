package com.microsoft.clarity.m;

public final class t implements b {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: com.microsoft.clarity.models.display.paths.MovePathVerb} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: com.microsoft.clarity.models.display.paths.LinePathVerb} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: com.microsoft.clarity.models.display.paths.QuadPathVerb} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: com.microsoft.clarity.models.display.paths.CubicPathVerb} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: com.microsoft.clarity.models.display.paths.CubicPathVerb} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: com.microsoft.clarity.models.display.paths.CubicPathVerb} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: com.microsoft.clarity.models.display.paths.CubicPathVerb} */
    /* JADX WARNING: type inference failed for: r10v7 */
    /* JADX WARNING: type inference failed for: r1v9, types: [I7.y] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.microsoft.clarity.models.display.paths.Path b(com.microsoft.clarity.m.d r23) {
        /*
            r0 = r23
            r2 = 4
            r3 = 1
            java.lang.String r4 = "buffer"
            kotlin.jvm.internal.k.f(r0, r4)
            int r4 = r23.d()
            r5 = r4 & 255(0xff, float:3.57E-43)
            int r6 = r4 >> 8
            r7 = 3
            r6 = r6 & r7
            r8 = 0
            if (r5 > r7) goto L_0x0017
            return r8
        L_0x0017:
            r9 = 5
            if (r5 == r2) goto L_0x001d
            if (r5 == r9) goto L_0x001d
            return r8
        L_0x001d:
            int r10 = r4 >> 28
            r10 = r10 & 15
            if (r10 != 0) goto L_0x01cc
            if (r5 != r9) goto L_0x0027
            r4 = 0
            goto L_0x0028
        L_0x0027:
            r4 = 1
        L_0x0028:
            int r5 = r23.d()
            int r9 = r23.d()
            int r10 = r23.d()
            int r11 = r5 * 8
            int r2 = android.support.v4.media.session.h.k(r9, r2, r11, r10)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r14 = 0
        L_0x004a:
            if (r14 >= r5) goto L_0x005f
            com.microsoft.clarity.models.display.common.Point r15 = new com.microsoft.clarity.models.display.common.Point
            float r8 = r23.b()
            float r1 = r23.b()
            r15.<init>(r8, r1)
            r11.add(r15)
            int r14 = r14 + r3
            r8 = 0
            goto L_0x004a
        L_0x005f:
            r1 = 0
        L_0x0060:
            if (r1 >= r9) goto L_0x006f
            float r5 = r23.b()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r12.add(r5)
            int r1 = r1 + r3
            goto L_0x0060
        L_0x006f:
            r1 = 0
        L_0x0070:
            if (r1 >= r10) goto L_0x007f
            byte r5 = r23.a()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r13.add(r5)
            int r1 = r1 + r3
            goto L_0x0070
        L_0x007f:
            if (r4 == 0) goto L_0x0087
            I7.y r1 = new I7.y
            r1.<init>(r13)
            r13 = r1
        L_0x0087:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r13.iterator()
            r5 = 0
            r8 = 0
        L_0x0092:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L_0x01bc
            java.lang.Object r9 = r4.next()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            switch(r9) {
                case 0: goto L_0x0198;
                case 1: goto L_0x017b;
                case 2: goto L_0x014a;
                case 3: goto L_0x0103;
                case 4: goto L_0x00b6;
                case 5: goto L_0x00af;
                case 6: goto L_0x00a8;
                default: goto L_0x00a5;
            }
        L_0x00a5:
            r9 = 0
            goto L_0x01b5
        L_0x00a8:
            com.microsoft.clarity.models.display.paths.DonePathVerb r9 = new com.microsoft.clarity.models.display.paths.DonePathVerb
            r9.<init>()
            goto L_0x01b5
        L_0x00af:
            com.microsoft.clarity.models.display.paths.ClosePathVerb r9 = new com.microsoft.clarity.models.display.paths.ClosePathVerb
            r9.<init>()
            goto L_0x01b5
        L_0x00b6:
            int r9 = r5 + 3
            com.microsoft.clarity.models.display.paths.CubicPathVerb r10 = new com.microsoft.clarity.models.display.paths.CubicPathVerb
            java.lang.Object r13 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r17 = r13.getX()
            java.lang.Object r13 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r18 = r13.getY()
            int r13 = r5 + 1
            java.lang.Object r14 = r11.get(r13)
            com.microsoft.clarity.models.display.common.Point r14 = (com.microsoft.clarity.models.display.common.Point) r14
            float r19 = r14.getX()
            java.lang.Object r13 = r11.get(r13)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r20 = r13.getY()
            int r5 = r5 + 2
            java.lang.Object r13 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r21 = r13.getX()
            java.lang.Object r5 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r5 = (com.microsoft.clarity.models.display.common.Point) r5
            float r22 = r5.getY()
            r16 = r10
            r16.<init>(r17, r18, r19, r20, r21, r22)
        L_0x00ff:
            r5 = r9
            r9 = r10
            goto L_0x01b5
        L_0x0103:
            int r9 = r5 + 2
            int r10 = r8 + 1
            com.microsoft.clarity.models.display.paths.ConicPathVerb r13 = new com.microsoft.clarity.models.display.paths.ConicPathVerb
            java.lang.Object r14 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r14 = (com.microsoft.clarity.models.display.common.Point) r14
            float r17 = r14.getX()
            java.lang.Object r14 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r14 = (com.microsoft.clarity.models.display.common.Point) r14
            float r18 = r14.getY()
            int r5 = r5 + r3
            java.lang.Object r14 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r14 = (com.microsoft.clarity.models.display.common.Point) r14
            float r19 = r14.getX()
            java.lang.Object r5 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r5 = (com.microsoft.clarity.models.display.common.Point) r5
            float r20 = r5.getY()
            java.lang.Object r5 = r12.get(r8)
            java.lang.String r8 = "conics[conicIndex - 1]"
            kotlin.jvm.internal.k.e(r5, r8)
            java.lang.Number r5 = (java.lang.Number) r5
            float r21 = r5.floatValue()
            r16 = r13
            r16.<init>(r17, r18, r19, r20, r21)
            r5 = r9
            r8 = r10
            r9 = r13
            goto L_0x01b5
        L_0x014a:
            int r9 = r5 + 2
            com.microsoft.clarity.models.display.paths.QuadPathVerb r10 = new com.microsoft.clarity.models.display.paths.QuadPathVerb
            java.lang.Object r13 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r13 = r13.getX()
            java.lang.Object r14 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r14 = (com.microsoft.clarity.models.display.common.Point) r14
            float r14 = r14.getY()
            int r5 = r5 + r3
            java.lang.Object r15 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r15 = (com.microsoft.clarity.models.display.common.Point) r15
            float r15 = r15.getX()
            java.lang.Object r5 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r5 = (com.microsoft.clarity.models.display.common.Point) r5
            float r5 = r5.getY()
            r10.<init>(r13, r14, r15, r5)
            goto L_0x00ff
        L_0x017b:
            int r9 = r5 + 1
            com.microsoft.clarity.models.display.paths.LinePathVerb r10 = new com.microsoft.clarity.models.display.paths.LinePathVerb
            java.lang.Object r13 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r13 = r13.getX()
            java.lang.Object r5 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r5 = (com.microsoft.clarity.models.display.common.Point) r5
            float r5 = r5.getY()
            r10.<init>(r13, r5)
            goto L_0x00ff
        L_0x0198:
            int r9 = r5 + 1
            com.microsoft.clarity.models.display.paths.MovePathVerb r10 = new com.microsoft.clarity.models.display.paths.MovePathVerb
            java.lang.Object r13 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r13 = (com.microsoft.clarity.models.display.common.Point) r13
            float r13 = r13.getX()
            java.lang.Object r5 = r11.get(r5)
            com.microsoft.clarity.models.display.common.Point r5 = (com.microsoft.clarity.models.display.common.Point) r5
            float r5 = r5.getY()
            r10.<init>(r13, r5)
            goto L_0x00ff
        L_0x01b5:
            if (r9 == 0) goto L_0x0092
            r1.add(r9)
            goto L_0x0092
        L_0x01bc:
            int r7 = r7 + r2
            int r3 = r7 >>> 2
            int r3 = r3 << 2
            int r3 = r3 - r2
            r2 = 0
            r0.a(r3, r2)
            com.microsoft.clarity.models.display.paths.Path r0 = new com.microsoft.clarity.models.display.paths.Path
            r0.<init>(r6, r1)
            return r0
        L_0x01cc:
            int r1 = r4 >> 26
            r1 = r1 & r7
            if (r1 == 0) goto L_0x01d3
            r2 = 1
            goto L_0x01d4
        L_0x01d3:
            r2 = 0
        L_0x01d4:
            com.microsoft.clarity.models.display.common.RRect r1 = r23.h()
            r23.l()
            com.microsoft.clarity.models.display.paths.AddRRectPathVerb r0 = new com.microsoft.clarity.models.display.paths.AddRRectPathVerb
            r0.<init>(r1, r2)
            com.microsoft.clarity.models.display.paths.Path r1 = new com.microsoft.clarity.models.display.paths.Path
            com.microsoft.clarity.models.display.paths.AddRRectPathVerb[] r2 = new com.microsoft.clarity.models.display.paths.AddRRectPathVerb[r3]
            r3 = 0
            r2[r3] = r0
            java.util.ArrayList r0 = V3.b.b(r2)
            r1.<init>(r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.m.t.b(com.microsoft.clarity.m.d):com.microsoft.clarity.models.display.paths.Path");
    }

    public final /* bridge */ /* synthetic */ Object a(d dVar) {
        return b(dVar);
    }
}
