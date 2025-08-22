package y;

import com.bumptech.glide.d;

/* renamed from: y.f  reason: case insensitive filesystem */
public final class C1854f extends d {
    public final boolean c(C1856h hVar, C1852d dVar, C1852d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f24355b != dVar) {
                    return false;
                }
                hVar.f24355b = dVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(C1856h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f24354a != obj) {
                    return false;
                }
                hVar.f24354a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(C1856h hVar, C1855g gVar, C1855g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f24356c != gVar) {
                    return false;
                }
                hVar.f24356c = gVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(C1855g gVar, C1855g gVar2) {
        gVar.f24349b = gVar2;
    }

    public final void x(C1855g gVar, Thread thread) {
        gVar.f24348a = thread;
    }
}
