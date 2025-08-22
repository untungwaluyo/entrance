package a8;

import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: a8.e  reason: case insensitive filesystem */
public final class C0275e implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final long f6759a;

    /* renamed from: b  reason: collision with root package name */
    public final long f6760b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6761c;

    /* renamed from: d  reason: collision with root package name */
    public long f6762d;

    public C0275e(long j, long j5, long j9) {
        this.f6759a = j9;
        this.f6760b = j5;
        boolean z9 = false;
        int i6 = (j9 > 0 ? 1 : (j9 == 0 ? 0 : -1));
        int i9 = (j > j5 ? 1 : (j == j5 ? 0 : -1));
        if (i6 <= 0 ? i9 >= 0 : i9 <= 0) {
            z9 = true;
        }
        this.f6761c = z9;
        this.f6762d = !z9 ? j5 : j;
    }

    public final boolean hasNext() {
        return this.f6761c;
    }

    public final Object next() {
        long j = this.f6762d;
        if (j != this.f6760b) {
            this.f6762d = this.f6759a + j;
        } else if (this.f6761c) {
            this.f6761c = false;
        } else {
            throw new NoSuchElementException();
        }
        return Long.valueOf(j);
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
