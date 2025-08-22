package com.google.android.gms.internal.measurement;

public final class X1 extends Y1 {

    /* renamed from: d  reason: collision with root package name */
    public final int f13383d;

    public X1(byte[] bArr, int i6) {
        super(bArr);
        Y1.g(0, i6, bArr.length);
        this.f13383d = i6;
    }

    public final byte a(int i6) {
        ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException;
        int i9 = this.f13383d;
        if (((i9 - (i6 + 1)) | i6) >= 0) {
            return this.f13390b[i6];
        }
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 11);
            sb.append("Index < 0: ");
            sb.append(i6);
            String sb2 = sb.toString();
            throw arrayIndexOutOfBoundsException;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i6).length() + 18 + String.valueOf(i9).length());
        sb3.append("Index > length: ");
        sb3.append(i6);
        sb3.append(", ");
        sb3.append(i9);
        arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException(sb3.toString());
        throw arrayIndexOutOfBoundsException;
    }

    public final byte b(int i6) {
        return this.f13390b[i6];
    }

    public final int c() {
        return this.f13383d;
    }
}
