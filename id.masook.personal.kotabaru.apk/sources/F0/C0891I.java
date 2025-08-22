package f0;

import H7.r;
import V7.p;
import f8.C0960p;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: f0.I  reason: case insensitive filesystem */
public final class C0891I extends l implements p {

    /* renamed from: h  reason: collision with root package name */
    public static final C0891I f15971h = new l(2);

    public final Object invoke(Object obj, Object obj2) {
        O o5 = (O) obj;
        Throwable th = (Throwable) obj2;
        k.f(o5, "msg");
        if (th == null) {
            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        o5.f15998b.R(new C0960p(th, false));
        return r.f2055a;
    }
}
