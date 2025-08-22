package com.microsoft.clarity.e;

import com.microsoft.clarity.m.d;

public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    public final d f14713a;

    public b(d dVar) {
        this.f14713a = dVar;
    }

    public final int a() {
        return this.f14713a.a() & 255;
    }

    public final int a(byte[] bArr, int i6, int i9) {
        this.f14713a.a(bArr, i6, i9, false);
        return i9;
    }

    public final void a(long j) {
        d dVar = this.f14713a;
        int i6 = (int) j;
        if (j == ((long) i6)) {
            dVar.a(i6, false);
            return;
        }
        throw new ArithmeticException();
    }
}
