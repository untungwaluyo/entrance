package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.s  reason: case insensitive filesystem */
public abstract class C0294s implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final C0296u f7493a;

    /* renamed from: b  reason: collision with root package name */
    public C0296u f7494b;

    public C0294s(C0296u uVar) {
        this.f7493a = uVar;
        if (!uVar.i()) {
            this.f7494b = uVar.k();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final C0296u a() {
        C0296u b9 = b();
        b9.getClass();
        if (C0296u.h(b9, true)) {
            return b9;
        }
        throw new a0();
    }

    public final C0296u b() {
        if (!this.f7494b.i()) {
            return this.f7494b;
        }
        C0296u uVar = this.f7494b;
        uVar.getClass();
        Q q5 = Q.f7380c;
        q5.getClass();
        q5.a(uVar.getClass()).b(uVar);
        uVar.j();
        return this.f7494b;
    }

    public final void c() {
        if (!this.f7494b.i()) {
            C0296u k2 = this.f7493a.k();
            C0296u uVar = this.f7494b;
            Q q5 = Q.f7380c;
            q5.getClass();
            q5.a(k2.getClass()).a(k2, uVar);
            this.f7494b = k2;
        }
    }

    public final Object clone() {
        C0294s sVar = (C0294s) this.f7493a.e(5);
        sVar.f7494b = b();
        return sVar;
    }
}
