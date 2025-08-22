package d2;

import Q1.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

public final class e extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    public static final ArrayDeque f15657c = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public y f15658a;

    /* renamed from: b  reason: collision with root package name */
    public IOException f15659b;

    static {
        char[] cArr = m.f15672a;
    }

    public final int available() {
        return this.f15658a.available();
    }

    public final void b() {
        this.f15659b = null;
        this.f15658a = null;
        ArrayDeque arrayDeque = f15657c;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    public final void close() {
        this.f15658a.close();
    }

    public final void mark(int i6) {
        this.f15658a.mark(i6);
    }

    public final boolean markSupported() {
        this.f15658a.getClass();
        return true;
    }

    public final int read() {
        try {
            return this.f15658a.read();
        } catch (IOException e9) {
            this.f15659b = e9;
            throw e9;
        }
    }

    public final synchronized void reset() {
        this.f15658a.reset();
    }

    public final long skip(long j) {
        try {
            return this.f15658a.skip(j);
        } catch (IOException e9) {
            this.f15659b = e9;
            throw e9;
        }
    }

    public final int read(byte[] bArr) {
        try {
            return this.f15658a.read(bArr);
        } catch (IOException e9) {
            this.f15659b = e9;
            throw e9;
        }
    }

    public final int read(byte[] bArr, int i6, int i9) {
        try {
            return this.f15658a.read(bArr, i6, i9);
        } catch (IOException e9) {
            this.f15659b = e9;
            throw e9;
        }
    }
}
