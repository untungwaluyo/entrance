package androidx.datastore.preferences.protobuf;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.w  reason: case insensitive filesystem */
public abstract class C0298w {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f7495a = Charset.forName(Utf8Charset.NAME);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f7496b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f7496b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0284h(bArr, 0, 0, false).e(0);
        } catch (C0300y e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
