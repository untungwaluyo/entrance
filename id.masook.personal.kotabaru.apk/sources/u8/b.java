package u8;

import E1.c;
import I8.A;
import I8.B;
import I8.I;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1621E;
import q8.C1628L;
import q8.C1657w;
import q8.C1658x;
import v8.d;
import v8.f;
import w8.g;
import x8.q;
import x8.r;

public final class b implements C1658x {

    /* renamed from: a  reason: collision with root package name */
    public static final b f23500a = new Object();

    public final C1628L intercept(C1657w wVar) {
        d dVar;
        f fVar = (f) wVar;
        o oVar = fVar.f23790a;
        oVar.getClass();
        synchronized (oVar) {
            try {
                if (!oVar.f23557l) {
                    throw new IllegalStateException("released");
                } else if (oVar.f23556k) {
                    throw new IllegalStateException("Check failed.");
                } else if (oVar.j) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i iVar = oVar.f23553g;
        k.c(iVar);
        p c9 = iVar.c();
        C1619C c10 = oVar.f23547a;
        c9.getClass();
        k.f(c10, "client");
        q qVar = c9.f23570l;
        if (qVar != null) {
            dVar = new r(c10, c9, fVar, qVar);
        } else {
            Socket socket = c9.f23565f;
            int i6 = fVar.f23796g;
            socket.setSoTimeout(i6);
            B b9 = c9.f23568i;
            I G9 = b9.f2850a.G();
            long j = (long) i6;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            G9.g(j, timeUnit);
            A a3 = c9.j;
            a3.f2847a.G().g((long) fVar.f23797h, timeUnit);
            dVar = new g(c10, c9, b9, a3);
        }
        c cVar = new c(oVar, iVar, dVar);
        oVar.f23555i = cVar;
        oVar.f23559n = cVar;
        synchronized (oVar) {
            oVar.j = true;
            oVar.f23556k = true;
        }
        if (!oVar.f23558m) {
            return f.a(fVar, 0, cVar, (C1621E) null, 61).b(fVar.f23794e);
        }
        throw new IOException("Canceled");
    }
}
