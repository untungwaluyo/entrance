package com.facetec.sdk;

import java.io.IOException;

public final class px {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f12627a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: b  reason: collision with root package name */
    private static String[] f12628b = new String[256];

    /* renamed from: d  reason: collision with root package name */
    static final qz f12629d = qz.b("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: e  reason: collision with root package name */
    private static String[] f12630e = new String[64];

    static {
        int i6 = 0;
        int i9 = 0;
        while (true) {
            String[] strArr = f12628b;
            if (i9 >= strArr.length) {
                break;
            }
            strArr[i9] = or.b("%8s", Integer.toBinaryString(i9)).replace(' ', '0');
            i9++;
        }
        String[] strArr2 = f12630e;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i10 = 0; i10 <= 0; i10++) {
            int i11 = iArr[i10];
            StringBuilder sb = new StringBuilder();
            sb.append(f12630e[i11]);
            sb.append("|PADDED");
            f12630e[i11 | 8] = sb.toString();
        }
        String[] strArr3 = f12630e;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            for (int i14 = 0; i14 <= 0; i14++) {
                int i15 = iArr[i14];
                String[] strArr4 = f12630e;
                int i16 = i15 | i13;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f12630e[i15]);
                sb2.append('|');
                sb2.append(f12630e[i13]);
                strArr4[i16] = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(f12630e[i15]);
                sb3.append('|');
                sb3.append(f12630e[i13]);
                sb3.append("|PADDED");
                f12630e[i16 | 8] = sb3.toString();
            }
        }
        while (true) {
            String[] strArr5 = f12630e;
            if (i6 < strArr5.length) {
                if (strArr5[i6] == null) {
                    strArr5[i6] = f12628b[i6];
                }
                i6++;
            } else {
                return;
            }
        }
    }

    private px() {
    }

    public static IOException a(String str, Object... objArr) {
        throw new IOException(or.b(str, objArr));
    }

    public static IllegalArgumentException b(String str, Object... objArr) {
        throw new IllegalArgumentException(or.b(str, objArr));
    }

    public static String b(boolean z9, int i6, int i9, byte b9, byte b10) {
        String str;
        String[] strArr = f12627a;
        String b11 = b9 < strArr.length ? strArr[b9] : or.b("0x%02x", Byte.valueOf(b9));
        if (b10 == 0) {
            str = "";
        } else {
            if (!(b9 == 2 || b9 == 3)) {
                if (b9 == 4 || b9 == 6) {
                    str = b10 == 1 ? "ACK" : f12628b[b10];
                } else if (!(b9 == 7 || b9 == 8)) {
                    String[] strArr2 = f12630e;
                    String str2 = b10 < strArr2.length ? strArr2[b10] : f12628b[b10];
                    if (b9 != 5 || (b10 & 4) == 0) {
                        str = (b9 != 0 || (b10 & 32) == 0) ? str2 : str2.replace("PRIORITY", "COMPRESSED");
                    } else {
                        str = str2.replace("HEADERS", "PUSH_PROMISE");
                    }
                }
            }
            str = f12628b[b10];
        }
        return or.b("%s 0x%08x %5d %-13s %s", z9 ? "<<" : ">>", Integer.valueOf(i6), Integer.valueOf(i9), b11, str);
    }
}
