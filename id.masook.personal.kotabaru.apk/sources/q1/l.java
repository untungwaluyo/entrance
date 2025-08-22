package Q1;

import com.bumptech.glide.load.data.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class l implements g {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f4708a;

    public l(ByteBuffer byteBuffer) {
        this.f4708a = byteBuffer;
    }

    public Object a() {
        ByteBuffer byteBuffer = this.f4708a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    public short c(int i6) {
        ByteBuffer byteBuffer = this.f4708a;
        if (byteBuffer.remaining() - i6 >= 2) {
            return byteBuffer.getShort(i6);
        }
        return -1;
    }

    public l(byte[] bArr, int i6) {
        this.f4708a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i6);
    }

    public void b() {
    }
}
