package d2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class d extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final long f15655a;

    /* renamed from: b  reason: collision with root package name */
    public int f15656b;

    public d(InputStream inputStream, long j) {
        super(inputStream);
        this.f15655a = j;
    }

    public final void a(int i6) {
        if (i6 >= 0) {
            this.f15656b += i6;
            return;
        }
        long j = this.f15655a;
        if (j - ((long) this.f15656b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + j + ", but read: " + this.f15656b);
        }
    }

    public final synchronized int available() {
        return (int) Math.max(this.f15655a - ((long) this.f15656b), (long) this.in.available());
    }

    public final synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final synchronized int read(byte[] bArr, int i6, int i9) {
        int read;
        read = super.read(bArr, i6, i9);
        a(read);
        return read;
    }
}
