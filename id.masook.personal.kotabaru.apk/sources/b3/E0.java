package b3;

import android.os.Bundle;
import java.util.EnumMap;

public final class E0 {

    /* renamed from: c  reason: collision with root package name */
    public static final E0 f8071c = new E0(100);

    /* renamed from: a  reason: collision with root package name */
    public final EnumMap f8072a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8073b;

    public E0(int i6) {
        EnumMap enumMap = new EnumMap(D0.class);
        this.f8072a = enumMap;
        D0 d02 = D0.AD_STORAGE;
        B0 b02 = B0.UNINITIALIZED;
        enumMap.put(d02, b02);
        enumMap.put(D0.ANALYTICS_STORAGE, b02);
        this.f8073b = i6;
    }

    public static String a(int i6) {
        if (i6 == -30) {
            return "TCF";
        }
        if (i6 == -20) {
            return "API";
        }
        if (i6 == -10) {
            return "MANIFEST";
        }
        if (i6 == 0) {
            return "1P_API";
        }
        if (i6 == 30) {
            return "1P_INIT";
        }
        if (i6 == 90) {
            return "REMOTE_CONFIG";
        }
        if (i6 != 100) {
            return "OTHER";
        }
        return "UNKNOWN";
    }

    public static E0 b(int i6, Bundle bundle) {
        if (bundle == null) {
            return new E0(i6);
        }
        EnumMap enumMap = new EnumMap(D0.class);
        for (D0 d02 : C0.STORAGE.f8053a) {
            enumMap.put(d02, d(bundle.getString(d02.f8069a)));
        }
        return new E0(enumMap, i6);
    }

    public static E0 c(int i6, String str) {
        String str2;
        EnumMap enumMap = new EnumMap(D0.class);
        C0 c02 = C0.STORAGE;
        int i9 = 0;
        while (true) {
            D0[] d0Arr = c02.f8053a;
            if (i9 >= d0Arr.length) {
                return new E0(enumMap, i6);
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            D0 d02 = d0Arr[i9];
            int i10 = i9 + 2;
            if (i10 < str2.length()) {
                enumMap.put(d02, e(str2.charAt(i10)));
            } else {
                enumMap.put(d02, B0.UNINITIALIZED);
            }
            i9++;
        }
    }

    public static B0 d(String str) {
        B0 b02 = B0.UNINITIALIZED;
        if (str == null) {
            return b02;
        }
        if (str.equals("granted")) {
            return B0.GRANTED;
        }
        if (str.equals("denied")) {
            return B0.DENIED;
        }
        return b02;
    }

    public static B0 e(char c9) {
        if (c9 == '+') {
            return B0.POLICY;
        }
        if (c9 == '0') {
            return B0.DENIED;
        }
        if (c9 != '1') {
            return B0.UNINITIALIZED;
        }
        return B0.GRANTED;
    }

    public static char h(B0 b02) {
        if (b02 == null) {
            return '-';
        }
        int ordinal = b02.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal == 2) {
            return '0';
        }
        if (ordinal != 3) {
            return '-';
        }
        return '1';
    }

    public static boolean l(int i6, int i9) {
        int i10 = -30;
        if (i6 == -20) {
            if (i9 == -30) {
                return true;
            }
            i6 = -20;
        }
        if (i6 != -30) {
            i10 = i6;
        } else if (i9 == -20) {
            return true;
        }
        if (i10 != i9 && i6 >= i9) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E0)) {
            return false;
        }
        E0 e0 = (E0) obj;
        for (D0 d02 : C0.STORAGE.f8053a) {
            if (this.f8072a.get(d02) != e0.f8072a.get(d02)) {
                return false;
            }
        }
        if (this.f8073b == e0.f8073b) {
            return true;
        }
        return false;
    }

    public final String f() {
        int ordinal;
        StringBuilder sb = new StringBuilder("G1");
        for (D0 d02 : C0.STORAGE.f8053a) {
            B0 b02 = (B0) this.f8072a.get(d02);
            char c9 = '-';
            if (!(b02 == null || (ordinal = b02.ordinal()) == 0)) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c9 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c9 = '1';
            }
            sb.append(c9);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (D0 d02 : C0.STORAGE.f8053a) {
            sb.append(h((B0) this.f8072a.get(d02)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        int i6 = this.f8073b * 17;
        for (B0 hashCode : this.f8072a.values()) {
            i6 = (i6 * 31) + hashCode.hashCode();
        }
        return i6;
    }

    public final boolean i(D0 d02) {
        if (((B0) this.f8072a.get(d02)) == B0.DENIED) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.E0 j(b3.E0 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<b3.D0> r1 = b3.D0.class
            r0.<init>(r1)
            b3.C0 r1 = b3.C0.STORAGE
            b3.D0[] r1 = r1.f8053a
            int r2 = r1.length
            r3 = 0
        L_0x000d:
            if (r3 >= r2) goto L_0x0048
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f8072a
            java.lang.Object r5 = r5.get(r4)
            b3.B0 r5 = (b3.B0) r5
            java.util.EnumMap r6 = r9.f8072a
            java.lang.Object r6 = r6.get(r4)
            b3.B0 r6 = (b3.B0) r6
            if (r5 != 0) goto L_0x0024
            goto L_0x0031
        L_0x0024:
            if (r6 == 0) goto L_0x0040
            b3.B0 r7 = b3.B0.UNINITIALIZED
            if (r5 != r7) goto L_0x002b
            goto L_0x0031
        L_0x002b:
            if (r6 == r7) goto L_0x0040
            b3.B0 r7 = b3.B0.POLICY
            if (r5 != r7) goto L_0x0033
        L_0x0031:
            r5 = r6
            goto L_0x0040
        L_0x0033:
            if (r6 == r7) goto L_0x0040
            b3.B0 r7 = b3.B0.DENIED
            if (r5 == r7) goto L_0x003f
            if (r6 != r7) goto L_0x003c
            goto L_0x003f
        L_0x003c:
            b3.B0 r5 = b3.B0.GRANTED
            goto L_0x0040
        L_0x003f:
            r5 = r7
        L_0x0040:
            if (r5 == 0) goto L_0x0045
            r0.put(r4, r5)
        L_0x0045:
            int r3 = r3 + 1
            goto L_0x000d
        L_0x0048:
            b3.E0 r9 = new b3.E0
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.E0.j(b3.E0):b3.E0");
    }

    public final E0 k(E0 e0) {
        EnumMap enumMap = new EnumMap(D0.class);
        for (D0 d02 : C0.STORAGE.f8053a) {
            B0 b02 = (B0) this.f8072a.get(d02);
            if (b02 == B0.UNINITIALIZED) {
                b02 = (B0) e0.f8072a.get(d02);
            }
            if (b02 != null) {
                enumMap.put(d02, b02);
            }
        }
        return new E0(enumMap, this.f8073b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.f8073b));
        for (D0 d02 : C0.STORAGE.f8053a) {
            sb.append(",");
            sb.append(d02.f8069a);
            sb.append("=");
            B0 b02 = (B0) this.f8072a.get(d02);
            if (b02 == null) {
                b02 = B0.UNINITIALIZED;
            }
            sb.append(b02);
        }
        return sb.toString();
    }

    public E0(EnumMap enumMap, int i6) {
        EnumMap enumMap2 = new EnumMap(D0.class);
        this.f8072a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f8073b = i6;
    }
}
