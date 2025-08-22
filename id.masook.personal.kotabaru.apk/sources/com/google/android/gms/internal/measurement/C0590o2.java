package com.google.android.gms.internal.measurement;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.measurement.o2  reason: case insensitive filesystem */
public abstract class C0590o2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f13600a = Charset.forName(Utf8Charset.NAME);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f13601b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f13601b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
