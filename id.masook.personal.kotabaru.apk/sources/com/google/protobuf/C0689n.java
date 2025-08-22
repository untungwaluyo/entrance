package com.google.protobuf;

import android.support.v4.media.session.h;
import androidx.datastore.preferences.protobuf.C0280d;
import java.nio.charset.Charset;
import java.util.Iterator;

/* renamed from: com.google.protobuf.n  reason: case insensitive filesystem */
public class C0689n extends C0691o {

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f14516d;

    public C0689n(byte[] bArr) {
        this.f14521a = 0;
        bArr.getClass();
        this.f14516d = bArr;
    }

    public byte a(int i6) {
        return this.f14516d[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0691o) || size() != ((C0691o) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0689n)) {
            return obj.equals(this);
        }
        C0689n nVar = (C0689n) obj;
        int i6 = this.f14521a;
        int i9 = nVar.f14521a;
        if (i6 != 0 && i9 != 0 && i6 != i9) {
            return false;
        }
        int size = size();
        if (size > nVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        } else if (size <= nVar.size()) {
            int r7 = r() + size;
            int r9 = r();
            int r10 = nVar.r();
            while (r9 < r7) {
                if (this.f14516d[r9] != nVar.f14516d[r10]) {
                    return false;
                }
                r9++;
                r10++;
            }
            return true;
        } else {
            StringBuilder r11 = h.r(size, "Ran off end of other: 0, ", ", ");
            r11.append(nVar.size());
            throw new IllegalArgumentException(r11.toString());
        }
    }

    public byte g(int i6) {
        return this.f14516d[i6];
    }

    public final boolean h() {
        int r7 = r();
        if (B1.f14347a.X(this.f14516d, r7, size() + r7) == 0) {
            return true;
        }
        return false;
    }

    public final C0700t i() {
        return C0700t.h(this.f14516d, r(), size(), true);
    }

    public final Iterator iterator() {
        return new C0280d(this);
    }

    public final int j(int i6, int i9) {
        int r7 = r();
        Charset charset = C0690n0.f14517a;
        for (int i10 = r7; i10 < r7 + i9; i10++) {
            i6 = (i6 * 31) + this.f14516d[i10];
        }
        return i6;
    }

    public final C0691o k(int i6) {
        int b9 = C0691o.b(0, i6, size());
        if (b9 == 0) {
            return C0691o.f14519b;
        }
        return new C0687m(this.f14516d, r(), b9);
    }

    public final String l(Charset charset) {
        return new String(this.f14516d, r(), size(), charset);
    }

    public final void q(C0706w wVar) {
        wVar.a0(this.f14516d, r(), size());
    }

    public int r() {
        return 0;
    }

    public int size() {
        return this.f14516d.length;
    }
}
