package com.facebook.stetho.inspector.network;

import java.io.FilterOutputStream;
import java.io.OutputStream;

class CountingOutputStream extends FilterOutputStream {
    private long mCount;

    public CountingOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    public long getCount() {
        return this.mCount;
    }

    public void write(int i6) {
        this.out.write(i6);
        this.mCount++;
    }

    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i6, int i9) {
        this.out.write(bArr, i6, i9);
        this.mCount += (long) i9;
    }
}
