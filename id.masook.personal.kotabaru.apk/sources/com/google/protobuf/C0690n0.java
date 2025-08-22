package com.google.protobuf;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.protobuf.n0  reason: case insensitive filesystem */
public abstract class C0690n0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f14517a = Charset.forName(Utf8Charset.NAME);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f14518b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f14518b = bArr;
        ByteBuffer.wrap(bArr);
        C0700t.h(bArr, 0, 0, false);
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
