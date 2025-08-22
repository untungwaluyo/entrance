package q;

import E0.d;
import android.os.Looper;
import v7.C1806a;

public final class a extends C1806a {

    /* renamed from: b  reason: collision with root package name */
    public static volatile a f22240b;

    /* renamed from: c  reason: collision with root package name */
    public static final d f22241c = new d(1);

    /* renamed from: a  reason: collision with root package name */
    public final b f22242a = new b();

    public static a q() {
        if (f22240b != null) {
            return f22240b;
        }
        synchronized (a.class) {
            try {
                if (f22240b == null) {
                    f22240b = new a();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f22240b;
    }

    public final void r(Runnable runnable) {
        b bVar = this.f22242a;
        if (bVar.f22245c == null) {
            synchronized (bVar.f22243a) {
                try {
                    if (bVar.f22245c == null) {
                        bVar.f22245c = b.q(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bVar.f22245c.post(runnable);
    }
}
