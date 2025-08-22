package H2;

import F2.b;
import F2.d;
import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import io.sentry.internal.debugmeta.c;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public final int f1954a;

    public s(int i6) {
        this.f1954a = i6;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), (PendingIntent) null, (b) null);
    }

    public abstract boolean a(o oVar);

    public abstract d[] b(o oVar);

    public abstract void c(Status status);

    public abstract void d(RuntimeException runtimeException);

    public abstract void e(o oVar);

    public abstract void f(c cVar, boolean z9);
}
