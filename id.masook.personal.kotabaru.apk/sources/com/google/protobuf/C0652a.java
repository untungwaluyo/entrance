package com.google.protobuf;

import d2.e;
import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.google.protobuf.a  reason: case insensitive filesystem */
public final class C0652a extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14468a = 1;

    /* renamed from: b  reason: collision with root package name */
    public int f14469b;

    public C0652a(e eVar) {
        super(eVar);
        this.f14469b = Integer.MIN_VALUE;
    }

    private final synchronized void c(int i6) {
        super.mark(i6);
        this.f14469b = i6;
    }

    private final synchronized void e() {
        super.reset();
        this.f14469b = Integer.MIN_VALUE;
    }

    public final int available() {
        switch (this.f14468a) {
            case 0:
                return Math.min(super.available(), this.f14469b);
            default:
                int i6 = this.f14469b;
                if (i6 == Integer.MIN_VALUE) {
                    return super.available();
                }
                return Math.min(i6, super.available());
        }
    }

    public long b(long j) {
        int i6 = this.f14469b;
        if (i6 == 0) {
            return -1;
        }
        if (i6 == Integer.MIN_VALUE || j <= ((long) i6)) {
            return j;
        }
        return (long) i6;
    }

    public synchronized void mark(int i6) {
        switch (this.f14468a) {
            case 1:
                c(i6);
                return;
            default:
                super.mark(i6);
                return;
        }
    }

    public void n(long j) {
        int i6 = this.f14469b;
        if (i6 != Integer.MIN_VALUE && j != -1) {
            this.f14469b = (int) (((long) i6) - j);
        }
    }

    public final int read() {
        switch (this.f14468a) {
            case 0:
                if (this.f14469b <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read < 0) {
                    return read;
                }
                this.f14469b--;
                return read;
            default:
                if (b(1) == -1) {
                    return -1;
                }
                int read2 = super.read();
                n(1);
                return read2;
        }
    }

    public synchronized void reset() {
        switch (this.f14468a) {
            case 1:
                e();
                return;
            default:
                super.reset();
                return;
        }
    }

    public final long skip(long j) {
        switch (this.f14468a) {
            case 0:
                int skip = (int) super.skip(Math.min(j, (long) this.f14469b));
                if (skip >= 0) {
                    this.f14469b -= skip;
                }
                return (long) skip;
            default:
                long b9 = b(j);
                if (b9 == -1) {
                    return 0;
                }
                long skip2 = super.skip(b9);
                n(skip2);
                return skip2;
        }
    }

    public C0652a(InputStream inputStream, int i6) {
        super(inputStream);
        this.f14469b = i6;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        switch (this.f14468a) {
            case 0:
                int i10 = this.f14469b;
                if (i10 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i6, Math.min(i9, i10));
                if (read < 0) {
                    return read;
                }
                this.f14469b -= read;
                return read;
            default:
                int b9 = (int) b((long) i9);
                if (b9 == -1) {
                    return -1;
                }
                int read2 = super.read(bArr, i6, b9);
                n((long) read2);
                return read2;
        }
    }
}
