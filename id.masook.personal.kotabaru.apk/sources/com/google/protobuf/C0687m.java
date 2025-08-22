package com.google.protobuf;

import android.support.v4.media.session.h;
import kotlin.jvm.internal.j;

/* renamed from: com.google.protobuf.m  reason: case insensitive filesystem */
public final class C0687m extends C0689n {

    /* renamed from: e  reason: collision with root package name */
    public final int f14514e;

    /* renamed from: f  reason: collision with root package name */
    public final int f14515f;

    public C0687m(byte[] bArr, int i6, int i9) {
        super(bArr);
        C0691o.b(i6, i6 + i9, bArr.length);
        this.f14514e = i6;
        this.f14515f = i9;
    }

    public final byte a(int i6) {
        int i9 = this.f14515f;
        if (((i9 - (i6 + 1)) | i6) >= 0) {
            return this.f14516d[this.f14514e + i6];
        } else if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(j.e(i6, "Index < 0: "));
        } else {
            throw new ArrayIndexOutOfBoundsException(h.m(i6, i9, "Index > length: ", ", "));
        }
    }

    public final byte g(int i6) {
        return this.f14516d[this.f14514e + i6];
    }

    public final int r() {
        return this.f14514e;
    }

    public final int size() {
        return this.f14515f;
    }
}
