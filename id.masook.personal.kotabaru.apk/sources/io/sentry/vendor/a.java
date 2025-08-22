package io.sentry.vendor;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f19492a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, Framer.EXIT_FRAME_PREFIX, 121, 122, 48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    public static byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f19492a;
        int i6 = (length / 3) * 4;
        int i9 = length % 3;
        if (i9 == 1) {
            i6 += 2;
        } else if (i9 == 2) {
            i6 += 3;
        }
        byte[] bArr3 = new byte[i6];
        int i10 = 0;
        int i11 = 0;
        int i12 = -1;
        while (true) {
            int i13 = i10 + 3;
            if (i13 > length) {
                break;
            }
            byte b9 = (bArr[i10 + 2] & 255) | ((bArr[i10] & 255) << 16) | ((bArr[i10 + 1] & 255) << 8);
            bArr3[i11] = bArr2[(b9 >> 18) & 63];
            bArr3[i11 + 1] = bArr2[(b9 >> 12) & 63];
            bArr3[i11 + 2] = bArr2[(b9 >> 6) & 63];
            bArr3[i11 + 3] = bArr2[b9 & 63];
            int i14 = i11 + 4;
            i12--;
            if (i12 == 0) {
                i11 += 5;
                bArr3[i14] = 10;
                i12 = 19;
            } else {
                i11 = i14;
            }
            i10 = i13;
        }
        if (i10 == length - 1) {
            int i15 = (bArr[i10] & 255) << 4;
            bArr3[i11] = bArr2[(i15 >> 6) & 63];
            bArr3[i11 + 1] = bArr2[i15 & 63];
        } else if (i10 == length - 2) {
            int i16 = ((bArr[i10 + 1] & 255) << 2) | ((bArr[i10] & 255) << 10);
            bArr3[i11] = bArr2[(i16 >> 12) & 63];
            bArr3[i11 + 1] = bArr2[(i16 >> 6) & 63];
            bArr3[i11 + 2] = bArr2[i16 & 63];
        }
        return bArr3;
    }
}
