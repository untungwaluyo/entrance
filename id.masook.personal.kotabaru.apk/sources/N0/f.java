package N0;

import K5.d;
import K5.s;
import S0.h;
import java.util.Arrays;
import kotlin.jvm.internal.k;

public final class f implements h {

    /* renamed from: a  reason: collision with root package name */
    public final String f4177a;

    /* renamed from: b  reason: collision with root package name */
    public final b f4178b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f4179c = new int[0];

    /* renamed from: d  reason: collision with root package name */
    public long[] f4180d = new long[0];

    /* renamed from: e  reason: collision with root package name */
    public double[] f4181e = new double[0];

    /* renamed from: f  reason: collision with root package name */
    public String[] f4182f = new String[0];

    /* renamed from: g  reason: collision with root package name */
    public byte[][] f4183g = new byte[0][];

    public f(String str, b bVar) {
        k.f(str, "sql");
        this.f4177a = str;
        this.f4178b = bVar;
    }

    public final void B(byte[] bArr, int i6) {
        k.f(bArr, "value");
        a(4, i6);
        this.f4179c[i6] = 4;
        this.f4183g[i6] = bArr;
    }

    public final void E() {
        this.f4178b.b(new d(this, new s(15), 8));
    }

    public final int M() {
        return ((Number) this.f4178b.b(new d(this, new s(13), 8))).intValue();
    }

    public final void a(int i6, int i9) {
        int i10 = i9 + 1;
        int[] iArr = this.f4179c;
        if (iArr.length < i10) {
            int[] copyOf = Arrays.copyOf(iArr, i10);
            k.e(copyOf, "copyOf(...)");
            this.f4179c = copyOf;
        }
        if (i6 == 1) {
            long[] jArr = this.f4180d;
            if (jArr.length < i10) {
                long[] copyOf2 = Arrays.copyOf(jArr, i10);
                k.e(copyOf2, "copyOf(...)");
                this.f4180d = copyOf2;
            }
        } else if (i6 == 2) {
            double[] dArr = this.f4181e;
            if (dArr.length < i10) {
                double[] copyOf3 = Arrays.copyOf(dArr, i10);
                k.e(copyOf3, "copyOf(...)");
                this.f4181e = copyOf3;
            }
        } else if (i6 == 3) {
            String[] strArr = this.f4182f;
            if (strArr.length < i10) {
                Object[] copyOf4 = Arrays.copyOf(strArr, i10);
                k.e(copyOf4, "copyOf(...)");
                this.f4182f = (String[]) copyOf4;
            }
        } else if (i6 == 4) {
            byte[][] bArr = this.f4183g;
            if (bArr.length < i10) {
                Object[] copyOf5 = Arrays.copyOf(bArr, i10);
                k.e(copyOf5, "copyOf(...)");
                this.f4183g = (byte[][]) copyOf5;
            }
        }
    }

    public final void close() {
        this.f4179c = new int[0];
        this.f4180d = new long[0];
        this.f4181e = new double[0];
        this.f4182f = new String[0];
        this.f4183g = new byte[0][];
    }

    public final void g(int i6, String str) {
        k.f(str, "value");
        a(3, i6);
        this.f4179c[i6] = 3;
        this.f4182f[i6] = str;
    }

    public final void i(int i6) {
        a(5, i6);
        this.f4179c[i6] = 5;
    }

    public final void j(int i6, double d9) {
        a(2, i6);
        this.f4179c[i6] = 2;
        this.f4181e[i6] = d9;
    }

    public final long j0() {
        return ((Number) this.f4178b.b(new d(this, new s(14), 8))).longValue();
    }

    public final void l(int i6, long j) {
        a(1, i6);
        this.f4179c[i6] = 1;
        this.f4180d[i6] = j;
    }
}
