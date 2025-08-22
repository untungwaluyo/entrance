package com.microsoft.clarity.q;

import java.io.OutputStream;
import kotlin.jvm.internal.k;

public final class b extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f15408a;

    /* renamed from: b  reason: collision with root package name */
    public long f15409b;

    public b(OutputStream outputStream) {
        k.f(outputStream, "out");
        this.f15408a = outputStream;
    }

    public final void write(int i6) {
        this.f15409b++;
        this.f15408a.write(i6);
    }

    public final void write(byte[] bArr, int i6, int i9) {
        k.f(bArr, "b");
        this.f15409b += (long) i9;
        this.f15408a.write(bArr, i6, i9);
    }

    public final void write(byte[] bArr) {
        this.f15409b += (long) (bArr != null ? bArr.length : 0);
        this.f15408a.write(bArr);
    }
}
