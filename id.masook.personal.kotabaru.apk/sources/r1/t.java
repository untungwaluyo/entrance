package r1;

import java.util.ArrayList;
import java.util.List;
import s1.C1710a;
import s1.i;
import w1.C1824p;
import x1.b;

public final class t implements c, C1710a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22789a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f22790b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final int f22791c;

    /* renamed from: d  reason: collision with root package name */
    public final i f22792d;

    /* renamed from: e  reason: collision with root package name */
    public final i f22793e;

    /* renamed from: f  reason: collision with root package name */
    public final i f22794f;

    public t(b bVar, C1824p pVar) {
        pVar.getClass();
        this.f22789a = pVar.f23883e;
        this.f22791c = pVar.f23879a;
        i n5 = pVar.f23880b.f();
        this.f22792d = n5;
        i n9 = pVar.f23881c.f();
        this.f22793e = n9;
        i n10 = pVar.f23882d.f();
        this.f22794f = n10;
        bVar.d(n5);
        bVar.d(n9);
        bVar.d(n10);
        n5.a(this);
        n9.a(this);
        n10.a(this);
    }

    public final void b() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f22790b;
            if (i6 < arrayList.size()) {
                ((C1710a) arrayList.get(i6)).b();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void d(C1710a aVar) {
        this.f22790b.add(aVar);
    }

    public final void c(List list, List list2) {
    }
}
