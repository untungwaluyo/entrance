package S7;

import V7.l;
import c8.c;
import c8.e;
import c8.f;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class g implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5387a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5388b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f5389c;

    public /* synthetic */ g(Object obj, Object obj2, int i6) {
        this.f5387a = i6;
        this.f5388b = obj;
        this.f5389c = obj2;
    }

    public final Iterator iterator() {
        switch (this.f5387a) {
            case 0:
                return new e(this);
            case 1:
                return new c(this);
            default:
                return new e(this);
        }
    }

    public g(g gVar, l lVar) {
        this.f5387a = 1;
        k.f(lVar, "predicate");
        this.f5388b = gVar;
        this.f5389c = (kotlin.jvm.internal.l) lVar;
    }
}
