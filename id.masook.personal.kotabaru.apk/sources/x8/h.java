package x8;

import A1.c;
import I8.l;
import d8.s;
import io.sentry.hints.i;
import kotlin.jvm.internal.k;
import r8.C1683e;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final l f24239a = i.u("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f24240b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f24241c = new String[64];

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f24242d;

    static {
        l lVar = l.f2894d;
        String[] strArr = new String[256];
        for (int i6 = 0; i6 < 256; i6++) {
            String binaryString = Integer.toBinaryString(i6);
            k.e(binaryString, "toBinaryString(...)");
            String replace = C1683e.e("%8s", binaryString).replace(' ', '0');
            k.e(replace, "replace(...)");
            strArr[i6] = replace;
        }
        f24242d = strArr;
        String[] strArr2 = f24241c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i9 = iArr[0];
        strArr2[i9 | 8] = c.n(new StringBuilder(), strArr2[i9], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            int i12 = iArr[0];
            String[] strArr3 = f24241c;
            int i13 = i12 | i11;
            strArr3[i13] = strArr3[i12] + '|' + strArr3[i11];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i12]);
            sb.append('|');
            strArr3[i13 | 8] = c.n(sb, strArr3[i11], "|PADDED");
        }
        int length = f24241c.length;
        for (int i14 = 0; i14 < length; i14++) {
            String[] strArr4 = f24241c;
            if (strArr4[i14] == null) {
                strArr4[i14] = f24242d[i14];
            }
        }
    }

    public static String a(int i6) {
        String[] strArr = f24240b;
        if (i6 < strArr.length) {
            return strArr[i6];
        }
        return C1683e.e("0x%02x", Integer.valueOf(i6));
    }

    public static String b(int i6, int i9, int i10, int i11, boolean z9) {
        String str;
        String str2;
        String str3;
        String a3 = a(i10);
        if (i11 == 0) {
            str = "";
        } else {
            String[] strArr = f24242d;
            if (!(i10 == 2 || i10 == 3)) {
                if (i10 == 4 || i10 == 6) {
                    if (i11 == 1) {
                        str = "ACK";
                    } else {
                        str = strArr[i11];
                    }
                } else if (!(i10 == 7 || i10 == 8)) {
                    String[] strArr2 = f24241c;
                    if (i11 < strArr2.length) {
                        str3 = strArr2[i11];
                        k.c(str3);
                    } else {
                        str3 = strArr[i11];
                    }
                    if (i10 == 5 && (i11 & 4) != 0) {
                        str = s.y(str3, "HEADERS", "PUSH_PROMISE");
                    } else if (i10 != 0 || (i11 & 32) == 0) {
                        str = str3;
                    } else {
                        str = s.y(str3, "PRIORITY", "COMPRESSED");
                    }
                }
            }
            str = strArr[i11];
        }
        if (z9) {
            str2 = "<<";
        } else {
            str2 = ">>";
        }
        return C1683e.e("%s 0x%08x %5d %-13s %s", str2, Integer.valueOf(i6), Integer.valueOf(i9), a3, str);
    }

    public static String c(boolean z9, int i6, int i9, long j) {
        String str;
        String a3 = a(8);
        if (z9) {
            str = "<<";
        } else {
            str = ">>";
        }
        return C1683e.e("%s 0x%08x %5d %-13s %d", str, Integer.valueOf(i6), Integer.valueOf(i9), a3, Long.valueOf(j));
    }
}
