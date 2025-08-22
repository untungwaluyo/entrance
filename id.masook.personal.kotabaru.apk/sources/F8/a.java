package F8;

import kotlin.jvm.internal.k;
import r8.C1681c;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f1358a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(String str, int i6, int i9, String str2, int i10) {
        int i11;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        if ((i10 & 1) != 0) {
            i11 = 0;
        } else {
            i11 = i6;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        int i12 = i9;
        if ((i10 & 8) != 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if ((i10 & 32) != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if ((i10 & 64) != 0) {
            z12 = false;
        } else {
            z12 = true;
        }
        k.f(str, "<this>");
        return b(str, i11, i12, str2, z9, z10, z11, z12, 128);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: I8.i} */
    /* JADX WARNING: type inference failed for: r8v1, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(java.lang.String r17, int r18, int r19, java.lang.String r20, boolean r21, boolean r22, boolean r23, boolean r24, int r25) {
        /*
            r0 = r17
            r1 = r20
            r2 = r25 & 1
            r3 = 0
            if (r2 == 0) goto L_0x000b
            r2 = 0
            goto L_0x000d
        L_0x000b:
            r2 = r18
        L_0x000d:
            r4 = r25 & 2
            if (r4 == 0) goto L_0x0016
            int r4 = r17.length()
            goto L_0x0018
        L_0x0016:
            r4 = r19
        L_0x0018:
            r5 = r25 & 8
            if (r5 == 0) goto L_0x001e
            r5 = 0
            goto L_0x0020
        L_0x001e:
            r5 = r21
        L_0x0020:
            r6 = r25 & 16
            if (r6 == 0) goto L_0x0026
            r6 = 0
            goto L_0x0028
        L_0x0026:
            r6 = r22
        L_0x0028:
            r7 = r25 & 64
            if (r7 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r3 = r24
        L_0x002f:
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.k.f(r0, r7)
            r7 = r2
        L_0x0035:
            if (r7 >= r4) goto L_0x010a
            int r8 = r0.codePointAt(r7)
            r9 = 128(0x80, float:1.794E-43)
            r10 = 32
            r11 = 43
            r12 = 37
            r13 = 127(0x7f, float:1.78E-43)
            if (r8 < r10) goto L_0x006b
            if (r8 == r13) goto L_0x006b
            if (r8 < r9) goto L_0x004d
            if (r3 == 0) goto L_0x006b
        L_0x004d:
            char r14 = (char) r8
            boolean r14 = d8.l.E(r1, r14)
            if (r14 != 0) goto L_0x006b
            if (r8 != r12) goto L_0x0060
            if (r5 == 0) goto L_0x006b
            if (r6 == 0) goto L_0x0060
            boolean r14 = c(r0, r7, r4)
            if (r14 == 0) goto L_0x006b
        L_0x0060:
            if (r8 != r11) goto L_0x0065
            if (r23 == 0) goto L_0x0065
            goto L_0x006b
        L_0x0065:
            int r8 = java.lang.Character.charCount(r8)
            int r7 = r7 + r8
            goto L_0x0035
        L_0x006b:
            I8.i r8 = new I8.i
            r8.<init>()
            r8.M0(r0, r2, r7)
            r2 = 0
        L_0x0074:
            if (r7 >= r4) goto L_0x0105
            int r14 = r0.codePointAt(r7)
            if (r5 == 0) goto L_0x008d
            r15 = 9
            if (r14 == r15) goto L_0x00c7
            r15 = 10
            if (r14 == r15) goto L_0x00c7
            r15 = 12
            if (r14 == r15) goto L_0x00c7
            r15 = 13
            if (r14 != r15) goto L_0x008d
            goto L_0x00c7
        L_0x008d:
            java.lang.String r15 = "+"
            if (r14 != r10) goto L_0x0099
            java.lang.String r12 = " !\"#$&'()+,/:;<=>?@[\\]^`{|}~"
            if (r1 != r12) goto L_0x0099
            r8.L0(r15)
            goto L_0x00c7
        L_0x0099:
            if (r14 != r11) goto L_0x00a6
            if (r23 == 0) goto L_0x00a6
            if (r5 == 0) goto L_0x00a0
            goto L_0x00a2
        L_0x00a0:
            java.lang.String r15 = "%2B"
        L_0x00a2:
            r8.L0(r15)
            goto L_0x00c7
        L_0x00a6:
            if (r14 < r10) goto L_0x00ca
            if (r14 == r13) goto L_0x00ca
            if (r14 < r9) goto L_0x00ae
            if (r3 == 0) goto L_0x00ca
        L_0x00ae:
            char r12 = (char) r14
            boolean r12 = d8.l.E(r1, r12)
            if (r12 != 0) goto L_0x00ca
            r12 = 37
            if (r14 != r12) goto L_0x00c4
            if (r5 == 0) goto L_0x00ca
            if (r6 == 0) goto L_0x00c4
            boolean r12 = c(r0, r7, r4)
            if (r12 != 0) goto L_0x00c4
            goto L_0x00ca
        L_0x00c4:
            r8.N0(r14)
        L_0x00c7:
            r9 = 37
            goto L_0x00fa
        L_0x00ca:
            if (r2 != 0) goto L_0x00d1
            I8.i r2 = new I8.i
            r2.<init>()
        L_0x00d1:
            r2.N0(r14)
        L_0x00d4:
            boolean r12 = r2.p()
            if (r12 != 0) goto L_0x00c7
            byte r12 = r2.r0()
            r15 = r12 & 255(0xff, float:3.57E-43)
            r9 = 37
            r8.H0(r9)
            char[] r16 = f1358a
            int r15 = r15 >> 4
            r15 = r15 & 15
            char r15 = r16[r15]
            r8.H0(r15)
            r12 = r12 & 15
            char r12 = r16[r12]
            r8.H0(r12)
            r9 = 128(0x80, float:1.794E-43)
            goto L_0x00d4
        L_0x00fa:
            int r12 = java.lang.Character.charCount(r14)
            int r7 = r7 + r12
            r9 = 128(0x80, float:1.794E-43)
            r12 = 37
            goto L_0x0074
        L_0x0105:
            java.lang.String r0 = r8.A0()
            goto L_0x0113
        L_0x010a:
            java.lang.String r0 = r0.substring(r2, r4)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.k.e(r0, r1)
        L_0x0113:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F8.a.b(java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, int):java.lang.String");
    }

    public static final boolean c(String str, int i6, int i9) {
        k.f(str, "<this>");
        int i10 = i6 + 2;
        if (i10 >= i9 || str.charAt(i6) != '%' || C1681c.m(str.charAt(i6 + 1)) == -1 || C1681c.m(str.charAt(i10)) == -1) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [I8.i, java.lang.Object] */
    public static String d(String str, int i6, int i9, int i10) {
        int i11;
        int i12;
        boolean z9 = false;
        if ((i10 & 1) != 0) {
            i6 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        if ((i10 & 4) == 0) {
            z9 = true;
        }
        k.f(str, "<this>");
        int i13 = i6;
        while (i11 < i9) {
            char charAt = str.charAt(i11);
            if (charAt == '%' || (charAt == '+' && z9)) {
                ? obj = new Object();
                obj.M0(str, i6, i11);
                while (i11 < i9) {
                    int codePointAt = str.codePointAt(i11);
                    if (codePointAt == 37 && (i12 = i11 + 2) < i9) {
                        int m4 = C1681c.m(str.charAt(i11 + 1));
                        int m9 = C1681c.m(str.charAt(i12));
                        if (!(m4 == -1 || m9 == -1)) {
                            obj.H0((m4 << 4) + m9);
                            i11 = Character.charCount(codePointAt) + i12;
                        }
                    } else if (codePointAt == 43 && z9) {
                        obj.H0(32);
                        i11++;
                    }
                    obj.N0(codePointAt);
                    i11 += Character.charCount(codePointAt);
                }
                return obj.A0();
            }
            i13 = i11 + 1;
        }
        String substring = str.substring(i6, i9);
        k.e(substring, "substring(...)");
        return substring;
    }
}
