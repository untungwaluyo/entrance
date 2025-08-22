package K0;

import R0.c;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.J1;
import kotlin.jvm.internal.k;

public final class q implements c {

    /* renamed from: a  reason: collision with root package name */
    public final c f3339a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3340b = J1.d();

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x f3341c;

    public q(x xVar, c cVar) {
        k.f(cVar, "delegate");
        this.f3341c = xVar;
        this.f3339a = cVar;
    }

    public final boolean Z() {
        if (getLong(0) != 0) {
            return true;
        }
        return false;
    }

    public final void close() {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            this.f3339a.close();
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final boolean e0() {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.e0();
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final int getColumnCount() {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.getColumnCount();
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final String getColumnName(int i6) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.getColumnName(i6);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final double getDouble(int i6) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.getDouble(i6);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final long getLong(int i6) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.getLong(i6);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void i(int i6) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            this.f3339a.i(i6);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final boolean isNull(int i6) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.isNull(i6);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void j(int i6, double d9) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            this.f3339a.j(i6, d9);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void l(int i6, long j) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            this.f3339a.l(i6, j);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final String m(int i6) {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            return this.f3339a.m(i6);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void reset() {
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            this.f3339a.reset();
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void v(int i6, String str) {
        k.f(str, "value");
        if (this.f3341c.f3372d.get()) {
            A1.H(21, "Statement is recycled");
            throw null;
        } else if (this.f3340b == J1.d()) {
            this.f3339a.v(i6, str);
        } else {
            A1.H(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
