package h4;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public final class e {

    /* renamed from: b  reason: collision with root package name */
    public static final String f16940b = g.h(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicLong f16941c = new AtomicLong(0);

    /* renamed from: a  reason: collision with root package name */
    public final String f16942a;

    public e() {
        long time = new Date().getTime();
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) (time / 1000));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        byte[] array = allocate.array();
        byte b9 = array[0];
        byte b10 = array[1];
        byte b11 = array[2];
        byte b12 = array[3];
        byte[] a3 = a(time % 1000);
        byte b13 = a3[0];
        byte b14 = a3[1];
        byte[] a7 = a(f16941c.incrementAndGet());
        byte b15 = a7[0];
        byte b16 = a7[1];
        byte[] a9 = a((long) Integer.valueOf(Process.myPid()).shortValue());
        String e9 = g.e(new byte[]{b9, b10, b11, b12, b13, b14, b15, b16, a9[0], a9[1]});
        Locale locale = Locale.US;
        this.f16942a = String.format(locale, "%s%s%s%s", new Object[]{e9.substring(0, 12), e9.substring(12, 16), e9.subSequence(16, 20), f16940b.substring(0, 12)}).toUpperCase(locale);
    }

    public static byte[] a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) ((int) j));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    public final String toString() {
        return this.f16942a;
    }
}
