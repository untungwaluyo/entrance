package com.microsoft.clarity.e;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public abstract class c {
    public abstract int a();

    public abstract int a(byte[] bArr, int i6, int i9);

    public final byte[] a(int i6) {
        byte[] bArr = new byte[i6];
        int i9 = 0;
        while (i9 < i6) {
            int a3 = a(bArr, i9, i6 - i9);
            if (a3 == -1) {
                break;
            }
            i9 += a3;
        }
        if (i9 == i6) {
            return bArr;
        }
        throw new IOException("Unexpected end of TTF stream reached");
    }

    public final String b() {
        return new String(a(4), StandardCharsets.ISO_8859_1);
    }

    public final long c() {
        long a3 = (long) a();
        long a7 = (long) a();
        long a9 = (long) a();
        long a10 = (long) a();
        if (a10 >= 0) {
            return (a3 << 24) + (a7 << 16) + (a9 << 8) + a10;
        }
        throw new EOFException();
    }

    public final int d() {
        int a3 = a();
        int a7 = a();
        if ((a3 | a7) >= 0) {
            return (a3 << 8) + a7;
        }
        throw new EOFException();
    }

    public final int[] b(int i6) {
        int[] iArr = new int[i6];
        for (int i9 = 0; i9 < i6; i9++) {
            iArr[i9] = d();
        }
        return iArr;
    }
}
