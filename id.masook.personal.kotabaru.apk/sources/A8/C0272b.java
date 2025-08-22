package a8;

import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: a8.b  reason: case insensitive filesystem */
public final class C0272b implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final int f6751a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6752b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6753c;

    /* renamed from: d  reason: collision with root package name */
    public int f6754d;

    public C0272b(int i6, int i9, int i10) {
        this.f6751a = i10;
        this.f6752b = i9;
        boolean z9 = false;
        if (i10 <= 0 ? i6 >= i9 : i6 <= i9) {
            z9 = true;
        }
        this.f6753c = z9;
        this.f6754d = !z9 ? i9 : i6;
    }

    public final int a() {
        int i6 = this.f6754d;
        if (i6 != this.f6752b) {
            this.f6754d = this.f6751a + i6;
        } else if (this.f6753c) {
            this.f6753c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i6;
    }

    public final boolean hasNext() {
        return this.f6753c;
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
