package J7;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class h extends I7.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3217a;

    /* renamed from: b  reason: collision with root package name */
    public final g f3218b;

    public /* synthetic */ h(g gVar, int i6) {
        this.f3217a = i6;
        this.f3218b = gVar;
    }

    public final int a() {
        switch (this.f3217a) {
            case 0:
                return this.f3218b.f3213i;
            default:
                return this.f3218b.f3213i;
        }
    }

    public final boolean add(Object obj) {
        switch (this.f3217a) {
            case 0:
                k.f((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean addAll(Collection collection) {
        switch (this.f3217a) {
            case 0:
                k.f(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                k.f(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        switch (this.f3217a) {
            case 0:
                this.f3218b.clear();
                return;
            default:
                this.f3218b.clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.f3217a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                k.f(entry, "element");
                return this.f3218b.f(entry);
            default:
                return this.f3218b.containsKey(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.f3217a) {
            case 0:
                k.f(collection, "elements");
                return this.f3218b.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public final boolean isEmpty() {
        switch (this.f3217a) {
            case 0:
                return this.f3218b.isEmpty();
            default:
                return this.f3218b.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.f3217a) {
            case 0:
                g gVar = this.f3218b;
                gVar.getClass();
                return new d(gVar, 0);
            default:
                g gVar2 = this.f3218b;
                gVar2.getClass();
                return new d(gVar2, 1);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.f3217a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                k.f(entry, "element");
                g gVar = this.f3218b;
                gVar.getClass();
                gVar.c();
                int h5 = gVar.h(entry.getKey());
                if (h5 < 0) {
                    return false;
                }
                Object[] objArr = gVar.f3206b;
                k.c(objArr);
                if (!k.a(objArr[h5], entry.getValue())) {
                    return false;
                }
                gVar.l(h5);
                return true;
            default:
                g gVar2 = this.f3218b;
                gVar2.c();
                int h9 = gVar2.h(obj);
                if (h9 < 0) {
                    return false;
                }
                gVar2.l(h9);
                return true;
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.f3217a) {
            case 0:
                k.f(collection, "elements");
                this.f3218b.c();
                return super.removeAll(collection);
            default:
                k.f(collection, "elements");
                this.f3218b.c();
                return super.removeAll(collection);
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.f3217a) {
            case 0:
                k.f(collection, "elements");
                this.f3218b.c();
                return super.retainAll(collection);
            default:
                k.f(collection, "elements");
                this.f3218b.c();
                return super.retainAll(collection);
        }
    }
}
