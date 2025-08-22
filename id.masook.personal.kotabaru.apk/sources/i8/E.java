package I8;

import I7.m;
import J8.b;
import android.support.v4.media.session.h;
import com.bumptech.glide.c;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;

public final class E extends l {

    /* renamed from: e  reason: collision with root package name */
    public final transient byte[][] f2863e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int[] f2864f;

    public E(byte[][] bArr, int[] iArr) {
        super(l.f2894d.f2895a);
        this.f2863e = bArr;
        this.f2864f = iArr;
    }

    public final String a() {
        throw null;
    }

    public final l c(String str) {
        MessageDigest instance = MessageDigest.getInstance(str);
        byte[][] bArr = this.f2863e;
        int length = bArr.length;
        int i6 = 0;
        int i9 = 0;
        while (i6 < length) {
            int[] iArr = this.f2864f;
            int i10 = iArr[length + i6];
            int i11 = iArr[i6];
            instance.update(bArr[i6], i10, i11 - i9);
            i6++;
            i9 = i11;
        }
        byte[] digest = instance.digest();
        k.c(digest);
        return new l(digest);
    }

    public final int d() {
        return this.f2864f[this.f2863e.length - 1];
    }

    public final String e() {
        return u().e();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (lVar.d() != d() || !l(0, lVar, d())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int f(byte[] bArr, int i6) {
        k.f(bArr, "other");
        return u().f(bArr, i6);
    }

    public final byte[] h() {
        return t();
    }

    public final int hashCode() {
        int i6 = this.f2896b;
        if (i6 != 0) {
            return i6;
        }
        byte[][] bArr = this.f2863e;
        int length = bArr.length;
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i9 < length) {
            int[] iArr = this.f2864f;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            byte[] bArr2 = bArr[i9];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr2[i12];
                i12++;
            }
            i9++;
            i11 = i13;
        }
        this.f2896b = i10;
        return i10;
    }

    public final byte i(int i6) {
        int i9;
        byte[][] bArr = this.f2863e;
        int[] iArr = this.f2864f;
        c.d((long) iArr[bArr.length - 1], (long) i6, 1);
        int g5 = b.g(this, i6);
        if (g5 == 0) {
            i9 = 0;
        } else {
            i9 = iArr[g5 - 1];
        }
        return bArr[g5][(i6 - i9) + iArr[bArr.length + g5]];
    }

    public final int j(byte[] bArr) {
        k.f(bArr, "other");
        return u().j(bArr);
    }

    public final boolean l(int i6, l lVar, int i9) {
        int i10;
        k.f(lVar, "other");
        if (i6 < 0 || i6 > d() - i9) {
            return false;
        }
        int i11 = i9 + i6;
        int g5 = b.g(this, i6);
        int i12 = 0;
        while (i6 < i11) {
            int[] iArr = this.f2864f;
            if (g5 == 0) {
                i10 = 0;
            } else {
                i10 = iArr[g5 - 1];
            }
            byte[][] bArr = this.f2863e;
            int i13 = iArr[bArr.length + g5];
            int min = Math.min(i11, (iArr[g5] - i10) + i10) - i6;
            if (!lVar.m(i12, bArr[g5], (i6 - i10) + i13, min)) {
                return false;
            }
            i12 += min;
            i6 += min;
            g5++;
        }
        return true;
    }

    public final boolean m(int i6, byte[] bArr, int i9, int i10) {
        int i11;
        k.f(bArr, "other");
        if (i6 < 0 || i6 > d() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int i12 = i10 + i6;
        int g5 = b.g(this, i6);
        while (i6 < i12) {
            int[] iArr = this.f2864f;
            if (g5 == 0) {
                i11 = 0;
            } else {
                i11 = iArr[g5 - 1];
            }
            byte[][] bArr2 = this.f2863e;
            int i13 = iArr[bArr2.length + g5];
            int min = Math.min(i12, (iArr[g5] - i11) + i11) - i6;
            if (!c.b(bArr2[g5], (i6 - i11) + i13, bArr, i9, min)) {
                return false;
            }
            i9 += min;
            i6 += min;
            g5++;
        }
        return true;
    }

    public final String n(Charset charset) {
        k.f(charset, "charset");
        return u().n(charset);
    }

    public final l o(int i6, int i9) {
        if (i9 == -1234567890) {
            i9 = d();
        }
        if (i6 < 0) {
            throw new IllegalArgumentException(A1.c.g(i6, "beginIndex=", " < 0").toString());
        } else if (i9 <= d()) {
            int i10 = i9 - i6;
            if (i10 < 0) {
                throw new IllegalArgumentException(h.m(i9, i6, "endIndex=", " < beginIndex=").toString());
            } else if (i6 == 0 && i9 == d()) {
                return this;
            } else {
                if (i6 == i9) {
                    return l.f2894d;
                }
                int g5 = b.g(this, i6);
                int g9 = b.g(this, i9 - 1);
                byte[][] bArr = this.f2863e;
                byte[][] bArr2 = (byte[][]) m.d0(bArr, g5, g9 + 1);
                int[] iArr = new int[(bArr2.length * 2)];
                int i11 = 0;
                int[] iArr2 = this.f2864f;
                if (g5 <= g9) {
                    int i12 = g5;
                    int i13 = 0;
                    while (true) {
                        iArr[i13] = Math.min(iArr2[i12] - i6, i10);
                        int i14 = i13 + 1;
                        iArr[i13 + bArr2.length] = iArr2[bArr.length + i12];
                        if (i12 == g9) {
                            break;
                        }
                        i12++;
                        i13 = i14;
                    }
                }
                if (g5 != 0) {
                    i11 = iArr2[g5 - 1];
                }
                int length = bArr2.length;
                iArr[length] = (i6 - i11) + iArr[length];
                return new E(bArr2, iArr);
            }
        } else {
            StringBuilder r7 = h.r(i9, "endIndex=", " > length(");
            r7.append(d());
            r7.append(')');
            throw new IllegalArgumentException(r7.toString().toString());
        }
    }

    public final l q() {
        return u().q();
    }

    public final void s(C0109i iVar, int i6) {
        int i9;
        k.f(iVar, "buffer");
        int g5 = b.g(this, 0);
        int i10 = 0;
        while (i10 < i6) {
            int[] iArr = this.f2864f;
            if (g5 == 0) {
                i9 = 0;
            } else {
                i9 = iArr[g5 - 1];
            }
            byte[][] bArr = this.f2863e;
            int i11 = iArr[bArr.length + g5];
            int min = Math.min(i6, (iArr[g5] - i9) + i9) - i10;
            int i12 = (i10 - i9) + i11;
            C c9 = new C(bArr[g5], i12, i12 + min, true);
            C c10 = iVar.f2892a;
            if (c10 == null) {
                c9.f2859g = c9;
                c9.f2858f = c9;
                iVar.f2892a = c9;
            } else {
                C c11 = c10.f2859g;
                k.c(c11);
                c11.b(c9);
            }
            i10 += min;
            g5++;
        }
        iVar.f2893b += (long) i6;
    }

    public final byte[] t() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.f2863e;
        int length = bArr2.length;
        int i6 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i6 < length) {
            int[] iArr = this.f2864f;
            int i11 = iArr[length + i6];
            int i12 = iArr[i6];
            int i13 = i12 - i9;
            m.a0(bArr2[i6], i10, bArr, i11, i11 + i13);
            i10 += i13;
            i6++;
            i9 = i12;
        }
        return bArr;
    }

    public final String toString() {
        return u().toString();
    }

    public final l u() {
        return new l(t());
    }
}
