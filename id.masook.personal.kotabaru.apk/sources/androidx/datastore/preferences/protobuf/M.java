package androidx.datastore.preferences.protobuf;

import H0.C0024w;
import android.support.v4.media.session.h;

public final class M implements U {

    /* renamed from: a  reason: collision with root package name */
    public final C0296u f7375a;

    /* renamed from: b  reason: collision with root package name */
    public final c0 f7376b;

    /* renamed from: c  reason: collision with root package name */
    public final C0290n f7377c;

    public M(c0 c0Var, C0290n nVar, C0296u uVar) {
        this.f7376b = c0Var;
        nVar.getClass();
        this.f7377c = nVar;
        this.f7375a = uVar;
    }

    public final void a(Object obj, Object obj2) {
        V.A(this.f7376b, obj, obj2);
    }

    public final void b(Object obj) {
        this.f7376b.getClass();
        c0.b(obj);
        this.f7377c.getClass();
        h.w(obj);
        throw null;
    }

    public final boolean c(Object obj) {
        this.f7377c.getClass();
        h.w(obj);
        throw null;
    }

    public final void d(Object obj, D d9) {
        this.f7377c.getClass();
        h.w(obj);
        throw null;
    }

    public final int e(C0296u uVar) {
        this.f7376b.getClass();
        return uVar.unknownFields.hashCode();
    }

    public final void f(Object obj, C0024w wVar, C0289m mVar) {
        this.f7376b.getClass();
        c0.a(obj);
        this.f7377c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    public final boolean g(C0296u uVar, C0296u uVar2) {
        this.f7376b.getClass();
        if (!uVar.unknownFields.equals(uVar2.unknownFields)) {
            return false;
        }
        return true;
    }

    public final int h(C0296u uVar) {
        this.f7376b.getClass();
        b0 b0Var = uVar.unknownFields;
        int i6 = b0Var.f7414d;
        if (i6 != -1) {
            return i6;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < b0Var.f7411a; i10++) {
            int M8 = C0287k.M(2, b0Var.f7412b[i10] >>> 3);
            i9 += C0287k.w(3, (C0283g) b0Var.f7413c[i10]) + M8 + (C0287k.L(1) * 2);
        }
        b0Var.f7414d = i9;
        return i9;
    }

    public final C0296u newInstance() {
        C0296u uVar = this.f7375a;
        if (uVar instanceof C0296u) {
            return uVar.k();
        }
        return ((C0294s) uVar.e(5)).b();
    }
}
