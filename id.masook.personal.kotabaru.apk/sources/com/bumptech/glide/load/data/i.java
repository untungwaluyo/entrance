package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.j;

public final class i extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f9286c = {-1, -31, 0, 28, 69, Framer.EXIT_FRAME_PREFIX, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final int f9287d = 31;

    /* renamed from: a  reason: collision with root package name */
    public final byte f9288a;

    /* renamed from: b  reason: collision with root package name */
    public int f9289b;

    public i(InputStream inputStream, int i6) {
        super(inputStream);
        if (i6 < -1 || i6 > 8) {
            throw new IllegalArgumentException(j.e(i6, "Cannot add invalid orientation: "));
        }
        this.f9288a = (byte) i6;
    }

    public final void mark(int i6) {
        throw new UnsupportedOperationException();
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() {
        int i6;
        int i9;
        int i10 = this.f9289b;
        if (i10 < 2 || i10 > (i9 = f9287d)) {
            i6 = super.read();
        } else if (i10 == i9) {
            i6 = this.f9288a;
        } else {
            i6 = f9286c[i10 - 2] & 255;
        }
        if (i6 != -1) {
            this.f9289b++;
        }
        return i6;
    }

    public final void reset() {
        throw new UnsupportedOperationException();
    }

    public final long skip(long j) {
        long skip = super.skip(j);
        if (skip > 0) {
            this.f9289b = (int) (((long) this.f9289b) + skip);
        }
        return skip;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        int i10;
        int i11 = this.f9289b;
        int i12 = f9287d;
        if (i11 > i12) {
            i10 = super.read(bArr, i6, i9);
        } else if (i11 == i12) {
            bArr[i6] = this.f9288a;
            i10 = 1;
        } else if (i11 < 2) {
            i10 = super.read(bArr, i6, 2 - i11);
        } else {
            int min = Math.min(i12 - i11, i9);
            System.arraycopy(f9286c, this.f9289b - 2, bArr, i6, min);
            i10 = min;
        }
        if (i10 > 0) {
            this.f9289b += i10;
        }
        return i10;
    }
}
