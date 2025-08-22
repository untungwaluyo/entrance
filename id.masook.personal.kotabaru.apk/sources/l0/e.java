package L0;

import android.database.Cursor;
import com.google.android.gms.internal.measurement.A1;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final class e extends g {

    /* renamed from: d  reason: collision with root package name */
    public int[] f3676d;

    /* renamed from: e  reason: collision with root package name */
    public long[] f3677e;

    /* renamed from: f  reason: collision with root package name */
    public double[] f3678f;

    /* renamed from: g  reason: collision with root package name */
    public String[] f3679g;

    /* renamed from: h  reason: collision with root package name */
    public byte[][] f3680h;

    /* renamed from: i  reason: collision with root package name */
    public Cursor f3681i;

    public static void n(Cursor cursor, int i6) {
        if (i6 < 0 || i6 >= cursor.getColumnCount()) {
            A1.H(25, "column index out of range");
            throw null;
        }
    }

    public final void c(int i6, int i9) {
        int i10 = i9 + 1;
        int[] iArr = this.f3676d;
        if (iArr.length < i10) {
            int[] copyOf = Arrays.copyOf(iArr, i10);
            k.e(copyOf, "copyOf(...)");
            this.f3676d = copyOf;
        }
        if (i6 == 1) {
            long[] jArr = this.f3677e;
            if (jArr.length < i10) {
                long[] copyOf2 = Arrays.copyOf(jArr, i10);
                k.e(copyOf2, "copyOf(...)");
                this.f3677e = copyOf2;
            }
        } else if (i6 == 2) {
            double[] dArr = this.f3678f;
            if (dArr.length < i10) {
                double[] copyOf3 = Arrays.copyOf(dArr, i10);
                k.e(copyOf3, "copyOf(...)");
                this.f3678f = copyOf3;
            }
        } else if (i6 == 3) {
            String[] strArr = this.f3679g;
            if (strArr.length < i10) {
                Object[] copyOf4 = Arrays.copyOf(strArr, i10);
                k.e(copyOf4, "copyOf(...)");
                this.f3679g = (String[]) copyOf4;
            }
        } else if (i6 == 4) {
            byte[][] bArr = this.f3680h;
            if (bArr.length < i10) {
                Object[] copyOf5 = Arrays.copyOf(bArr, i10);
                k.e(copyOf5, "copyOf(...)");
                this.f3680h = (byte[][]) copyOf5;
            }
        }
    }

    public final void close() {
        if (!this.f3685c) {
            b();
            this.f3676d = new int[0];
            this.f3677e = new long[0];
            this.f3678f = new double[0];
            this.f3679g = new String[0];
            this.f3680h = new byte[0][];
            reset();
        }
        this.f3685c = true;
    }

    public final void e() {
        if (this.f3681i == null) {
            this.f3681i = this.f3683a.o0(new C1868e(this, 9));
        }
    }

    public final boolean e0() {
        b();
        e();
        Cursor cursor = this.f3681i;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final int getColumnCount() {
        b();
        e();
        Cursor cursor = this.f3681i;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    public final String getColumnName(int i6) {
        b();
        e();
        Cursor cursor = this.f3681i;
        if (cursor != null) {
            n(cursor, i6);
            String columnName = cursor.getColumnName(i6);
            k.e(columnName, "getColumnName(...)");
            return columnName;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final double getDouble(int i6) {
        b();
        Cursor p5 = p();
        n(p5, i6);
        return p5.getDouble(i6);
    }

    public final long getLong(int i6) {
        b();
        Cursor p5 = p();
        n(p5, i6);
        return p5.getLong(i6);
    }

    public final void i(int i6) {
        b();
        c(5, i6);
        this.f3676d[i6] = 5;
    }

    public final boolean isNull(int i6) {
        b();
        Cursor p5 = p();
        n(p5, i6);
        return p5.isNull(i6);
    }

    public final void j(int i6, double d9) {
        b();
        c(2, i6);
        this.f3676d[i6] = 2;
        this.f3678f[i6] = d9;
    }

    public final void l(int i6, long j) {
        b();
        c(1, i6);
        this.f3676d[i6] = 1;
        this.f3677e[i6] = j;
    }

    public final String m(int i6) {
        b();
        Cursor p5 = p();
        n(p5, i6);
        String string = p5.getString(i6);
        k.e(string, "getString(...)");
        return string;
    }

    public final Cursor p() {
        Cursor cursor = this.f3681i;
        if (cursor != null) {
            return cursor;
        }
        A1.H(21, "no row");
        throw null;
    }

    public final void reset() {
        b();
        Cursor cursor = this.f3681i;
        if (cursor != null) {
            cursor.close();
        }
        this.f3681i = null;
    }

    public final void v(int i6, String str) {
        k.f(str, "value");
        b();
        c(3, i6);
        this.f3676d[i6] = 3;
        this.f3679g[i6] = str;
    }
}
