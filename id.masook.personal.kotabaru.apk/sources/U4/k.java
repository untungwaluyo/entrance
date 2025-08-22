package U4;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class k implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public m f5594a;

    /* renamed from: b  reason: collision with root package name */
    public m f5595b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f5596c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n f5597d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5598e;

    public k(n nVar, int i6) {
        this.f5598e = i6;
        this.f5597d = nVar;
        this.f5594a = nVar.f5616f.f5604d;
        this.f5596c = nVar.f5615e;
    }

    public final Object a() {
        return b();
    }

    public final m b() {
        m mVar = this.f5594a;
        n nVar = this.f5597d;
        if (mVar == nVar.f5616f) {
            throw new NoSuchElementException();
        } else if (nVar.f5615e == this.f5596c) {
            this.f5594a = mVar.f5604d;
            this.f5595b = mVar;
            return mVar;
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        if (this.f5594a != this.f5597d.f5616f) {
            return true;
        }
        return false;
    }

    public Object next() {
        switch (this.f5598e) {
            case 1:
                return b().f5606f;
            default:
                return a();
        }
    }

    public final void remove() {
        m mVar = this.f5595b;
        if (mVar != null) {
            n nVar = this.f5597d;
            nVar.c(mVar, true);
            this.f5595b = null;
            this.f5596c = nVar.f5615e;
            return;
        }
        throw new IllegalStateException();
    }
}
