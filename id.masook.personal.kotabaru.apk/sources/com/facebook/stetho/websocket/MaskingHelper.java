package com.facebook.stetho.websocket;

class MaskingHelper {
    public static void unmask(byte[] bArr, byte[] bArr2, int i6, int i9) {
        int i10 = 0;
        while (true) {
            int i11 = i9 - 1;
            if (i9 > 0) {
                bArr2[i6] = (byte) (bArr[i10 % bArr.length] ^ bArr2[i6]);
                i6++;
                i9 = i11;
                i10++;
            } else {
                return;
            }
        }
    }
}
