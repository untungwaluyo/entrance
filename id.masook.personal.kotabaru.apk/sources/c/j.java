package C;

import B.d;
import B.h;

public final class j extends p {
    public final void a(e eVar) {
        g gVar = this.f508h;
        if (gVar.f479c && !gVar.j) {
            gVar.d((int) ((((float) ((g) gVar.f487l.get(0)).f483g) * ((h) this.f502b).f323q0) + 0.5f));
        }
    }

    public final void d() {
        d dVar = this.f502b;
        h hVar = (h) dVar;
        int i6 = hVar.f324r0;
        int i9 = hVar.f325s0;
        int i10 = hVar.f327u0;
        g gVar = this.f508h;
        if (i10 == 1) {
            if (i6 != -1) {
                gVar.f487l.add(dVar.f208T.f221d.f508h);
                this.f502b.f208T.f221d.f508h.f486k.add(gVar);
                gVar.f482f = i6;
            } else if (i9 != -1) {
                gVar.f487l.add(dVar.f208T.f221d.f509i);
                this.f502b.f208T.f221d.f509i.f486k.add(gVar);
                gVar.f482f = -i9;
            } else {
                gVar.f478b = true;
                gVar.f487l.add(dVar.f208T.f221d.f509i);
                this.f502b.f208T.f221d.f509i.f486k.add(gVar);
            }
            m(this.f502b.f221d.f508h);
            m(this.f502b.f221d.f509i);
            return;
        }
        if (i6 != -1) {
            gVar.f487l.add(dVar.f208T.f223e.f508h);
            this.f502b.f208T.f223e.f508h.f486k.add(gVar);
            gVar.f482f = i6;
        } else if (i9 != -1) {
            gVar.f487l.add(dVar.f208T.f223e.f509i);
            this.f502b.f208T.f223e.f509i.f486k.add(gVar);
            gVar.f482f = -i9;
        } else {
            gVar.f478b = true;
            gVar.f487l.add(dVar.f208T.f223e.f509i);
            this.f502b.f208T.f223e.f509i.f486k.add(gVar);
        }
        m(this.f502b.f223e.f508h);
        m(this.f502b.f223e.f509i);
    }

    public final void e() {
        d dVar = this.f502b;
        int i6 = ((h) dVar).f327u0;
        g gVar = this.f508h;
        if (i6 == 1) {
            dVar.f213Y = gVar.f483g;
        } else {
            dVar.f214Z = gVar.f483g;
        }
    }

    public final void f() {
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
