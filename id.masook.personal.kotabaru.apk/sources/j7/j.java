package J7;

import I7.h;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class j extends h implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final j f3220b = new j(g.f3204n);

    /* renamed from: a  reason: collision with root package name */
    public final g f3221a;

    static {
        g gVar = g.f3204n;
    }

    public j(g gVar) {
        k.f(gVar, "backing");
        this.f3221a = gVar;
    }

    public final int a() {
        return this.f3221a.f3213i;
    }

    public final boolean add(Object obj) {
        if (this.f3221a.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        this.f3221a.c();
        return super.addAll(collection);
    }

    public final void clear() {
        this.f3221a.clear();
    }

    public final boolean contains(Object obj) {
        return this.f3221a.containsKey(obj);
    }

    public final boolean isEmpty() {
        return this.f3221a.isEmpty();
    }

    public final Iterator iterator() {
        g gVar = this.f3221a;
        gVar.getClass();
        return new d(gVar, 1);
    }

    public final boolean remove(Object obj) {
        g gVar = this.f3221a;
        gVar.c();
        int h5 = gVar.h(obj);
        if (h5 < 0) {
            return false;
        }
        gVar.l(h5);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        k.f(collection, "elements");
        this.f3221a.c();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        k.f(collection, "elements");
        this.f3221a.c();
        return super.retainAll(collection);
    }

    public j() {
        this(new g());
    }
}
