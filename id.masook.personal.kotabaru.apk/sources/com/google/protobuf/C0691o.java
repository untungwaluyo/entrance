package com.google.protobuf;

import A1.c;
import android.support.v4.media.session.h;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.google.protobuf.o  reason: case insensitive filesystem */
public abstract class C0691o implements Iterable, Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final C0689n f14519b = new C0689n(C0690n0.f14518b);

    /* renamed from: c  reason: collision with root package name */
    public static final C0685l f14520c;

    /* renamed from: a  reason: collision with root package name */
    public int f14521a;

    static {
        C0685l lVar;
        if (C0664e.a()) {
            lVar = new C0685l(1);
        } else {
            lVar = new C0685l(0);
        }
        f14520c = lVar;
    }

    public static int b(int i6, int i9, int i10) {
        int i11 = i9 - i6;
        if ((i6 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i6 < 0) {
            throw new IndexOutOfBoundsException(c.g(i6, "Beginning index: ", " < 0"));
        } else if (i9 < i6) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "Beginning index larger than ending index: ", ", "));
        } else {
            throw new IndexOutOfBoundsException(h.m(i9, i10, "End index: ", " >= "));
        }
    }

    public static C0689n c(byte[] bArr, int i6, int i9) {
        byte[] bArr2;
        b(i6, i6 + i9, bArr.length);
        switch (f14520c.f14513a) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i9 + i6);
                break;
            default:
                bArr2 = new byte[i9];
                System.arraycopy(bArr, i6, bArr2, 0, i9);
                break;
        }
        return new C0689n(bArr2);
    }

    public static C0689n f(String str) {
        return new C0689n(str.getBytes(C0690n0.f14517a));
    }

    public abstract byte a(int i6);

    public abstract byte g(int i6);

    public abstract boolean h();

    public final int hashCode() {
        int i6 = this.f14521a;
        if (i6 == 0) {
            int size = size();
            i6 = j(size, size);
            if (i6 == 0) {
                i6 = 1;
            }
            this.f14521a = i6;
        }
        return i6;
    }

    public abstract C0700t i();

    public abstract int j(int i6, int i9);

    public abstract C0691o k(int i6);

    public abstract String l(Charset charset);

    public final String m() {
        Charset charset = C0690n0.f14517a;
        if (size() == 0) {
            return "";
        }
        return l(charset);
    }

    public abstract void q(C0706w wVar);

    public abstract int size();

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = C0676i.T(this);
        } else {
            str = C0676i.T(k(47)) + "...";
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return c.n(sb, str, "\">");
    }
}
