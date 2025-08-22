package com.google.protobuf;

import H0.C0024w;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.protobuf.t  reason: case insensitive filesystem */
public abstract class C0700t {

    /* renamed from: a  reason: collision with root package name */
    public int f14563a;

    /* renamed from: b  reason: collision with root package name */
    public C0024w f14564b;

    public static int c(int i6) {
        return (-(i6 & 1)) ^ (i6 >>> 1);
    }

    public static long d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static C0695q h(byte[] bArr, int i6, int i9, boolean z9) {
        C0695q qVar = new C0695q(bArr, i6, i9, z9);
        try {
            qVar.k(i9);
            return qVar;
        } catch (C0694p0 e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static C0700t i(InputStream inputStream) {
        if (inputStream != null) {
            return new r(inputStream);
        }
        byte[] bArr = C0690n0.f14518b;
        return h(bArr, 0, bArr.length, false);
    }

    public static int x(InputStream inputStream, int i6) {
        if ((i6 & 128) == 0) {
            return i6;
        }
        int i9 = i6 & 127;
        int i10 = 7;
        while (i10 < 32) {
            int read = inputStream.read();
            if (read != -1) {
                i9 |= (read & 127) << i10;
                if ((read & 128) == 0) {
                    return i9;
                }
                i10 += 7;
            } else {
                throw C0694p0.g();
            }
        }
        while (i10 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw C0694p0.g();
            } else if ((read2 & 128) == 0) {
                return i9;
            } else {
                i10 += 7;
            }
        }
        throw C0694p0.d();
    }

    public abstract int A();

    public abstract long B();

    public abstract String C();

    public abstract String D();

    public abstract int E();

    public abstract int F();

    public abstract long G();

    public abstract boolean H(int i6);

    public abstract void a(int i6);

    public final void b() {
        if (this.f14563a >= 100) {
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
    }

    public abstract int e();

    public abstract int f();

    public abstract boolean g();

    public abstract void j(int i6);

    public abstract int k(int i6);

    public abstract boolean l();

    public abstract C0689n m();

    public abstract double n();

    public abstract int o();

    public abstract int p();

    public abstract long q();

    public abstract float r();

    public abstract void s(int i6, F0 f02, H h5);

    public abstract int t();

    public abstract long u();

    public abstract void v(F0 f02, H h5);

    public abstract int w();

    public abstract int y();

    public abstract long z();
}
