package I7;

import S7.i;
import c8.f;
import d8.d;
import java.util.Iterator;
import kotlin.jvm.internal.w;

public final class l implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2833a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2834b;

    public /* synthetic */ l(Object obj, int i6) {
        this.f2833a = i6;
        this.f2834b = obj;
    }

    public final Iterator iterator() {
        switch (this.f2833a) {
            case 0:
                return w.d((Object[]) this.f2834b);
            case 1:
                return ((Iterable) this.f2834b).iterator();
            case 2:
                return new i(this);
            case 3:
                return (Iterator) this.f2834b;
            default:
                return new d((String) this.f2834b);
        }
    }
}
