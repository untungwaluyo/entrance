package d2;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: d2.a  reason: case insensitive filesystem */
public final class C0840a extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f15651a;

    /* renamed from: b  reason: collision with root package name */
    public int f15652b = -1;

    public C0840a(ByteBuffer byteBuffer) {
        this.f15651a = byteBuffer;
    }

    public final int available() {
        return this.f15651a.remaining();
    }

    public final synchronized void mark(int i6) {
        this.f15652b = this.f15651a.position();
    }

    public final boolean markSupported() {
        return true;
    }

    public final int read() {
        ByteBuffer byteBuffer = this.f15651a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        return byteBuffer.get() & 255;
    }

    public final synchronized void reset() {
        int i6 = this.f15652b;
        if (i6 != -1) {
            this.f15651a.position(i6);
        } else {
            throw new IOException("Cannot reset to unset mark position");
        }
    }

    public final long skip(long j) {
        ByteBuffer byteBuffer = this.f15651a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        long min = Math.min(j, (long) byteBuffer.remaining());
        byteBuffer.position((int) (((long) byteBuffer.position()) + min));
        return min;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        ByteBuffer byteBuffer = this.f15651a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i9, byteBuffer.remaining());
        byteBuffer.get(bArr, i6, min);
        return min;
    }
}
