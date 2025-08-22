package j8;

import H7.r;
import L7.b;
import L7.d;
import L7.i;
import L7.j;
import M7.a;
import N7.c;
import d8.m;
import f8.C0966w;
import i8.C1137h;
import kotlin.jvm.internal.k;

public final class t extends c implements C1137h {

    /* renamed from: d  reason: collision with root package name */
    public final C1137h f19780d;

    /* renamed from: e  reason: collision with root package name */
    public final i f19781e;

    /* renamed from: f  reason: collision with root package name */
    public final int f19782f;

    /* renamed from: g  reason: collision with root package name */
    public i f19783g;

    /* renamed from: h  reason: collision with root package name */
    public d f19784h;

    public t(C1137h hVar, i iVar) {
        super(r.f19778a, j.f3822a);
        this.f19780d = hVar;
        this.f19781e = iVar;
        this.f19782f = ((Number) iVar.w(0, new b(5))).intValue();
    }

    public final Object c(Object obj, d dVar) {
        try {
            Object j = j(dVar, obj);
            if (j == a.f4149a) {
                return j;
            }
            return r.f2055a;
        } catch (Throwable th) {
            this.f19783g = new o(dVar.getContext(), th);
            throw th;
        }
    }

    public final N7.d e() {
        d dVar = this.f19784h;
        if (dVar instanceof N7.d) {
            return (N7.d) dVar;
        }
        return null;
    }

    public final StackTraceElement f() {
        return null;
    }

    public final Object g(Object obj) {
        Throwable a3 = H7.i.a(obj);
        if (a3 != null) {
            this.f19783g = new o(getContext(), a3);
        }
        d dVar = this.f19784h;
        if (dVar != null) {
            dVar.h(obj);
        }
        return a.f4149a;
    }

    public final i getContext() {
        i iVar = this.f19783g;
        if (iVar == null) {
            return j.f3822a;
        }
        return iVar;
    }

    public final Object j(d dVar, Object obj) {
        i context = dVar.getContext();
        C0966w.h(context);
        i iVar = this.f19783g;
        if (iVar != context) {
            if (iVar instanceof o) {
                throw new IllegalStateException(m.t("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((o) iVar).f19777b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            } else if (((Number) context.w(0, new d8.t(this, 2))).intValue() == this.f19782f) {
                this.f19783g = context;
            } else {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f19781e + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
        }
        this.f19784h = dVar;
        u uVar = v.f19786a;
        C1137h hVar = this.f19780d;
        k.d(hVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        uVar.getClass();
        Object c9 = hVar.c(obj, this);
        if (!k.a(c9, a.f4149a)) {
            this.f19784h = null;
        }
        return c9;
    }
}
