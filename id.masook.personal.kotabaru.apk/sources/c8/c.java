package c8;

import S7.e;
import S7.g;
import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class c implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9184a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Iterator f9185b;

    /* renamed from: c  reason: collision with root package name */
    public int f9186c;

    /* renamed from: d  reason: collision with root package name */
    public Object f9187d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f9188e;

    public c(g gVar) {
        this.f9188e = gVar;
        this.f9185b = new e((g) gVar.f5388b);
        this.f9186c = -1;
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [V7.l, kotlin.jvm.internal.l] */
    public void a() {
        Object next;
        do {
            Iterator it = this.f9185b;
            if (it.hasNext()) {
                next = it.next();
            } else {
                this.f9186c = 0;
                return;
            }
        } while (!((Boolean) ((l) ((g) this.f9188e).f5389c).invoke(next)).booleanValue());
        this.f9187d = next;
        this.f9186c = 1;
    }

    public boolean b() {
        Iterator it;
        Iterator it2 = (Iterator) this.f9187d;
        if (it2 == null || !it2.hasNext()) {
            do {
                Iterator it3 = this.f9185b;
                if (it3.hasNext()) {
                    Object next = it3.next();
                    d dVar = (d) this.f9188e;
                    it = (Iterator) dVar.f9191c.invoke(dVar.f9190b.invoke(next));
                } else {
                    this.f9186c = 2;
                    this.f9187d = null;
                    return false;
                }
            } while (!it.hasNext());
            this.f9187d = it;
            this.f9186c = 1;
            return true;
        }
        this.f9186c = 1;
        return true;
    }

    public final boolean hasNext() {
        switch (this.f9184a) {
            case 0:
                if (this.f9186c == -1) {
                    a();
                }
                if (this.f9186c == 1) {
                    return true;
                }
                return false;
            default:
                int i6 = this.f9186c;
                if (i6 == 1) {
                    return true;
                }
                if (i6 == 2) {
                    return false;
                }
                return b();
        }
    }

    public final Object next() {
        switch (this.f9184a) {
            case 0:
                if (this.f9186c == -1) {
                    a();
                }
                if (this.f9186c != 0) {
                    Object obj = this.f9187d;
                    this.f9187d = null;
                    this.f9186c = -1;
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                int i6 = this.f9186c;
                if (i6 == 2) {
                    throw new NoSuchElementException();
                } else if (i6 != 0 || b()) {
                    this.f9186c = 0;
                    Iterator it = (Iterator) this.f9187d;
                    k.c(it);
                    return it.next();
                } else {
                    throw new NoSuchElementException();
                }
        }
    }

    public final void remove() {
        switch (this.f9184a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(d dVar) {
        this.f9188e = dVar;
        this.f9185b = dVar.f9189a.iterator();
    }
}
