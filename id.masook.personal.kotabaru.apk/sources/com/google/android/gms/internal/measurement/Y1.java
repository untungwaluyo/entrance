package com.google.android.gms.internal.measurement;

import A1.c;
import androidx.datastore.preferences.protobuf.C0280d;
import c1.K;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

public class Y1 implements Iterable, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public static final Y1 f13388c = new Y1(C0590o2.f13601b);

    /* renamed from: a  reason: collision with root package name */
    public int f13389a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f13390b;

    static {
        int i6 = U1.f13351a;
    }

    public Y1(byte[] bArr) {
        bArr.getClass();
        this.f13390b = bArr;
    }

    public static Y1 f(byte[] bArr, int i6, int i9) {
        g(i6, i6 + i9, bArr.length);
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i6, bArr2, 0, i9);
        return new Y1(bArr2);
    }

    public static int g(int i6, int i9, int i10) {
        int i11 = i9 - i6;
        if ((i6 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i6);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        } else if (i9 < i6) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 44 + String.valueOf(i9).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i6);
            sb2.append(", ");
            sb2.append(i9);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i9).length() + 15 + String.valueOf(i10).length());
            sb3.append("End index: ");
            sb3.append(i9);
            sb3.append(" >= ");
            sb3.append(i10);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    public byte a(int i6) {
        return this.f13390b[i6];
    }

    public byte b(int i6) {
        return this.f13390b[i6];
    }

    public int c() {
        return this.f13390b.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Y1) || c() != ((Y1) obj).c()) {
            return false;
        }
        if (c() == 0) {
            return true;
        }
        if (!(obj instanceof Y1)) {
            return obj.equals(this);
        }
        Y1 y12 = (Y1) obj;
        int i6 = this.f13389a;
        int i9 = y12.f13389a;
        if (i6 != 0 && i9 != 0 && i6 != i9) {
            return false;
        }
        int c9 = c();
        if (c9 > y12.c()) {
            int c10 = c();
            StringBuilder sb = new StringBuilder(String.valueOf(c9).length() + 18 + String.valueOf(c10).length());
            sb.append("Length too large: ");
            sb.append(c9);
            sb.append(c10);
            throw new IllegalArgumentException(sb.toString());
        } else if (c9 <= y12.c()) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < c9) {
                if (this.f13390b[i10] != y12.f13390b[i11]) {
                    return false;
                }
                i10++;
                i11++;
            }
            return true;
        } else {
            int c11 = y12.c();
            StringBuilder sb2 = new StringBuilder(String.valueOf(c9).length() + 27 + String.valueOf(c11).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(c9);
            sb2.append(", ");
            sb2.append(c11);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public final int hashCode() {
        int i6 = this.f13389a;
        if (i6 != 0) {
            return i6;
        }
        int c9 = c();
        int i9 = c9;
        for (int i10 = 0; i10 < c9; i10++) {
            i9 = (i9 * 31) + this.f13390b[i10];
        }
        if (i9 == 0) {
            i9 = 1;
        }
        this.f13389a = i9;
        return i9;
    }

    public final /* synthetic */ Iterator iterator() {
        return new C0280d(this);
    }

    public final String toString() {
        String str;
        Y1 y12;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int c9 = c();
        if (c() <= 50) {
            str = K.C(this);
        } else {
            int g5 = g(0, 47, c());
            if (g5 == 0) {
                y12 = f13388c;
            } else {
                y12 = new X1(this.f13390b, g5);
            }
            str = K.C(y12).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(c9);
        sb.append(" contents=\"");
        return c.n(sb, str, "\">");
    }
}
