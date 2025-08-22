package C;

import B.a;
import B.d;
import java.util.Iterator;

public final class k extends p {
    public final void a(e eVar) {
        a aVar = (a) this.f502b;
        int i6 = aVar.f162s0;
        g gVar = this.f508h;
        Iterator it = gVar.f487l.iterator();
        int i9 = 0;
        int i10 = -1;
        while (it.hasNext()) {
            int i11 = ((g) it.next()).f483g;
            if (i10 == -1 || i11 < i10) {
                i10 = i11;
            }
            if (i9 < i11) {
                i9 = i11;
            }
        }
        if (i6 == 0 || i6 == 2) {
            gVar.d(i10 + aVar.f164u0);
        } else {
            gVar.d(i9 + aVar.f164u0);
        }
    }

    public final void d() {
        d dVar = this.f502b;
        if (dVar instanceof a) {
            g gVar = this.f508h;
            gVar.f478b = true;
            a aVar = (a) dVar;
            int i6 = aVar.f162s0;
            boolean z9 = aVar.f163t0;
            int i9 = 0;
            if (i6 == 0) {
                gVar.f481e = 4;
                while (i9 < aVar.f329r0) {
                    d dVar2 = aVar.f328q0[i9];
                    if (z9 || dVar2.g0 != 8) {
                        g gVar2 = dVar2.f221d.f508h;
                        gVar2.f486k.add(gVar);
                        gVar.f487l.add(gVar2);
                    }
                    i9++;
                }
                m(this.f502b.f221d.f508h);
                m(this.f502b.f221d.f509i);
            } else if (i6 == 1) {
                gVar.f481e = 5;
                while (i9 < aVar.f329r0) {
                    d dVar3 = aVar.f328q0[i9];
                    if (z9 || dVar3.g0 != 8) {
                        g gVar3 = dVar3.f221d.f509i;
                        gVar3.f486k.add(gVar);
                        gVar.f487l.add(gVar3);
                    }
                    i9++;
                }
                m(this.f502b.f221d.f508h);
                m(this.f502b.f221d.f509i);
            } else if (i6 == 2) {
                gVar.f481e = 6;
                while (i9 < aVar.f329r0) {
                    d dVar4 = aVar.f328q0[i9];
                    if (z9 || dVar4.g0 != 8) {
                        g gVar4 = dVar4.f223e.f508h;
                        gVar4.f486k.add(gVar);
                        gVar.f487l.add(gVar4);
                    }
                    i9++;
                }
                m(this.f502b.f223e.f508h);
                m(this.f502b.f223e.f509i);
            } else if (i6 == 3) {
                gVar.f481e = 7;
                while (i9 < aVar.f329r0) {
                    d dVar5 = aVar.f328q0[i9];
                    if (z9 || dVar5.g0 != 8) {
                        g gVar5 = dVar5.f223e.f509i;
                        gVar5.f486k.add(gVar);
                        gVar.f487l.add(gVar5);
                    }
                    i9++;
                }
                m(this.f502b.f223e.f508h);
                m(this.f502b.f223e.f509i);
            }
        }
    }

    public final void e() {
        d dVar = this.f502b;
        if (dVar instanceof a) {
            int i6 = ((a) dVar).f162s0;
            g gVar = this.f508h;
            if (i6 == 0 || i6 == 1) {
                dVar.f213Y = gVar.f483g;
            } else {
                dVar.f214Z = gVar.f483g;
            }
        }
    }

    public final void f() {
        this.f503c = null;
        this.f508h.c();
    }

    public final boolean k() {
        return false;
    }

    public final void m(g gVar) {
        g gVar2 = this.f508h;
        gVar2.f486k.add(gVar);
        gVar.f487l.add(gVar2);
    }
}
