package W1;

import d2.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public final class n implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f6171a;

    public n(u uVar) {
        this.f6171a = uVar;
    }

    public final void a(boolean z9) {
        ArrayList arrayList;
        m.a();
        synchronized (this.f6171a) {
            arrayList = new ArrayList((HashSet) this.f6171a.f6193d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z9);
        }
    }
}
