package com.microsoft.clarity.q;

import H7.r;
import java.io.OutputStream;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class i extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ byte[] f15421a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(byte[] bArr) {
        super(1);
        this.f15421a = bArr;
    }

    public final Object invoke(Object obj) {
        OutputStream outputStream = (OutputStream) obj;
        k.f(outputStream, "output");
        outputStream.write(this.f15421a);
        return r.f2055a;
    }
}
