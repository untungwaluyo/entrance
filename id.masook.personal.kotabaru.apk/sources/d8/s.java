package d8;

import kotlin.jvm.internal.k;
import v7.C1806a;

public abstract class s extends r {
    public static boolean A(String str, String str2, boolean z9) {
        k.f(str, "<this>");
        k.f(str2, "prefix");
        if (!z9) {
            return str.startsWith(str2);
        }
        return x(str, str2, z9, 0, 0, str2.length());
    }

    public static Integer B(String str) {
        int i6;
        boolean z9;
        Integer valueOf;
        int i9;
        C1806a.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char charAt = str.charAt(0);
        int i11 = -2147483647;
        if (k.i(charAt, 48) < 0) {
            i6 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z9 = false;
            } else if (charAt != '-') {
                return null;
            } else {
                i11 = Integer.MIN_VALUE;
                z9 = true;
            }
        } else {
            z9 = false;
            i6 = 0;
        }
        int i12 = -59652323;
        while (i6 < length) {
            int digit = Character.digit(str.charAt(i6), 10);
            if (digit < 0) {
                return null;
            }
            if ((i10 < i12 && (i12 != -59652323 || i10 < (i12 = i11 / 10))) || (i9 = i10 * 10) < i11 + digit) {
                return null;
            }
            i10 = i9 - digit;
            i6++;
        }
        if (z9) {
            valueOf = Integer.valueOf(i10);
        } else {
            valueOf = Integer.valueOf(-i10);
        }
        return valueOf;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Long C(java.lang.String r18) {
        /*
            r0 = r18
            r1 = 10
            v7.C1806a.a(r1)
            int r2 = r18.length()
            r3 = 0
            if (r2 != 0) goto L_0x0010
            goto L_0x007c
        L_0x0010:
            r4 = 0
            char r5 = r0.charAt(r4)
            r6 = 48
            int r6 = kotlin.jvm.internal.k.i(r5, r6)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r6 >= 0) goto L_0x0034
            r6 = 1
            if (r2 != r6) goto L_0x0026
            goto L_0x007c
        L_0x0026:
            r9 = 43
            if (r5 == r9) goto L_0x0033
            r4 = 45
            if (r5 == r4) goto L_0x002f
            goto L_0x007c
        L_0x002f:
            r7 = -9223372036854775808
            r4 = 1
            goto L_0x0035
        L_0x0033:
            r4 = 1
        L_0x0034:
            r6 = 0
        L_0x0035:
            r9 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r11 = 0
            r13 = r9
        L_0x003d:
            if (r4 >= r2) goto L_0x006e
            char r5 = r0.charAt(r4)
            int r5 = java.lang.Character.digit(r5, r1)
            if (r5 >= 0) goto L_0x004a
            goto L_0x007c
        L_0x004a:
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L_0x005a
            int r15 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r15 != 0) goto L_0x007c
            long r13 = (long) r1
            long r13 = r7 / r13
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L_0x005a
            goto L_0x007c
        L_0x005a:
            long r9 = (long) r1
            long r11 = r11 * r9
            long r9 = (long) r5
            long r16 = r7 + r9
            int r5 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r5 >= 0) goto L_0x0065
            goto L_0x007c
        L_0x0065:
            long r11 = r11 - r9
            int r4 = r4 + 1
            r9 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            goto L_0x003d
        L_0x006e:
            if (r6 == 0) goto L_0x0076
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
        L_0x0074:
            r3 = r0
            goto L_0x007c
        L_0x0076:
            long r0 = -r11
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L_0x0074
        L_0x007c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.s.C(java.lang.String):java.lang.Long");
    }

    public static boolean v(String str, String str2, boolean z9) {
        k.f(str, "<this>");
        k.f(str2, "suffix");
        if (!z9) {
            return str.endsWith(str2);
        }
        return x(str, str2, true, str.length() - str2.length(), 0, str2.length());
    }

    public static boolean w(String str, String str2, boolean z9) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        } else if (!z9) {
            return str.equals(str2);
        } else {
            return str.equalsIgnoreCase(str2);
        }
    }

    public static boolean x(String str, String str2, boolean z9, int i6, int i9, int i10) {
        k.f(str, "<this>");
        k.f(str2, "other");
        if (!z9) {
            return str.regionMatches(i6, str2, i9, i10);
        }
        return str.regionMatches(z9, i6, str2, i9, i10);
    }

    public static String y(String str, String str2, String str3) {
        k.f(str, "<this>");
        k.f(str2, "oldValue");
        k.f(str3, "newValue");
        int I5 = l.I(str, str2, 0, false);
        if (I5 < 0) {
            return str;
        }
        int length = str2.length();
        int i6 = 1;
        if (length >= 1) {
            i6 = length;
        }
        int length2 = str3.length() + (str.length() - length);
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            int i9 = 0;
            do {
                sb.append(str, i9, I5);
                sb.append(str3);
                i9 = I5 + length;
                if (I5 >= str.length() || (I5 = l.I(str, str2, I5 + i6, false)) <= 0) {
                    sb.append(str, i9, str.length());
                    String sb2 = sb.toString();
                    k.e(sb2, "toString(...)");
                }
                sb.append(str, i9, I5);
                sb.append(str3);
                i9 = I5 + length;
                break;
            } while ((I5 = l.I(str, str2, I5 + i6, false)) <= 0);
            sb.append(str, i9, str.length());
            String sb22 = sb.toString();
            k.e(sb22, "toString(...)");
            return sb22;
        }
        throw new OutOfMemoryError();
    }

    public static boolean z(int i6, String str, String str2, boolean z9) {
        k.f(str, "<this>");
        if (!z9) {
            return str.startsWith(str2, i6);
        }
        return x(str, str2, z9, i6, 0, str2.length());
    }
}
