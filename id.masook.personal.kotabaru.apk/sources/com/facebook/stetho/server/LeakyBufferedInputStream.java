package com.facebook.stetho.server;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class LeakyBufferedInputStream extends BufferedInputStream {
    private boolean mLeaked;
    private boolean mMarked;

    public LeakyBufferedInputStream(InputStream inputStream, int i6) {
        super(inputStream, i6);
    }

    private byte[] clearBufferLocked() {
        int i6 = this.count - this.pos;
        byte[] bArr = new byte[i6];
        System.arraycopy(this.buf, this.pos, bArr, 0, i6);
        this.pos = 0;
        this.count = 0;
        return bArr;
    }

    private void throwIfLeaked() {
        if (this.mLeaked) {
            throw new IllegalStateException();
        }
    }

    private void throwIfMarked() {
        if (this.mMarked) {
            throw new IllegalStateException();
        }
    }

    public synchronized InputStream leakBufferAndStream() {
        throwIfLeaked();
        throwIfMarked();
        this.mLeaked = true;
        return new CompositeInputStream(new InputStream[]{new ByteArrayInputStream(clearBufferLocked()), this.in});
    }

    public synchronized void mark(int i6) {
        throwIfLeaked();
        this.mMarked = true;
        super.mark(i6);
    }

    public boolean markSupported() {
        return true;
    }

    public synchronized void reset() {
        throwIfLeaked();
        this.mMarked = false;
        super.reset();
    }
}
