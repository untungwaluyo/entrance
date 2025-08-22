package J7;

import I7.g;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class a implements ListIterator, W7.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3182a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f3183b;

    /* renamed from: c  reason: collision with root package name */
    public int f3184c;

    /* renamed from: d  reason: collision with root package name */
    public int f3185d;

    /* renamed from: e  reason: collision with root package name */
    public final g f3186e;

    public a(c cVar, int i6) {
        this.f3186e = cVar;
        this.f3183b = i6;
        this.f3184c = -1;
        this.f3185d = cVar.modCount;
    }

    public void a() {
        if (((b) this.f3186e).f3191e.modCount != this.f3185d) {
            throw new ConcurrentModificationException();
        }
    }

    public final void add(Object obj) {
        switch (this.f3182a) {
            case 0:
                a();
                int i6 = this.f3183b;
                this.f3183b = i6 + 1;
                b bVar = (b) this.f3186e;
                bVar.add(i6, obj);
                this.f3184c = -1;
                this.f3185d = bVar.modCount;
                return;
            default:
                b();
                int i9 = this.f3183b;
                this.f3183b = i9 + 1;
                c cVar = (c) this.f3186e;
                cVar.add(i9, obj);
                this.f3184c = -1;
                this.f3185d = cVar.modCount;
                return;
        }
    }

    public void b() {
        if (((c) this.f3186e).modCount != this.f3185d) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        switch (this.f3182a) {
            case 0:
                if (this.f3183b < ((b) this.f3186e).f3189c) {
                    return true;
                }
                return false;
            default:
                if (this.f3183b < ((c) this.f3186e).f3194b) {
                    return true;
                }
                return false;
        }
    }

    public final boolean hasPrevious() {
        switch (this.f3182a) {
            case 0:
                if (this.f3183b > 0) {
                    return true;
                }
                return false;
            default:
                if (this.f3183b > 0) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f3182a) {
            case 0:
                a();
                int i6 = this.f3183b;
                b bVar = (b) this.f3186e;
                if (i6 < bVar.f3189c) {
                    this.f3183b = i6 + 1;
                    this.f3184c = i6;
                    return bVar.f3187a[bVar.f3188b + i6];
                }
                throw new NoSuchElementException();
            default:
                b();
                int i9 = this.f3183b;
                c cVar = (c) this.f3186e;
                if (i9 < cVar.f3194b) {
                    this.f3183b = i9 + 1;
                    this.f3184c = i9;
                    return cVar.f3193a[i9];
                }
                throw new NoSuchElementException();
        }
    }

    public final int nextIndex() {
        switch (this.f3182a) {
            case 0:
                return this.f3183b;
            default:
                return this.f3183b;
        }
    }

    public final Object previous() {
        switch (this.f3182a) {
            case 0:
                a();
                int i6 = this.f3183b;
                if (i6 > 0) {
                    int i9 = i6 - 1;
                    this.f3183b = i9;
                    this.f3184c = i9;
                    b bVar = (b) this.f3186e;
                    return bVar.f3187a[bVar.f3188b + i9];
                }
                throw new NoSuchElementException();
            default:
                b();
                int i10 = this.f3183b;
                if (i10 > 0) {
                    int i11 = i10 - 1;
                    this.f3183b = i11;
                    this.f3184c = i11;
                    return ((c) this.f3186e).f3193a[i11];
                }
                throw new NoSuchElementException();
        }
    }

    public final int previousIndex() {
        switch (this.f3182a) {
            case 0:
                return this.f3183b - 1;
            default:
                return this.f3183b - 1;
        }
    }

    public final void remove() {
        switch (this.f3182a) {
            case 0:
                a();
                int i6 = this.f3184c;
                if (i6 != -1) {
                    b bVar = (b) this.f3186e;
                    bVar.b(i6);
                    this.f3183b = this.f3184c;
                    this.f3184c = -1;
                    this.f3185d = bVar.modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            default:
                b();
                int i9 = this.f3184c;
                if (i9 != -1) {
                    c cVar = (c) this.f3186e;
                    cVar.b(i9);
                    this.f3183b = this.f3184c;
                    this.f3184c = -1;
                    this.f3185d = cVar.modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
    }

    public final void set(Object obj) {
        switch (this.f3182a) {
            case 0:
                a();
                int i6 = this.f3184c;
                if (i6 != -1) {
                    ((b) this.f3186e).set(i6, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            default:
                b();
                int i9 = this.f3184c;
                if (i9 != -1) {
                    ((c) this.f3186e).set(i9, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
    }

    public a(b bVar, int i6) {
        this.f3186e = bVar;
        this.f3183b = i6;
        this.f3184c = -1;
        this.f3185d = bVar.modCount;
    }
}
