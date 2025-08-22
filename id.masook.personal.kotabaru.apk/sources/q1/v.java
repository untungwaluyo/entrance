package Q1;

import H1.d;
import K1.f;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import d2.C0840a;
import d2.b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import q0.h;

public final class v implements d {
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public final int b(ByteBuffer byteBuffer, f fVar) {
        AtomicReference atomicReference = b.f15653a;
        return d(new C0840a(byteBuffer), fVar);
    }

    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public final int d(InputStream inputStream, f fVar) {
        int d9 = new h(inputStream).d();
        if (d9 == 0) {
            return -1;
        }
        return d9;
    }
}
