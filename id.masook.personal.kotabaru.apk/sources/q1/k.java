package Q1;

import H1.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

public final class k implements n, f {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f4707a;

    public k() {
        this.f4707a = ByteBuffer.allocate(4);
    }

    public long c(long j) {
        ByteBuffer byteBuffer = this.f4707a;
        int min = (int) Math.min((long) byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + min);
        return (long) min;
    }

    public void f(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num != null) {
            messageDigest.update(bArr);
            synchronized (this.f4707a) {
                this.f4707a.position(0);
                messageDigest.update(this.f4707a.putInt(num.intValue()).array());
            }
        }
    }

    public int h(byte[] bArr, int i6) {
        ByteBuffer byteBuffer = this.f4707a;
        int min = Math.min(i6, byteBuffer.remaining());
        if (min == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, min);
        return min;
    }

    public short i() {
        ByteBuffer byteBuffer = this.f4707a;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new m();
    }

    public int m() {
        return (i() << 8) | i();
    }

    public k(ByteBuffer byteBuffer) {
        this.f4707a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
