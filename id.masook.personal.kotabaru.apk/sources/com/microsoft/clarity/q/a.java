package com.microsoft.clarity.q;

public abstract class a {
    public static int a(byte[] bArr, int i6) {
        int i9 = ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6] & 255) << 24);
        return (bArr[i6 + 3] & 255) + ((bArr[i6 + 2] & 255) << 8) + i9;
    }
}
