package Q1;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

public final class F extends MediaDataSource {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f4681a;

    public F(ByteBuffer byteBuffer) {
        this.f4681a = byteBuffer;
    }

    public final long getSize() {
        return (long) this.f4681a.limit();
    }

    public final int readAt(long j, byte[] bArr, int i6, int i9) {
        if (j >= ((long) this.f4681a.limit())) {
            return -1;
        }
        this.f4681a.position((int) j);
        int min = Math.min(i9, this.f4681a.remaining());
        this.f4681a.get(bArr, i6, min);
        return min;
    }

    public final void close() {
    }
}
