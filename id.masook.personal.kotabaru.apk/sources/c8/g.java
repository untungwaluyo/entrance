package c8;

import H7.r;
import L7.d;
import L7.j;
import N7.i;
import W7.a;
import com.bumptech.glide.c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public final class g implements Iterator, d, a {

    /* renamed from: a  reason: collision with root package name */
    public int f9195a;

    /* renamed from: b  reason: collision with root package name */
    public Object f9196b;

    /* renamed from: c  reason: collision with root package name */
    public Iterator f9197c;

    /* renamed from: d  reason: collision with root package name */
    public d f9198d;

    public final RuntimeException a() {
        int i6 = this.f9195a;
        if (i6 == 4) {
            return new NoSuchElementException();
        }
        if (i6 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f9195a);
    }

    public final void b(Object obj, i iVar) {
        this.f9196b = obj;
        this.f9195a = 3;
        this.f9198d = iVar;
    }

    public final L7.i getContext() {
        return j.f3822a;
    }

    public final void h(Object obj) {
        c.p(obj);
        this.f9195a = 4;
    }

    public final boolean hasNext() {
        while (true) {
            int i6 = this.f9195a;
            if (i6 != 0) {
                if (i6 == 1) {
                    Iterator it = this.f9197c;
                    k.c(it);
                    if (it.hasNext()) {
                        this.f9195a = 2;
                        return true;
                    }
                    this.f9197c = null;
                } else if (i6 == 2 || i6 == 3) {
                    return true;
                } else {
                    if (i6 == 4) {
                        return false;
                    }
                    throw a();
                }
            }
            this.f9195a = 5;
            d dVar = this.f9198d;
            k.c(dVar);
            this.f9198d = null;
            dVar.h(r.f2055a);
        }
    }

    public final Object next() {
        int i6 = this.f9195a;
        if (i6 == 0 || i6 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        } else if (i6 == 2) {
            this.f9195a = 1;
            Iterator it = this.f9197c;
            k.c(it);
            return it.next();
        } else if (i6 == 3) {
            this.f9195a = 0;
            Object obj = this.f9196b;
            this.f9196b = null;
            return obj;
        } else {
            throw a();
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
