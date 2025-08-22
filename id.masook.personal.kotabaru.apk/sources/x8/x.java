package x8;

import A1.c;
import A6.f;
import I8.C0105e;
import java.net.SocketTimeoutException;
import t8.C1744b;

public final class x extends C0105e {

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ y f24314m;

    public x(y yVar) {
        this.f24314m = yVar;
    }

    public final void j() {
        this.f24314m.e(C1846b.CANCEL);
        q qVar = this.f24314m.f24316b;
        synchronized (qVar) {
            long j = qVar.f24275n;
            long j5 = qVar.f24274m;
            if (j >= j5) {
                qVar.f24274m = j5 + 1;
                qVar.f24276o = System.nanoTime() + ((long) 1000000000);
                C1744b.c(qVar.f24270h, c.n(new StringBuilder(), qVar.f24265c, " ping"), new f(qVar, 27));
            }
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
