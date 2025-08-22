package O2;

import L1.d;
import android.content.Context;

public final class b {

    /* renamed from: b  reason: collision with root package name */
    public static final b f4480b;

    /* renamed from: a  reason: collision with root package name */
    public d f4481a;

    /* JADX WARNING: type inference failed for: r0v0, types: [O2.b, java.lang.Object] */
    static {
        ? obj = new Object();
        obj.f4481a = null;
        f4480b = obj;
    }

    public static d a(Context context) {
        d dVar;
        b bVar = f4480b;
        synchronized (bVar) {
            try {
                if (bVar.f4481a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f4481a = new d(context);
                }
                dVar = bVar.f4481a;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return dVar;
    }
}
