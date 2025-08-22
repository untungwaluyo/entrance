package io.sentry.android.replay;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class q extends ArrayList {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f18762a;

    public q(s sVar) {
        this.f18762a = sVar;
    }

    public final boolean add(Object obj) {
        View view = (View) obj;
        k.f(view, "element");
        Iterator it = this.f18762a.f18766c.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(view, true);
        }
        return super.add(view);
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        Iterator it = this.f18762a.f18766c.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                eVar.a((View) it2.next(), true);
            }
        }
        return super.addAll(collection);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof View)) {
            return false;
        }
        return super.contains((View) obj);
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof View)) {
            return -1;
        }
        return super.indexOf((View) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof View)) {
            return -1;
        }
        return super.lastIndexOf((View) obj);
    }

    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof View)) {
            return false;
        }
        return super.remove((View) obj);
    }

    public final Object remove(int i6) {
        Object remove = super.remove(i6);
        k.e(remove, "super.removeAt(index)");
        View view = (View) remove;
        Iterator it = this.f18762a.f18766c.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(view, false);
        }
        return view;
    }
}
