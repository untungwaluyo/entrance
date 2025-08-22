package A1;

import io.sentry.internal.debugmeta.c;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import z.e;

public abstract class d implements Closeable {

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f13e = new String[128];

    /* renamed from: a  reason: collision with root package name */
    public int f14a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f15b;

    /* renamed from: c  reason: collision with root package name */
    public String[] f16c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f17d;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f13e[i6] = String.format("\\u%04x", new Object[]{Integer.valueOf(i6)});
        }
        String[] strArr = f13e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void b();

    public abstract void e();

    public abstract void n();

    public abstract int n0();

    public abstract void p();

    public final void p0(int i6) {
        int i9 = this.f14a;
        int[] iArr = this.f15b;
        if (i9 == iArr.length) {
            if (i9 != 256) {
                this.f15b = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.f16c;
                this.f16c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.f17d;
                this.f17d = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new RuntimeException("Nesting too deep at " + r());
            }
        }
        int[] iArr3 = this.f15b;
        int i10 = this.f14a;
        this.f14a = i10 + 1;
        iArr3[i10] = i6;
    }

    public abstract int q0(c cVar);

    public final String r() {
        int i6 = this.f14a;
        int[] iArr = this.f15b;
        String[] strArr = this.f16c;
        int[] iArr2 = this.f17d;
        StringBuilder sb = new StringBuilder("$");
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = iArr[i9];
            if (i10 == 1 || i10 == 2) {
                sb.append('[');
                sb.append(iArr2[i9]);
                sb.append(']');
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                sb.append('.');
                String str = strArr[i9];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract void r0();

    public abstract void s0();

    public abstract boolean t();

    public final void t0(String str) {
        StringBuilder c9 = e.c(str, " at path ");
        c9.append(r());
        throw new IOException(c9.toString());
    }

    public abstract boolean u();

    public abstract double w();

    public abstract int x();

    public abstract String y();
}
