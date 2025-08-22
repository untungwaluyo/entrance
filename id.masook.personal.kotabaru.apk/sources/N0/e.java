package N0;

import S0.a;
import S0.g;
import S0.h;
import android.content.ContentValues;
import android.database.Cursor;
import f8.C0969z;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;

public final class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final b f4176a;

    public e(b bVar) {
        this.f4176a = bVar;
    }

    public final void H() {
        b bVar = this.f4176a;
        try {
            a aVar = bVar.f4172h;
            k.c(aVar);
            aVar.H();
        } finally {
            bVar.a();
        }
    }

    public final void I() {
        b bVar = this.f4176a;
        try {
            bVar.c().I();
        } catch (Throwable th) {
            bVar.a();
            throw th;
        }
    }

    public final void K(String str) {
        k.f(str, "sql");
        b bVar = this.f4176a;
        try {
            a c9 = bVar.c();
            k.f(c9, "db");
            c9.K(str);
        } finally {
            bVar.a();
        }
    }

    public final h N(String str) {
        k.f(str, "sql");
        return new f(str, this.f4176a);
    }

    public final void Q() {
        I();
    }

    public final boolean T() {
        b bVar = this.f4176a;
        if (bVar.f4172h == null) {
            return false;
        }
        return ((Boolean) bVar.b(c.f4174a)).booleanValue();
    }

    public final boolean Y() {
        return ((Boolean) this.f4176a.b(d.f4175b)).booleanValue();
    }

    public final void a0(Object[] objArr) {
        b bVar = this.f4176a;
        try {
            a c9 = bVar.c();
            k.f(c9, "db");
            c9.a0(objArr);
        } finally {
            bVar.a();
        }
    }

    public final void b0() {
        a aVar = this.f4176a.f4172h;
        k.c(aVar);
        aVar.b0();
    }

    public final void close() {
        b bVar = this.f4176a;
        synchronized (bVar.f4168d) {
            try {
                bVar.f4173i = true;
                C0969z zVar = bVar.j;
                if (zVar != null) {
                    zVar.a((CancellationException) null);
                }
                bVar.j = null;
                a aVar = bVar.f4172h;
                if (aVar != null) {
                    aVar.close();
                }
                bVar.f4172h = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d0() {
        b bVar = this.f4176a;
        try {
            bVar.c().d0();
        } catch (Throwable th) {
            bVar.a();
            throw th;
        }
    }

    public final int g0(ContentValues contentValues, Object[] objArr) {
        b bVar = this.f4176a;
        try {
            a c9 = bVar.c();
            k.f(c9, "db");
            return c9.g0(contentValues, objArr);
        } finally {
            bVar.a();
        }
    }

    public final boolean isOpen() {
        a aVar = this.f4176a.f4172h;
        if (aVar != null) {
            return aVar.isOpen();
        }
        return false;
    }

    public final Cursor o0(g gVar) {
        b bVar = this.f4176a;
        k.f(gVar, "query");
        try {
            return new g(bVar.c().o0(gVar), bVar);
        } catch (Throwable th) {
            bVar.a();
            throw th;
        }
    }
}
