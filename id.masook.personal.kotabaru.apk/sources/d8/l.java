package d8;

import A1.c;
import I7.m;
import I7.o;
import V3.b;
import a8.C0271a;
import a8.C0273c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import v7.C1806a;

public abstract class l extends s {
    /* JADX WARNING: Removed duplicated region for block: B:4:0x0019 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean D(java.lang.CharSequence r9, java.lang.CharSequence r10, boolean r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.k.f(r9, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.k.f(r10, r0)
            boolean r0 = r10 instanceof java.lang.String
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x001b
            java.lang.String r10 = (java.lang.String) r10
            r0 = 2
            int r9 = L(r9, r10, r1, r11, r0)
            if (r9 < 0) goto L_0x002b
        L_0x0019:
            r1 = 1
            goto L_0x002b
        L_0x001b:
            int r6 = r9.length()
            r8 = 0
            r5 = 0
            r3 = r9
            r4 = r10
            r7 = r11
            int r9 = J(r3, r4, r5, r6, r7, r8)
            if (r9 < 0) goto L_0x002b
            goto L_0x0019
        L_0x002b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.l.D(java.lang.CharSequence, java.lang.CharSequence, boolean):boolean");
    }

    public static boolean E(CharSequence charSequence, char c9) {
        k.f(charSequence, "<this>");
        if (K(charSequence, c9, 0, 2) >= 0) {
            return true;
        }
        return false;
    }

    public static String F(int i6, String str) {
        k.f(str, "<this>");
        if (i6 >= 0) {
            int length = str.length();
            if (i6 > length) {
                i6 = length;
            }
            String substring = str.substring(i6);
            k.e(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(c.g(i6, "Requested character count ", " is less than zero.").toString());
    }

    public static boolean G(String str, char c9) {
        if (str.length() <= 0 || !C1806a.f(str.charAt(H(str)), c9, false)) {
            return false;
        }
        return true;
    }

    public static final int H(CharSequence charSequence) {
        k.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int I(CharSequence charSequence, String str, int i6, boolean z9) {
        k.f(charSequence, "<this>");
        k.f(str, "string");
        if (!z9 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i6);
        }
        return J(charSequence, str, i6, charSequence.length(), z9, false);
    }

    public static final int J(CharSequence charSequence, CharSequence charSequence2, int i6, int i9, boolean z9, boolean z10) {
        C0271a aVar;
        if (!z10) {
            if (i6 < 0) {
                i6 = 0;
            }
            int length = charSequence.length();
            if (i9 > length) {
                i9 = length;
            }
            aVar = new C0271a(i6, i9, 1);
        } else {
            int H8 = H(charSequence);
            if (i6 > H8) {
                i6 = H8;
            }
            if (i9 < 0) {
                i9 = 0;
            }
            aVar = new C0271a(i6, i9, -1);
        }
        boolean z11 = charSequence instanceof String;
        int i10 = aVar.f6750c;
        int i11 = aVar.f6749b;
        int i12 = aVar.f6748a;
        if (!z11 || !(charSequence2 instanceof String)) {
            if ((i10 > 0 && i12 <= i11) || (i10 < 0 && i11 <= i12)) {
                while (true) {
                    if (!S(charSequence2, 0, charSequence, i12, charSequence2.length(), z9)) {
                        if (i12 == i11) {
                            break;
                        }
                        i12 += i10;
                    } else {
                        return i12;
                    }
                }
            }
        } else if ((i10 > 0 && i12 <= i11) || (i10 < 0 && i11 <= i12)) {
            while (true) {
                String str = (String) charSequence2;
                if (!s.x(str, (String) charSequence, z9, 0, i12, str.length())) {
                    if (i12 == i11) {
                        break;
                    }
                    i12 += i10;
                } else {
                    return i12;
                }
            }
        }
        return -1;
    }

    public static int K(CharSequence charSequence, char c9, int i6, int i9) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        k.f(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c9, i6);
        }
        return M(charSequence, new char[]{c9}, i6, false);
    }

    public static /* synthetic */ int L(CharSequence charSequence, String str, int i6, boolean z9, int i9) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return I(charSequence, str, i6, z9);
    }

    public static final int M(CharSequence charSequence, char[] cArr, int i6, boolean z9) {
        k.f(charSequence, "<this>");
        if (z9 || cArr.length != 1 || !(charSequence instanceof String)) {
            if (i6 < 0) {
                i6 = 0;
            }
            int H8 = H(charSequence);
            if (i6 > H8) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(i6);
                for (char f9 : cArr) {
                    if (C1806a.f(f9, charAt, z9)) {
                        return i6;
                    }
                }
                if (i6 == H8) {
                    return -1;
                }
                i6++;
            }
        } else {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            } else if (length == 1) {
                return ((String) charSequence).indexOf(cArr[0], i6);
            } else {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static boolean N(CharSequence charSequence) {
        k.f(charSequence, "<this>");
        for (int i6 = 0; i6 < charSequence.length(); i6++) {
            if (!C1806a.j(charSequence.charAt(i6))) {
                return false;
            }
        }
        return true;
    }

    public static char O(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(H(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int P(int i6, String str, String str2) {
        int i9;
        if ((i6 & 2) != 0) {
            i9 = H(str);
        } else {
            i9 = 0;
        }
        k.f(str, "<this>");
        k.f(str2, "string");
        return str.lastIndexOf(str2, i9);
    }

    public static int Q(String str, int i6, int i9, char c9) {
        if ((i9 & 2) != 0) {
            i6 = H(str);
        }
        k.f(str, "<this>");
        return str.lastIndexOf(c9, i6);
    }

    public static String R(int i6, String str) {
        CharSequence charSequence;
        k.f(str, "<this>");
        if (i6 >= 0) {
            if (i6 <= str.length()) {
                charSequence = str.subSequence(0, str.length());
            } else {
                StringBuilder sb = new StringBuilder(i6);
                int length = i6 - str.length();
                int i9 = 1;
                if (1 <= length) {
                    while (true) {
                        sb.append('0');
                        if (i9 == length) {
                            break;
                        }
                        i9++;
                    }
                }
                sb.append(str);
                charSequence = sb;
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(c.g(i6, "Desired length ", " is less than zero."));
    }

    public static final boolean S(CharSequence charSequence, int i6, CharSequence charSequence2, int i9, int i10, boolean z9) {
        k.f(charSequence, "<this>");
        k.f(charSequence2, "other");
        if (i9 < 0 || i6 < 0 || i6 > charSequence.length() - i10 || i9 > charSequence2.length() - i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!C1806a.f(charSequence.charAt(i6 + i11), charSequence2.charAt(i9 + i11), z9)) {
                return false;
            }
        }
        return true;
    }

    public static String T(String str, String str2) {
        if (!s.A(str, str2, false)) {
            return str;
        }
        String substring = str.substring(str2.length());
        k.e(substring, "substring(...)");
        return substring;
    }

    public static StringBuilder U(CharSequence charSequence, C0273c cVar, String str) {
        k.f(charSequence, "<this>");
        k.f(cVar, "range");
        k.f(str, "replacement");
        int i6 = cVar.f6749b + 1;
        int i9 = cVar.f6748a;
        if (i6 >= i9) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i9);
            sb.append(str);
            sb.append(charSequence, i6, charSequence.length());
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i6 + ") is less than start index (" + i9 + ").");
    }

    public static final void V(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException(j.e(i6, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List W(CharSequence charSequence, String str, int i6) {
        boolean z9;
        V(i6);
        int I5 = I(charSequence, str, 0, false);
        if (I5 == -1 || i6 == 1) {
            return b.F(charSequence.toString());
        }
        if (i6 > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        int i9 = 10;
        if (z9 && i6 <= 10) {
            i9 = i6;
        }
        ArrayList arrayList = new ArrayList(i9);
        int i10 = 0;
        do {
            arrayList.add(charSequence.subSequence(i10, I5).toString());
            i10 = str.length() + I5;
            if ((z9 && arrayList.size() == i6 - 1) || (I5 = I(charSequence, str, i10, false)) == -1) {
                arrayList.add(charSequence.subSequence(i10, charSequence.length()).toString());
            }
            arrayList.add(charSequence.subSequence(i10, I5).toString());
            i10 = str.length() + I5;
            break;
        } while ((I5 = I(charSequence, str, i10, false)) == -1);
        arrayList.add(charSequence.subSequence(i10, charSequence.length()).toString());
        return arrayList;
    }

    public static List X(CharSequence charSequence, String[] strArr, int i6) {
        int i9;
        if ((i6 & 4) != 0) {
            i9 = 0;
        } else {
            i9 = 2;
        }
        k.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return W(charSequence, str, i9);
            }
        }
        V(i9);
        I7.k kVar = new I7.k(new c(charSequence, i9, new t(m.V(strArr), 1)), 1);
        ArrayList arrayList = new ArrayList(o.L(kVar));
        Iterator it = kVar.iterator();
        while (true) {
            C0858b bVar = (C0858b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            C0273c cVar = (C0273c) bVar.next();
            k.f(cVar, "range");
            arrayList.add(charSequence.subSequence(cVar.f6748a, cVar.f6749b + 1).toString());
        }
    }

    public static List Y(String str, char[] cArr) {
        k.f(str, "<this>");
        if (cArr.length == 1) {
            return W(str, String.valueOf(cArr[0]), 0);
        }
        V(0);
        I7.k kVar = new I7.k(new c(str, 0, new t(cArr, 0)), 1);
        ArrayList arrayList = new ArrayList(o.L(kVar));
        Iterator it = kVar.iterator();
        while (true) {
            C0858b bVar = (C0858b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            C0273c cVar = (C0273c) bVar.next();
            k.f(cVar, "range");
            arrayList.add(str.subSequence(cVar.f6748a, cVar.f6749b + 1).toString());
        }
    }

    public static String Z(String str, C0273c cVar) {
        k.f(cVar, "range");
        String substring = str.substring(cVar.f6748a, cVar.f6749b + 1);
        k.e(substring, "substring(...)");
        return substring;
    }

    public static String a0(String str, String str2) {
        k.f(str2, "delimiter");
        int L9 = L(str, str2, 0, false, 6);
        if (L9 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + L9, str.length());
        k.e(substring, "substring(...)");
        return substring;
    }

    public static String b0(char c9, String str, String str2) {
        int Q = Q(str, 0, 6, c9);
        if (Q == -1) {
            return str2;
        }
        String substring = str.substring(Q + 1, str.length());
        k.e(substring, "substring(...)");
        return substring;
    }

    public static String c0(String str) {
        k.f(str, "<this>");
        int Q = Q(str, 0, 6, '/');
        if (Q == -1) {
            return "";
        }
        String substring = str.substring(0, Q);
        k.e(substring, "substring(...)");
        return substring;
    }

    public static String d0(int i6, String str) {
        k.f(str, "<this>");
        if (i6 >= 0) {
            int length = str.length();
            if (i6 > length) {
                i6 = length;
            }
            String substring = str.substring(0, i6);
            k.e(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(c.g(i6, "Requested character count ", " is less than zero.").toString());
    }

    public static CharSequence e0(String str) {
        int i6;
        k.f(str, "<this>");
        int length = str.length() - 1;
        int i9 = 0;
        boolean z9 = false;
        while (i9 <= length) {
            if (!z9) {
                i6 = i9;
            } else {
                i6 = length;
            }
            boolean j = C1806a.j(str.charAt(i6));
            if (!z9) {
                if (!j) {
                    z9 = true;
                } else {
                    i9++;
                }
            } else if (!j) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i9, length + 1);
    }

    public static String f0(String str, char... cArr) {
        Object obj;
        boolean z9;
        k.f(str, "<this>");
        int length = str.length();
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                obj = "";
                break;
            }
            char charAt = str.charAt(i6);
            int length2 = cArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length2) {
                    i9 = -1;
                    break;
                } else if (charAt == cArr[i9]) {
                    break;
                } else {
                    i9++;
                }
            }
            if (i9 >= 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9) {
                obj = str.subSequence(i6, str.length());
                break;
            }
            i6++;
        }
        return obj.toString();
    }
}
