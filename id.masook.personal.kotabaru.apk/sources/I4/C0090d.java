package I4;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: I4.d  reason: case insensitive filesystem */
public final class C0090d extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public long f2635a = 1048577;

    /* renamed from: b  reason: collision with root package name */
    public long f2636b = -1;

    public C0090d(InputStream inputStream) {
        super(inputStream);
    }

    public final int available() {
        return (int) Math.min((long) this.in.available(), this.f2635a);
    }

    public final synchronized void mark(int i6) {
        this.in.mark(i6);
        this.f2636b = this.f2635a;
    }

    public final int read() {
        if (this.f2635a == 0) {
            return -1;
        }
        int read = this.in.read();
        if (read != -1) {
            this.f2635a--;
        }
        return read;
    }

    public final synchronized void reset() {
        if (!this.in.markSupported()) {
            throw new IOException("Mark not supported");
        } else if (this.f2636b != -1) {
            this.in.reset();
            this.f2635a = this.f2636b;
        } else {
            throw new IOException("Mark not set");
        }
    }

    public final long skip(long j) {
        long skip = this.in.skip(Math.min(j, this.f2635a));
        this.f2635a -= skip;
        return skip;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        long j = this.f2635a;
        if (j == 0) {
            return -1;
        }
        int read = this.in.read(bArr, i6, (int) Math.min((long) i9, j));
        if (read != -1) {
            this.f2635a -= (long) read;
        }
        return read;
    }
}
