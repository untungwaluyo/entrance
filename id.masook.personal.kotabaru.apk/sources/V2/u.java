package V2;

import l1.C1393f;

public final class u extends v {

    /* renamed from: c  reason: collision with root package name */
    public final transient int f5951c;

    /* renamed from: d  reason: collision with root package name */
    public final transient int f5952d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ v f5953e;

    public u(v vVar, int i6, int i9) {
        this.f5953e = vVar;
        this.f5951c = i6;
        this.f5952d = i9;
    }

    public final Object[] a() {
        return this.f5953e.a();
    }

    public final int b() {
        return this.f5953e.b() + this.f5951c;
    }

    public final int c() {
        return this.f5953e.b() + this.f5951c + this.f5952d;
    }

    public final boolean f() {
        return true;
    }

    public final Object get(int i6) {
        C1393f.y(i6, this.f5952d);
        return this.f5953e.get(i6 + this.f5951c);
    }

    /* renamed from: h */
    public final v subList(int i6, int i9) {
        C1393f.z(i6, i9, this.f5952d);
        int i10 = this.f5951c;
        return this.f5953e.subList(i6 + i10, i9 + i10);
    }

    public final int size() {
        return this.f5952d;
    }
}
