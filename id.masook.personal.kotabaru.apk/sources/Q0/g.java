package q0;

import java.io.InputStream;

public final class g extends b {
    public g(byte[] bArr) {
        super(bArr);
        this.f22250a.mark(Integer.MAX_VALUE);
    }

    public final void b(long j) {
        int i6 = this.f22252c;
        if (((long) i6) > j) {
            this.f22252c = 0;
            this.f22250a.reset();
        } else {
            j -= (long) i6;
        }
        a((int) j);
    }

    public g(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f22250a.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
