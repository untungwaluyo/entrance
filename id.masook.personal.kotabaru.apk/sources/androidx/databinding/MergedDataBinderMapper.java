package androidx.databinding;

import android.view.View;
import d0.C0827a;
import d0.g;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class MergedDataBinderMapper extends C0827a {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f7343a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f7344b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final CopyOnWriteArrayList f7345c = new CopyOnWriteArrayList();

    public final g b(View view, int i6) {
        Iterator it = this.f7344b.iterator();
        while (it.hasNext()) {
            g b9 = ((C0827a) it.next()).b(view, i6);
            if (b9 != null) {
                return b9;
            }
        }
        if (e()) {
            return b(view, i6);
        }
        return null;
    }

    public final g c(View[] viewArr, int i6) {
        Iterator it = this.f7344b.iterator();
        while (it.hasNext()) {
            g c9 = ((C0827a) it.next()).c(viewArr, i6);
            if (c9 != null) {
                return c9;
            }
        }
        if (e()) {
            return c(viewArr, i6);
        }
        return null;
    }

    public final void d(C0827a aVar) {
        if (this.f7343a.add(aVar.getClass())) {
            this.f7344b.add(aVar);
            for (C0827a d9 : aVar.a()) {
                d(d9);
            }
        }
    }

    public final boolean e() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f7345c;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                Class<?> cls = Class.forName(str);
                if (C0827a.class.isAssignableFrom(cls)) {
                    d((C0827a) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z9 = true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            }
        }
        return z9;
    }
}
