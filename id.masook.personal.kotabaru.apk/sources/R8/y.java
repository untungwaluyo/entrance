package R8;

import java.lang.reflect.Array;

public final class y extends X {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5222d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ X f5223e;

    public /* synthetic */ y(X x, int i6) {
        this.f5222d = i6;
        this.f5223e = x;
    }

    public final void a(M m4, Object obj) {
        switch (this.f5222d) {
            case 0:
                Iterable<Object> iterable = (Iterable) obj;
                if (iterable != null) {
                    for (Object a3 : iterable) {
                        this.f5223e.a(m4, a3);
                    }
                    return;
                }
                return;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i6 = 0; i6 < length; i6++) {
                        this.f5223e.a(m4, Array.get(obj, i6));
                    }
                    return;
                }
                return;
        }
    }
}
