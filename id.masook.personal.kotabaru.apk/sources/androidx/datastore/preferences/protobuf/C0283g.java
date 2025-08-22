package androidx.datastore.preferences.protobuf;

import A1.c;
import android.support.v4.media.session.h;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import w.C1807a;

/* renamed from: androidx.datastore.preferences.protobuf.g  reason: case insensitive filesystem */
public class C0283g implements Iterable, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public static final C0283g f7426c = new C0283g(C0298w.f7496b);

    /* renamed from: d  reason: collision with root package name */
    public static final C0281e f7427d;

    /* renamed from: a  reason: collision with root package name */
    public int f7428a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f7429b;

    static {
        C0281e eVar;
        if (C0279c.a()) {
            eVar = new C0281e(1);
        } else {
            eVar = new C0281e(0);
        }
        f7427d = eVar;
    }

    public C0283g(byte[] bArr) {
        bArr.getClass();
        this.f7429b = bArr;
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

    public static C0283g c(byte[] bArr, int i6, int i9) {
        byte[] bArr2;
        b(i6, i6 + i9, bArr.length);
        switch (f7427d.f7422a) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i9 + i6);
                break;
            default:
                bArr2 = new byte[i9];
                System.arraycopy(bArr, i6, bArr2, 0, i9);
                break;
        }
        return new C0283g(bArr2);
    }

    public byte a(int i6) {
        return this.f7429b[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0283g) || size() != ((C0283g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0283g)) {
            return obj.equals(this);
        }
        C0283g gVar = (C0283g) obj;
        int i6 = this.f7428a;
        int i9 = gVar.f7428a;
        if (i6 != 0 && i9 != 0 && i6 != i9) {
            return false;
        }
        int size = size();
        if (size > gVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        } else if (size <= gVar.size()) {
            int g5 = g() + size;
            int g9 = g();
            int g10 = gVar.g();
            while (g9 < g5) {
                if (this.f7429b[g9] != gVar.f7429b[g10]) {
                    return false;
                }
                g9++;
                g10++;
            }
            return true;
        } else {
            StringBuilder r7 = h.r(size, "Ran off end of other: 0, ", ", ");
            r7.append(gVar.size());
            throw new IllegalArgumentException(r7.toString());
        }
    }

    public void f(byte[] bArr, int i6) {
        System.arraycopy(this.f7429b, 0, bArr, 0, i6);
    }

    public int g() {
        return 0;
    }

    public byte h(int i6) {
        return this.f7429b[i6];
    }

    public final int hashCode() {
        int i6 = this.f7428a;
        if (i6 == 0) {
            int size = size();
            int g5 = g();
            int i9 = size;
            for (int i10 = g5; i10 < g5 + size; i10++) {
                i9 = (i9 * 31) + this.f7429b[i10];
            }
            if (i9 == 0) {
                i6 = 1;
            } else {
                i6 = i9;
            }
            this.f7428a = i6;
        }
        return i6;
    }

    public final Iterator iterator() {
        return new C0280d(this);
    }

    public int size() {
        return this.f7429b.length;
    }

    public final String toString() {
        String str;
        C0283g gVar;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = C1807a.l(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int b9 = b(0, 47, size());
            if (b9 == 0) {
                gVar = f7426c;
            } else {
                gVar = new C0282f(this.f7429b, g(), b9);
            }
            sb.append(C1807a.l(gVar));
            sb.append("...");
            str = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return c.n(sb2, str, "\">");
    }
}
