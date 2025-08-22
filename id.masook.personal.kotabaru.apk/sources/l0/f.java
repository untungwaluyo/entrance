package L0;

import S0.a;
import S0.h;
import com.google.android.gms.internal.measurement.A1;
import kotlin.jvm.internal.k;

public final class f extends g {

    /* renamed from: d  reason: collision with root package name */
    public final h f3682d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(a aVar, String str) {
        super(aVar, str);
        k.f(aVar, "db");
        k.f(str, "sql");
        this.f3682d = aVar.N(str);
    }

    public final void close() {
        this.f3682d.close();
        this.f3685c = true;
    }

    public final boolean e0() {
        b();
        this.f3682d.E();
        return false;
    }

    public final int getColumnCount() {
        b();
        return 0;
    }

    public final String getColumnName(int i6) {
        b();
        A1.H(21, "no row");
        throw null;
    }

    public final double getDouble(int i6) {
        b();
        A1.H(21, "no row");
        throw null;
    }

    public final long getLong(int i6) {
        b();
        A1.H(21, "no row");
        throw null;
    }

    public final void i(int i6) {
        b();
        this.f3682d.i(i6);
    }

    public final boolean isNull(int i6) {
        b();
        A1.H(21, "no row");
        throw null;
    }

    public final void j(int i6, double d9) {
        b();
        this.f3682d.j(i6, d9);
    }

    public final void l(int i6, long j) {
        b();
        this.f3682d.l(i6, j);
    }

    public final String m(int i6) {
        b();
        A1.H(21, "no row");
        throw null;
    }

    public final void v(int i6, String str) {
        k.f(str, "value");
        b();
        this.f3682d.g(i6, str);
    }

    public final void reset() {
    }
}
