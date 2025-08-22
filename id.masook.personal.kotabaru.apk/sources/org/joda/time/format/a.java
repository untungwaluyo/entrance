package org.joda.time.format;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f21616a = new ConcurrentHashMap();

    static {
        new AtomicReferenceArray(25);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0118, code lost:
        if (r11 <= 2) goto L_0x011a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x011a, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x018a, code lost:
        if (r14 <= 2) goto L_0x018c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static Q8.C0157a a(java.lang.String r16) {
        /*
            r0 = r16
            if (r0 == 0) goto L_0x0239
            int r1 = r16.length()
            if (r1 == 0) goto L_0x0239
            java.util.concurrent.ConcurrentHashMap r1 = f21616a
            java.lang.Object r2 = r1.get(r0)
            Q8.a r2 = (Q8.C0157a) r2
            if (r2 != 0) goto L_0x0238
            I2.o r2 = new I2.o
            r2.<init>()
            int r3 = r16.length()
            r4 = 1
            int[] r5 = new int[r4]
            r6 = 0
            r7 = 0
        L_0x0022:
            if (r7 >= r3) goto L_0x0223
            r5[r6] = r7
            java.lang.String r7 = b(r0, r5)
            r8 = r5[r6]
            int r9 = r7.length()
            if (r9 != 0) goto L_0x0034
            goto L_0x0223
        L_0x0034:
            char r10 = r7.charAt(r6)
            r11 = 39
            if (r10 == r11) goto L_0x0205
            r11 = 75
            r12 = 2
            if (r10 == r11) goto L_0x01ff
            r11 = 3
            r13 = 77
            r14 = 4
            if (r10 == r13) goto L_0x01e4
            r13 = 83
            if (r10 == r13) goto L_0x01de
            r13 = 97
            if (r10 == r13) goto L_0x01d8
            r13 = 104(0x68, float:1.46E-43)
            if (r10 == r13) goto L_0x01d2
            r13 = 107(0x6b, float:1.5E-43)
            if (r10 == r13) goto L_0x01cc
            r13 = 109(0x6d, float:1.53E-43)
            if (r10 == r13) goto L_0x01c6
            r13 = 115(0x73, float:1.61E-43)
            if (r10 == r13) goto L_0x01c0
            r13 = 71
            if (r10 == r13) goto L_0x01ba
            r13 = 72
            if (r10 == r13) goto L_0x01b3
            r13 = 89
            if (r10 == r13) goto L_0x00f9
            r15 = 90
            r13 = 0
            if (r10 == r15) goto L_0x00d8
            r15 = 100
            if (r10 == r15) goto L_0x00d1
            r15 = 101(0x65, float:1.42E-43)
            if (r10 == r15) goto L_0x00ca
            switch(r10) {
                case 67: goto L_0x00c3;
                case 68: goto L_0x00bc;
                case 69: goto L_0x00a7;
                default: goto L_0x007b;
            }
        L_0x007b:
            switch(r10) {
                case 119: goto L_0x00a0;
                case 120: goto L_0x00f9;
                case 121: goto L_0x00f9;
                case 122: goto L_0x008a;
                default: goto L_0x007e;
            }
        L_0x007e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Illegal pattern component: "
            java.lang.String r1 = r1.concat(r7)
            r0.<init>(r1)
            throw r0
        L_0x008a:
            if (r9 < r14) goto L_0x0096
            Q8.k r7 = new Q8.k
            r7.<init>(r6)
            r2.d(r7, r13)
            goto L_0x021f
        L_0x0096:
            Q8.k r7 = new Q8.k
            r7.<init>(r4)
            r2.d(r7, r7)
            goto L_0x021f
        L_0x00a0:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21373k
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x00a7:
            if (r9 < r14) goto L_0x00b0
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21374l
            r2.m(r7)
            goto L_0x021f
        L_0x00b0:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21374l
            Q8.j r9 = new Q8.j
            r9.<init>(r7, r4)
            r2.e(r9)
            goto L_0x021f
        L_0x00bc:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21369f
            r2.f(r7, r9, r11)
            goto L_0x021f
        L_0x00c3:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21366c
            r2.l(r7, r9, r9)
            goto L_0x021f
        L_0x00ca:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21374l
            r2.f(r7, r9, r4)
            goto L_0x021f
        L_0x00d1:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21371h
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x00d8:
            java.lang.String r7 = "Z"
            if (r9 != r4) goto L_0x00e6
            Q8.l r9 = new Q8.l
            r9.<init>(r12, r13, r7, r6)
            r2.e(r9)
            goto L_0x021f
        L_0x00e6:
            if (r9 != r12) goto L_0x00f2
            Q8.l r9 = new Q8.l
            r9.<init>(r12, r13, r7, r4)
            r2.e(r9)
            goto L_0x021f
        L_0x00f2:
            org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId r7 = org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId.f21610a
            r2.d(r7, r7)
            goto L_0x021f
        L_0x00f9:
            r7 = 120(0x78, float:1.68E-43)
            if (r9 != r12) goto L_0x016d
            int r9 = r8 + 1
            if (r9 >= r3) goto L_0x0124
            r9 = r5[r6]
            int r9 = r9 + r4
            r5[r6] = r9
            java.lang.String r9 = b(r0, r5)
            int r11 = r9.length()
            if (r11 <= 0) goto L_0x011c
            char r9 = r9.charAt(r6)
            switch(r9) {
                case 67: goto L_0x011a;
                case 68: goto L_0x011a;
                case 70: goto L_0x011a;
                case 72: goto L_0x011a;
                case 75: goto L_0x011a;
                case 77: goto L_0x0118;
                case 83: goto L_0x011a;
                case 87: goto L_0x011a;
                case 89: goto L_0x011a;
                case 99: goto L_0x011a;
                case 100: goto L_0x011a;
                case 101: goto L_0x011a;
                case 104: goto L_0x011a;
                case 107: goto L_0x011a;
                case 109: goto L_0x011a;
                case 115: goto L_0x011a;
                case 119: goto L_0x011a;
                case 120: goto L_0x011a;
                case 121: goto L_0x011a;
                default: goto L_0x0117;
            }
        L_0x0117:
            goto L_0x011c
        L_0x0118:
            if (r11 > r12) goto L_0x011c
        L_0x011a:
            r9 = 1
            goto L_0x011d
        L_0x011c:
            r9 = 0
        L_0x011d:
            r9 = r9 ^ r4
            r11 = r5[r6]
            int r11 = r11 - r4
            r5[r6] = r11
            goto L_0x0125
        L_0x0124:
            r9 = 1
        L_0x0125:
            if (r10 == r7) goto L_0x014a
            org.joda.time.DateTime r7 = new org.joda.time.DateTime
            r7.<init>()
            N8.a r10 = r7.a()
            N8.b r10 = r10.M()
            long r11 = r7.b()
            int r7 = r10.c(r11)
            int r7 = r7 + -30
            Q8.m r10 = new Q8.m
            org.joda.time.DateTimeFieldType r11 = org.joda.time.DateTimeFieldType.f21368e
            r10.<init>(r11, r7, r9)
            r2.e(r10)
            goto L_0x021f
        L_0x014a:
            org.joda.time.DateTime r7 = new org.joda.time.DateTime
            r7.<init>()
            N8.a r10 = r7.a()
            N8.b r10 = r10.H()
            long r11 = r7.b()
            int r7 = r10.c(r11)
            int r7 = r7 + -30
            Q8.m r10 = new Q8.m
            org.joda.time.DateTimeFieldType r11 = org.joda.time.DateTimeFieldType.j
            r10.<init>(r11, r7, r9)
            r2.e(r10)
            goto L_0x021f
        L_0x016d:
            int r11 = r8 + 1
            r13 = 9
            if (r11 >= r3) goto L_0x0192
            r11 = r5[r6]
            int r11 = r11 + r4
            r5[r6] = r11
            java.lang.String r11 = b(r0, r5)
            int r14 = r11.length()
            if (r14 <= 0) goto L_0x018d
            char r11 = r11.charAt(r6)
            switch(r11) {
                case 67: goto L_0x018c;
                case 68: goto L_0x018c;
                case 70: goto L_0x018c;
                case 72: goto L_0x018c;
                case 75: goto L_0x018c;
                case 77: goto L_0x018a;
                case 83: goto L_0x018c;
                case 87: goto L_0x018c;
                case 89: goto L_0x018c;
                case 99: goto L_0x018c;
                case 100: goto L_0x018c;
                case 101: goto L_0x018c;
                case 104: goto L_0x018c;
                case 107: goto L_0x018c;
                case 109: goto L_0x018c;
                case 115: goto L_0x018c;
                case 119: goto L_0x018c;
                case 120: goto L_0x018c;
                case 121: goto L_0x018c;
                default: goto L_0x0189;
            }
        L_0x0189:
            goto L_0x018d
        L_0x018a:
            if (r14 > r12) goto L_0x018d
        L_0x018c:
            r13 = r9
        L_0x018d:
            r11 = r5[r6]
            int r11 = r11 - r4
            r5[r6] = r11
        L_0x0192:
            r11 = 89
            if (r10 == r11) goto L_0x01ac
            if (r10 == r7) goto L_0x01a5
            r7 = 121(0x79, float:1.7E-43)
            if (r10 == r7) goto L_0x019e
            goto L_0x021f
        L_0x019e:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21368e
            r2.l(r7, r9, r13)
            goto L_0x021f
        L_0x01a5:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.j
            r2.l(r7, r9, r13)
            goto L_0x021f
        L_0x01ac:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21365b
            r2.f(r7, r9, r13)
            goto L_0x021f
        L_0x01b3:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21379q
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x01ba:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21364a
            r2.m(r7)
            goto L_0x021f
        L_0x01c0:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21383u
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x01c6:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21381s
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x01cc:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21378p
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x01d2:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21377o
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x01d8:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21375m
            r2.m(r7)
            goto L_0x021f
        L_0x01de:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21382t
            r2.h(r7, r9, r9)
            goto L_0x021f
        L_0x01e4:
            if (r9 < r11) goto L_0x01f9
            if (r9 < r14) goto L_0x01ee
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21370g
            r2.m(r7)
            goto L_0x021f
        L_0x01ee:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21370g
            Q8.j r9 = new Q8.j
            r9.<init>(r7, r4)
            r2.e(r9)
            goto L_0x021f
        L_0x01f9:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21370g
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x01ff:
            org.joda.time.DateTimeFieldType r7 = org.joda.time.DateTimeFieldType.f21376n
            r2.f(r7, r9, r12)
            goto L_0x021f
        L_0x0205:
            java.lang.String r7 = r7.substring(r4)
            int r9 = r7.length()
            if (r9 != r4) goto L_0x0217
            char r7 = r7.charAt(r6)
            r2.i(r7)
            goto L_0x021f
        L_0x0217:
            java.lang.String r9 = new java.lang.String
            r9.<init>(r7)
            r2.j(r9)
        L_0x021f:
            int r7 = r8 + 1
            goto L_0x0022
        L_0x0223:
            Q8.a r2 = r2.r()
            int r3 = r1.size()
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 >= r4) goto L_0x0238
            java.lang.Object r0 = r1.putIfAbsent(r0, r2)
            Q8.a r0 = (Q8.C0157a) r0
            if (r0 == 0) goto L_0x0238
            r2 = r0
        L_0x0238:
            return r2
        L_0x0239:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid pattern specification: Pattern is null or empty"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.a.a(java.lang.String):Q8.a");
    }

    public static String b(String str, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int i6 = iArr[0];
        int length = str.length();
        char charAt = str.charAt(i6);
        if ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z')) {
            sb.append(charAt);
            while (true) {
                int i9 = i6 + 1;
                if (i9 >= length || str.charAt(i9) != charAt) {
                    break;
                }
                sb.append(charAt);
                i6 = i9;
            }
        } else {
            sb.append('\'');
            boolean z9 = false;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                char charAt2 = str.charAt(i6);
                if (charAt2 == '\'') {
                    int i10 = i6 + 1;
                    if (i10 >= length || str.charAt(i10) != '\'') {
                        z9 = !z9;
                    } else {
                        sb.append(charAt2);
                        i6 = i10;
                    }
                } else if (z9 || ((charAt2 < 'A' || charAt2 > 'Z') && (charAt2 < 'a' || charAt2 > 'z'))) {
                    sb.append(charAt2);
                }
                i6++;
            }
            i6--;
        }
        iArr[0] = i6;
        return sb.toString();
    }
}
