package L0;

import R0.c;
import S0.a;
import com.google.android.gms.internal.measurement.A1;

public abstract class g implements c {

    /* renamed from: a  reason: collision with root package name */
    public final a f3683a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3684b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3685c;

    public g(a aVar, String str) {
        this.f3683a = aVar;
        this.f3684b = str;
    }

    public final boolean Z() {
        if (getLong(0) != 0) {
            return true;
        }
        return false;
    }

    public final void b() {
        if (this.f3685c) {
            A1.H(21, "statement is closed");
            throw null;
        }
    }
}
