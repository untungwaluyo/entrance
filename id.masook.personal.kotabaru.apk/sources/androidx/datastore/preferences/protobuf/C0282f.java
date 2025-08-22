package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.h;
import kotlin.jvm.internal.j;

/* renamed from: androidx.datastore.preferences.protobuf.f  reason: case insensitive filesystem */
public final class C0282f extends C0283g {

    /* renamed from: e  reason: collision with root package name */
    public final int f7424e;

    /* renamed from: f  reason: collision with root package name */
    public final int f7425f;

    public C0282f(byte[] bArr, int i6, int i9) {
        super(bArr);
        C0283g.b(i6, i6 + i9, bArr.length);
        this.f7424e = i6;
        this.f7425f = i9;
    }

    public final byte a(int i6) {
        int i9 = this.f7425f;
        if (((i9 - (i6 + 1)) | i6) >= 0) {
            return this.f7429b[this.f7424e + i6];
        } else if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(j.e(i6, "Index < 0: "));
        } else {
            throw new ArrayIndexOutOfBoundsException(h.m(i6, i9, "Index > length: ", ", "));
        }
    }

    public final void f(byte[] bArr, int i6) {
        System.arraycopy(this.f7429b, this.f7424e, bArr, 0, i6);
    }

    public final int g() {
        return this.f7424e;
    }

    public final byte h(int i6) {
        return this.f7429b[this.f7424e + i6];
    }

    public final int size() {
        return this.f7425f;
    }
}
