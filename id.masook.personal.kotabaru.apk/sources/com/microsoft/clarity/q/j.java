package com.microsoft.clarity.q;

import H7.r;
import d8.C0857a;
import java.io.OutputStream;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class j extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f15422a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(1);
        this.f15422a = str;
    }

    public final Object invoke(Object obj) {
        OutputStream outputStream = (OutputStream) obj;
        k.f(outputStream, "output");
        byte[] bytes = this.f15422a.getBytes(C0857a.f15772a);
        k.e(bytes, "this as java.lang.String).getBytes(charset)");
        outputStream.write(bytes);
        return r.f2055a;
    }
}
