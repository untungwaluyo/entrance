package T3;

import K5.e;
import java.util.Iterator;
import java.util.ListIterator;

public final class c extends d {

    /* renamed from: c  reason: collision with root package name */
    public final transient int f5454c;

    /* renamed from: d  reason: collision with root package name */
    public final transient int f5455d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ d f5456e;

    public c(d dVar, int i6, int i9) {
        this.f5456e = dVar;
        this.f5454c = i6;
        this.f5455d = i9;
    }

    public final Object[] b() {
        return this.f5456e.b();
    }

    public final int c() {
        return this.f5456e.f() + this.f5454c + this.f5455d;
    }

    public final int f() {
        return this.f5456e.f() + this.f5454c;
    }

    public final Object get(int i6) {
        e.d(i6, this.f5455d);
        return this.f5456e.get(i6 + this.f5454c);
    }

    /* renamed from: i */
    public final d subList(int i6, int i9) {
        e.h(i6, i9, this.f5455d);
        int i10 = this.f5454c;
        return this.f5456e.subList(i6 + i10, i9 + i10);
    }

    public final Iterator iterator() {
        return listIterator(0);
    }

    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final int size() {
        return this.f5455d;
    }

    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i6) {
        return listIterator(i6);
    }
}
