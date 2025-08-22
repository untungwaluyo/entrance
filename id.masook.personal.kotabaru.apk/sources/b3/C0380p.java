package b3;

import I2.D;
import S2.e;
import U3.a;
import android.os.Handler;

/* renamed from: b3.p  reason: case insensitive filesystem */
public abstract class C0380p {

    /* renamed from: d  reason: collision with root package name */
    public static volatile e f8687d;

    /* renamed from: a  reason: collision with root package name */
    public final A0 f8688a;

    /* renamed from: b  reason: collision with root package name */
    public final a f8689b;

    /* renamed from: c  reason: collision with root package name */
    public volatile long f8690c;

    public C0380p(A0 a02) {
        D.g(a02);
        this.f8688a = a02;
        this.f8689b = new a(this, a02);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            A0 a02 = this.f8688a;
            a02.e().getClass();
            this.f8690c = System.currentTimeMillis();
            if (!d().postDelayed(this.f8689b, j)) {
                a02.a().f8421g.b(Long.valueOf(j), "Failed to schedule delayed post. time");
            }
        }
    }

    public final void c() {
        this.f8690c = 0;
        d().removeCallbacks(this.f8689b);
    }

    public final Handler d() {
        e eVar;
        if (f8687d != null) {
            return f8687d;
        }
        synchronized (C0380p.class) {
            try {
                if (f8687d == null) {
                    f8687d = new e(this.f8688a.d().getMainLooper(), 4);
                }
                eVar = f8687d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }
}
