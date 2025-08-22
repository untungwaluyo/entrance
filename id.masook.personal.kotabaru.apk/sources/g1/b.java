package G1;

import L8.h;
import N1.C0146c;
import N1.r;
import N1.s;
import N1.x;
import O1.a;
import q8.C1619C;

public final class b implements s {

    /* renamed from: c  reason: collision with root package name */
    public static volatile C1619C f1389c;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1390a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1391b;

    public b(int i6) {
        this.f1390a = i6;
        switch (i6) {
            case 1:
                this.f1391b = new C0146c(3);
                return;
            case 2:
                this.f1391b = new h((byte) 0, 10);
                return;
            default:
                if (f1389c == null) {
                    synchronized (b.class) {
                        try {
                            if (f1389c == null) {
                                f1389c = new C1619C();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.f1391b = f1389c;
                return;
        }
    }

    public final r a(x xVar) {
        switch (this.f1390a) {
            case 0:
                return new c((C1619C) this.f1391b, 0);
            case 1:
                return new c((C0146c) this.f1391b, 2);
            default:
                return new a((h) this.f1391b);
        }
    }
}
