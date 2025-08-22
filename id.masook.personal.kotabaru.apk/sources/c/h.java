package C;

import java.util.Iterator;

public class h extends g {

    /* renamed from: m  reason: collision with root package name */
    public int f488m;

    public h(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f481e = 2;
        } else {
            this.f481e = 3;
        }
    }

    public final void d(int i6) {
        if (!this.j) {
            this.j = true;
            this.f483g = i6;
            Iterator it = this.f486k.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                eVar.a(eVar);
            }
        }
    }
}
