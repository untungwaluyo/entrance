package M4;

import G7.a;
import P4.b;
import P4.c;
import Q4.n;
import V3.g;
import V7.l;
import android.content.Context;
import f0.C0901h;
import j0.e;
import kotlin.jvm.internal.k;

/* renamed from: M4.m  reason: case insensitive filesystem */
public final class C0131m implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4094a;

    /* renamed from: b  reason: collision with root package name */
    public final a f4095b;

    public /* synthetic */ C0131m(a aVar, int i6) {
        this.f4094a = i6;
        this.f4095b = aVar;
    }

    public final Object get() {
        a aVar = this.f4095b;
        switch (this.f4094a) {
            case 0:
                return new C0130l((B4.b) ((c) aVar).f4574a);
            case 1:
                g gVar = (g) ((c) aVar).f4574a;
                k.f(gVar, "firebaseApp");
                P p5 = P.f3970a;
                return P.a(gVar);
            case 2:
                Context context = (Context) ((c) aVar).f4574a;
                k.f(context, "appContext");
                return e.a(new K4.c((l) C0135q.f4105i), new r(context, 0));
            case 3:
                Context context2 = (Context) ((c) aVar).f4574a;
                k.f(context2, "appContext");
                return e.a(new K4.c((l) C0135q.j), new r(context2, 1));
            case 4:
                return new f0((Context) ((c) aVar).f4574a);
            case 5:
                return new Q4.a((Context) ((c) aVar).f4574a);
            default:
                return new n((C0901h) aVar.get());
        }
    }
}
