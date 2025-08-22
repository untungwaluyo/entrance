package D7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class c extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f667h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f668i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, int i6) {
        super(1);
        this.f667h = i6;
        this.f668i = obj;
    }

    public final Object invoke(Object obj) {
        switch (this.f667h) {
            case 0:
                V7.l lVar = (V7.l) obj;
                k.g(lVar, "it");
                return lVar.invoke(this.f668i);
            default:
                Iterable iterable = (Iterable) obj;
                k.g(iterable, "receiver$0");
                for (Object next : iterable) {
                    if (k.a(next, this.f668i)) {
                        return next;
                    }
                }
                return null;
        }
    }
}
