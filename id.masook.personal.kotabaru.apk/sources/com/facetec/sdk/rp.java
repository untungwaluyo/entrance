package com.facetec.sdk;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.charset.Charset;

public final class rp {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f13049a = Charset.forName(Utf8Charset.NAME);

    public static boolean b(byte[] bArr, int i6, byte[] bArr2, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i6] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    public static void d(long j, long j5, long j9) {
        if ((j5 | j9) < 0 || j5 > j || j - j5 < j9) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j5 + " byteCount=" + j9);
        }
    }

    public static int e(int i6) {
        return ((i6 & 255) << 24) | ((-16777216 & i6) >>> 24) | ((16711680 & i6) >>> 8) | ((65280 & i6) << 8);
    }

    public static short e(short s3) {
        return (short) (((s3 & 255) << 8) | (((65535 & s3) >>> 8) & 255));
    }

    public static void d(Throwable th) {
        throw th;
    }
}
