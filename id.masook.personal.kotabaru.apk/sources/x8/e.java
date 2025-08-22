package x8;

import E2.r;
import I7.m;
import I8.B;
import I8.l;
import com.bumptech.glide.d;
import java.io.IOException;
import java.util.ArrayList;
import k8.u;
import kotlin.jvm.internal.k;
import r8.C1681c;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public int f24222a = 4096;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f24223b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final B f24224c;

    /* renamed from: d  reason: collision with root package name */
    public C1848d[] f24225d;

    /* renamed from: e  reason: collision with root package name */
    public int f24226e;

    /* renamed from: f  reason: collision with root package name */
    public int f24227f;

    /* renamed from: g  reason: collision with root package name */
    public int f24228g;

    public e(t tVar) {
        this.f24224c = d.b(tVar);
        this.f24225d = new C1848d[8];
        this.f24226e = 7;
    }

    public final int a(int i6) {
        int i9;
        int i10 = 0;
        if (i6 > 0) {
            int length = this.f24225d.length;
            while (true) {
                length--;
                i9 = this.f24226e;
                if (length < i9 || i6 <= 0) {
                    C1848d[] dVarArr = this.f24225d;
                    System.arraycopy(dVarArr, i9 + 1, dVarArr, i9 + 1 + i10, this.f24227f);
                    this.f24226e += i10;
                } else {
                    C1848d dVar = this.f24225d[length];
                    k.c(dVar);
                    int i11 = dVar.f24221c;
                    i6 -= i11;
                    this.f24228g -= i11;
                    this.f24227f--;
                    i10++;
                }
            }
            C1848d[] dVarArr2 = this.f24225d;
            System.arraycopy(dVarArr2, i9 + 1, dVarArr2, i9 + 1 + i10, this.f24227f);
            this.f24226e += i10;
        }
        return i10;
    }

    public final l b(int i6) {
        if (i6 >= 0) {
            C1848d[] dVarArr = g.f24237a;
            if (i6 <= dVarArr.length - 1) {
                return dVarArr[i6].f24219a;
            }
        }
        int length = this.f24226e + 1 + (i6 - g.f24237a.length);
        if (length >= 0) {
            C1848d[] dVarArr2 = this.f24225d;
            if (length < dVarArr2.length) {
                C1848d dVar = dVarArr2[length];
                k.c(dVar);
                return dVar.f24219a;
            }
        }
        throw new IOException("Header index too large " + (i6 + 1));
    }

    public final void c(C1848d dVar) {
        this.f24223b.add(dVar);
        int i6 = this.f24222a;
        int i9 = dVar.f24221c;
        if (i9 > i6) {
            m.e0(this.f24225d, (u) null, 0, this.f24225d.length);
            this.f24226e = this.f24225d.length - 1;
            this.f24227f = 0;
            this.f24228g = 0;
            return;
        }
        a((this.f24228g + i9) - i6);
        int i10 = this.f24227f + 1;
        C1848d[] dVarArr = this.f24225d;
        if (i10 > dVarArr.length) {
            C1848d[] dVarArr2 = new C1848d[(dVarArr.length * 2)];
            System.arraycopy(dVarArr, 0, dVarArr2, dVarArr.length, dVarArr.length);
            this.f24226e = this.f24225d.length - 1;
            this.f24225d = dVarArr2;
        }
        int i11 = this.f24226e;
        this.f24226e = i11 - 1;
        this.f24225d[i11] = dVar;
        this.f24227f++;
        this.f24228g += i9;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [I8.i, java.lang.Object] */
    public final l d() {
        boolean z9;
        int i6;
        B b9 = this.f24224c;
        byte e9 = b9.e();
        byte[] bArr = C1681c.f22883a;
        byte b10 = e9 & 255;
        int i9 = 0;
        if ((e9 & 128) == 128) {
            z9 = true;
        } else {
            z9 = false;
        }
        long e10 = (long) e(b10, 127);
        if (!z9) {
            return b9.n(e10);
        }
        ? obj = new Object();
        int[] iArr = A.f24196a;
        k.f(b9, "source");
        r rVar = A.f24198c;
        r rVar2 = rVar;
        int i10 = 0;
        for (long j = 0; j < e10; j++) {
            int e11 = b9.e();
            byte[] bArr2 = C1681c.f22883a;
            i9 = (i9 << 8) | (e11 & 255);
            i10 += 8;
            while (i10 >= 8) {
                r[] rVarArr = (r[]) rVar2.f991c;
                k.c(rVarArr);
                rVar2 = rVarArr[(i9 >>> (i10 - 8)) & 255];
                k.c(rVar2);
                if (((r[]) rVar2.f991c) == null) {
                    obj.H0(rVar2.f989a);
                    i10 -= rVar2.f990b;
                    rVar2 = rVar;
                } else {
                    i10 -= 8;
                }
            }
        }
        while (i10 > 0) {
            r[] rVarArr2 = (r[]) rVar2.f991c;
            k.c(rVarArr2);
            r rVar3 = rVarArr2[(i9 << (8 - i10)) & 255];
            k.c(rVar3);
            if (((r[]) rVar3.f991c) != null || (i6 = rVar3.f990b) > i10) {
                break;
            }
            obj.H0(rVar3.f989a);
            i10 -= i6;
            rVar2 = rVar;
        }
        return obj.t0(obj.f2893b);
    }

    public final int e(int i6, int i9) {
        int i10 = i6 & i9;
        if (i10 < i9) {
            return i10;
        }
        int i11 = 0;
        while (true) {
            byte e9 = this.f24224c.e();
            byte[] bArr = C1681c.f22883a;
            byte b9 = e9 & 255;
            if ((e9 & 128) == 0) {
                return i9 + (b9 << i11);
            }
            i9 += (e9 & Byte.MAX_VALUE) << i11;
            i11 += 7;
        }
    }
}
