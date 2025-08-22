package B;

import C.i;
import C.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import z.e;
import z.f;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public HashSet f181a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f182b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f183c;

    /* renamed from: d  reason: collision with root package name */
    public final d f184d;

    /* renamed from: e  reason: collision with root package name */
    public final int f185e;

    /* renamed from: f  reason: collision with root package name */
    public c f186f;

    /* renamed from: g  reason: collision with root package name */
    public int f187g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f188h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public f f189i;

    public c(d dVar, int i6) {
        this.f184d = dVar;
        this.f185e = i6;
    }

    public final void a(c cVar, int i6) {
        b(cVar, i6, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i6, int i9, boolean z9) {
        if (cVar == null) {
            j();
            return true;
        } else if (!z9 && !i(cVar)) {
            return false;
        } else {
            this.f186f = cVar;
            if (cVar.f181a == null) {
                cVar.f181a = new HashSet();
            }
            HashSet hashSet = this.f186f.f181a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.f187g = i6;
            this.f188h = i9;
            return true;
        }
    }

    public final void c(int i6, o oVar, ArrayList arrayList) {
        HashSet hashSet = this.f181a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                i.b(((c) it.next()).f184d, i6, arrayList, oVar);
            }
        }
    }

    public final int d() {
        if (!this.f183c) {
            return 0;
        }
        return this.f182b;
    }

    public final int e() {
        c cVar;
        if (this.f184d.g0 == 8) {
            return 0;
        }
        int i6 = this.f188h;
        if (i6 == Integer.MIN_VALUE || (cVar = this.f186f) == null || cVar.f184d.g0 != 8) {
            return this.f187g;
        }
        return i6;
    }

    public final c f() {
        int i6 = this.f185e;
        int d9 = e.d(i6);
        d dVar = this.f184d;
        switch (d9) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.f200K;
            case 2:
                return dVar.f201L;
            case 3:
                return dVar.f198I;
            case 4:
                return dVar.f199J;
            default:
                throw new AssertionError(A1.c.q(i6));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f181a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (this.f186f != null) {
            return true;
        }
        return false;
    }

    public final boolean i(c cVar) {
        boolean z9;
        boolean z10;
        boolean z11 = false;
        if (cVar == null) {
            return false;
        }
        int i6 = this.f185e;
        d dVar = cVar.f184d;
        int i9 = cVar.f185e;
        if (i9 != i6) {
            switch (e.d(i6)) {
                case 0:
                case 7:
                case 8:
                    return false;
                case 1:
                case 3:
                    if (i9 == 2 || i9 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!(dVar instanceof h)) {
                        return z9;
                    }
                    if (z9 || i9 == 8) {
                        z11 = true;
                    }
                    return z11;
                case 2:
                case 4:
                    if (i9 == 3 || i9 == 5) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!(dVar instanceof h)) {
                        return z10;
                    }
                    if (z10 || i9 == 9) {
                        z11 = true;
                    }
                    return z11;
                case 5:
                    if (i9 == 2 || i9 == 4) {
                        return false;
                    }
                    return true;
                case 6:
                    if (i9 == 6 || i9 == 8 || i9 == 9) {
                        return false;
                    }
                    return true;
                default:
                    throw new AssertionError(A1.c.q(i6));
            }
        } else if (i6 != 6 || (dVar.f194E && this.f184d.f194E)) {
            return true;
        } else {
            return false;
        }
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f186f;
        if (!(cVar == null || (hashSet = cVar.f181a) == null)) {
            hashSet.remove(this);
            if (this.f186f.f181a.size() == 0) {
                this.f186f.f181a = null;
            }
        }
        this.f181a = null;
        this.f186f = null;
        this.f187g = 0;
        this.f188h = Integer.MIN_VALUE;
        this.f183c = false;
        this.f182b = 0;
    }

    public final void k() {
        f fVar = this.f189i;
        if (fVar == null) {
            this.f189i = new f(1);
        } else {
            fVar.c();
        }
    }

    public final void l(int i6) {
        this.f182b = i6;
        this.f183c = true;
    }

    public final String toString() {
        return this.f184d.f228h0 + ":" + A1.c.q(this.f185e);
    }
}
