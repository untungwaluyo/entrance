package v8;

import I8.l;
import io.sentry.hints.i;
import kotlin.jvm.internal.k;
import q8.C1628L;
import r8.C1683e;

public abstract class e {
    static {
        l lVar = l.f2894d;
        i.u("\"\\");
        i.u("\t ,=");
    }

    public static final boolean a(C1628L l5) {
        if (k.a(l5.f22478a.f22451b, "HEAD")) {
            return false;
        }
        int i6 = l5.f22481d;
        if (((i6 >= 100 && i6 < 200) || i6 == 204 || i6 == 304) && C1683e.f(l5) == -1 && !"chunked".equalsIgnoreCase(C1628L.c("Transfer-Encoding", l5))) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01c1, code lost:
        if (r9.f15803a.matcher(r0).matches() == false) goto L_0x01c3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0214 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(q8.C1651q r35, q8.C1656v r36, q8.C1654t r37) {
        /*
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = 1
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.k.f(r0, r4)
            java.lang.String r4 = "url"
            kotlin.jvm.internal.k.f(r1, r4)
            java.lang.String r4 = "headers"
            kotlin.jvm.internal.k.f(r2, r4)
            q8.q r4 = q8.C1651q.f22604a
            if (r0 != r4) goto L_0x001b
            return
        L_0x001b:
            java.util.regex.Pattern r0 = q8.C1650p.f22591k
            java.lang.String r0 = "Set-Cookie"
            java.util.List r2 = r2.g(r0)
            int r4 = r2.size()
            r5 = 0
            r7 = 0
            r8 = 0
        L_0x002a:
            if (r7 >= r4) goto L_0x0217
            java.lang.Object r0 = r2.get(r7)
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r0 = "setCookie"
            kotlin.jvm.internal.k.f(r9, r0)
            long r10 = java.lang.System.currentTimeMillis()
            byte[] r0 = r8.C1681c.f22883a
            int r0 = r9.length()
            r12 = 59
            int r0 = r8.C1681c.f(r9, r5, r0, r12)
            r13 = 61
            int r14 = r8.C1681c.f(r9, r5, r0, r13)
            if (r14 != r0) goto L_0x0053
        L_0x0050:
            r0 = 0
            goto L_0x0207
        L_0x0053:
            java.lang.String r18 = r8.C1681c.p(r9, r5, r14)
            int r15 = r18.length()
            if (r15 != 0) goto L_0x005e
            goto L_0x0065
        L_0x005e:
            int r15 = r8.C1681c.h(r18)
            r6 = -1
            if (r15 == r6) goto L_0x0066
        L_0x0065:
            goto L_0x0050
        L_0x0066:
            int r14 = r14 + r3
            java.lang.String r19 = r8.C1681c.p(r9, r14, r0)
            int r14 = r8.C1681c.h(r19)
            if (r14 == r6) goto L_0x0072
            goto L_0x0050
        L_0x0072:
            int r0 = r0 + r3
            int r6 = r9.length()
            r16 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
            r29 = r16
            r20 = -1
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 1
            r27 = 0
            r28 = 0
        L_0x008e:
            r31 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r33 = -9223372036854775808
            if (r0 >= r6) goto L_0x015e
            int r14 = r8.C1681c.f(r9, r0, r6, r12)
            int r15 = r8.C1681c.f(r9, r0, r14, r13)
            java.lang.String r0 = r8.C1681c.p(r9, r0, r15)
            if (r15 >= r14) goto L_0x00ab
            int r15 = r15 + r3
            java.lang.String r15 = r8.C1681c.p(r9, r15, r14)
            goto L_0x00ad
        L_0x00ab:
            java.lang.String r15 = ""
        L_0x00ad:
            java.lang.String r12 = "expires"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x00c1
            int r0 = r15.length()     // Catch:{ IllegalArgumentException -> 0x0156 }
            long r29 = O3.b.p(r0, r15)     // Catch:{ IllegalArgumentException -> 0x0156 }
        L_0x00bd:
            r25 = 1
            goto L_0x0156
        L_0x00c1:
            java.lang.String r12 = "max-age"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x00fe
            long r20 = java.lang.Long.parseLong(r15)     // Catch:{ NumberFormatException -> 0x00d9 }
            r31 = 0
            int r0 = (r20 > r31 ? 1 : (r20 == r31 ? 0 : -1))
            if (r0 > 0) goto L_0x00d4
            goto L_0x00d6
        L_0x00d4:
            r33 = r20
        L_0x00d6:
            r20 = r33
            goto L_0x00bd
        L_0x00d9:
            r0 = move-exception
            r12 = r0
            java.lang.String r0 = "-?\\d+"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch:{  }
            java.lang.String r13 = "compile(...)"
            kotlin.jvm.internal.k.e(r0, r13)     // Catch:{  }
            java.util.regex.Matcher r0 = r0.matcher(r15)     // Catch:{  }
            boolean r0 = r0.matches()     // Catch:{  }
            if (r0 == 0) goto L_0x00fd
            java.lang.String r0 = "-"
            boolean r0 = d8.s.A(r15, r0, r5)     // Catch:{  }
            if (r0 == 0) goto L_0x00fa
            r31 = r33
        L_0x00fa:
            r20 = r31
            goto L_0x00bd
        L_0x00fd:
            throw r12     // Catch:{  }
        L_0x00fe:
            java.lang.String r12 = "domain"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x012b
            java.lang.String r0 = "."
            boolean r12 = d8.s.v(r15, r0, r5)     // Catch:{ IllegalArgumentException -> 0x0156 }
            if (r12 != 0) goto L_0x0123
            java.lang.String r0 = d8.l.T(r15, r0)     // Catch:{ IllegalArgumentException -> 0x0156 }
            java.lang.String r0 = r8.C1680b.b(r0)     // Catch:{ IllegalArgumentException -> 0x0156 }
            if (r0 == 0) goto L_0x011d
            r27 = r0
            r26 = 0
            goto L_0x0156
        L_0x011d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0156 }
            r0.<init>()     // Catch:{ IllegalArgumentException -> 0x0156 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0156 }
        L_0x0123:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0156 }
            java.lang.String r12 = "Failed requirement."
            r0.<init>(r12)     // Catch:{ IllegalArgumentException -> 0x0156 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0156 }
        L_0x012b:
            java.lang.String r12 = "path"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x0136
            r28 = r15
            goto L_0x0156
        L_0x0136:
            java.lang.String r12 = "secure"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x0141
            r23 = 1
            goto L_0x0156
        L_0x0141:
            java.lang.String r12 = "httponly"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x014c
            r24 = 1
            goto L_0x0156
        L_0x014c:
            java.lang.String r12 = "samesite"
            boolean r0 = r0.equalsIgnoreCase(r12)
            if (r0 == 0) goto L_0x0156
            r22 = r15
        L_0x0156:
            int r0 = r14 + 1
            r12 = 59
            r13 = 61
            goto L_0x008e
        L_0x015e:
            int r0 = (r20 > r33 ? 1 : (r20 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0165
            r16 = r33
            goto L_0x0189
        L_0x0165:
            r12 = -1
            int r0 = (r20 > r12 ? 1 : (r20 == r12 ? 0 : -1))
            if (r0 == 0) goto L_0x0187
            r12 = 9223372036854775(0x20c49ba5e353f7, double:4.663754807431093E-308)
            int r0 = (r20 > r12 ? 1 : (r20 == r12 ? 0 : -1))
            if (r0 > 0) goto L_0x0179
            r0 = 1000(0x3e8, float:1.401E-42)
            long r12 = (long) r0
            long r31 = r20 * r12
        L_0x0179:
            long r31 = r10 + r31
            int r0 = (r31 > r10 ? 1 : (r31 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x0189
            int r0 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            if (r0 <= 0) goto L_0x0184
            goto L_0x0189
        L_0x0184:
            r16 = r31
            goto L_0x0189
        L_0x0187:
            r16 = r29
        L_0x0189:
            java.lang.String r0 = r1.f22626d
            r6 = r27
            if (r6 != 0) goto L_0x0191
            r6 = r0
            goto L_0x01c3
        L_0x0191:
            boolean r9 = kotlin.jvm.internal.k.a(r0, r6)
            if (r9 == 0) goto L_0x0198
            goto L_0x01c3
        L_0x0198:
            boolean r9 = d8.s.v(r0, r6, r5)
            if (r9 == 0) goto L_0x0050
            int r9 = r0.length()
            int r10 = r6.length()
            int r9 = r9 - r10
            int r9 = r9 - r3
            char r9 = r0.charAt(r9)
            r10 = 46
            if (r9 != r10) goto L_0x0050
            d8.k r9 = r8.C1680b.f22882a
            d8.k r9 = r8.C1680b.f22882a
            r9.getClass()
            java.util.regex.Pattern r9 = r9.f15803a
            java.util.regex.Matcher r9 = r9.matcher(r0)
            boolean r9 = r9.matches()
            if (r9 != 0) goto L_0x0050
        L_0x01c3:
            int r0 = r0.length()
            int r9 = r6.length()
            if (r0 == r9) goto L_0x01d7
            D8.b r0 = D8.b.f677d
            java.lang.String r0 = r0.a(r6)
            if (r0 != 0) goto L_0x01d7
            goto L_0x0050
        L_0x01d7:
            java.lang.String r0 = "/"
            r9 = r28
            if (r9 == 0) goto L_0x01e7
            boolean r10 = d8.s.A(r9, r0, r5)
            if (r10 != 0) goto L_0x01e4
            goto L_0x01e7
        L_0x01e4:
            r21 = r9
            goto L_0x01ff
        L_0x01e7:
            java.lang.String r9 = r36.b()
            r10 = 47
            r11 = 6
            int r10 = d8.l.Q(r9, r5, r11, r10)
            if (r10 == 0) goto L_0x01fd
            java.lang.String r0 = r9.substring(r5, r10)
            java.lang.String r9 = "substring(...)"
            kotlin.jvm.internal.k.e(r0, r9)
        L_0x01fd:
            r21 = r0
        L_0x01ff:
            q8.p r0 = new q8.p
            r15 = r0
            r20 = r6
            r15.<init>(r16, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L_0x0207:
            if (r0 != 0) goto L_0x020a
            goto L_0x0214
        L_0x020a:
            if (r8 != 0) goto L_0x0211
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x0211:
            r8.add(r0)
        L_0x0214:
            int r7 = r7 + r3
            goto L_0x002a
        L_0x0217:
            if (r8 == 0) goto L_0x0223
            java.util.List r6 = java.util.Collections.unmodifiableList(r8)
            java.lang.String r0 = "unmodifiableList(...)"
            kotlin.jvm.internal.k.e(r6, r0)
            goto L_0x0224
        L_0x0223:
            r6 = 0
        L_0x0224:
            if (r6 != 0) goto L_0x0228
            I7.s r6 = I7.s.f2836a
        L_0x0228:
            r6.isEmpty()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.e.b(q8.q, q8.v, q8.t):void");
    }
}
