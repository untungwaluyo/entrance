package c8;

import S7.g;
import V7.l;
import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public final class e implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public Object f9192a;

    /* renamed from: b  reason: collision with root package name */
    public int f9193b = -2;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f9194c;

    public e(g gVar) {
        this.f9194c = gVar;
    }

    public final void a() {
        Object obj;
        int i6;
        int i9 = this.f9193b;
        g gVar = this.f9194c;
        if (i9 == -2) {
            obj = ((V7.a) gVar.f5388b).invoke();
        } else {
            Object obj2 = this.f9192a;
            k.c(obj2);
            obj = ((l) gVar.f5389c).invoke(obj2);
        }
        this.f9192a = obj;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        this.f9193b = i6;
    }

    public final boolean hasNext() {
        if (this.f9193b < 0) {
            a();
        }
        if (this.f9193b == 1) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (this.f9193b < 0) {
            a();
        }
        if (this.f9193b != 0) {
            Object obj = this.f9192a;
            k.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f9193b = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
