package b3;

import L1.d;
import O2.b;
import android.util.Log;

/* renamed from: b3.i0  reason: case insensitive filesystem */
public final class C0360i0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8609a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C0389s0 f8610b;

    public C0360i0(K1 k12) {
        this.f8610b = k12.f8246l;
    }

    public final boolean a() {
        switch (this.f8609a) {
            case 0:
                C0389s0 s0Var = this.f8610b;
                try {
                    d a3 = b.a(s0Var.f8732a);
                    if (a3 == null) {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        y8.f8428o.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                        return false;
                    } else if (a3.b(128, "com.android.vending").versionCode >= 80837300) {
                        return true;
                    } else {
                        return false;
                    }
                } catch (Exception e9) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.f8428o.b(e9, "Failed to retrieve Play Store version for Install Referrer");
                    return false;
                }
            default:
                Y y10 = this.f8610b.f8737f;
                C0389s0.l(y10);
                return Log.isLoggable(y10.w(), 3);
        }
    }

    public C0360i0(C0389s0 s0Var, H0 h02) {
        this.f8610b = s0Var;
    }
}
