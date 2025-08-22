package I7;

import W7.a;
import d8.C0858b;
import d8.c;
import java.util.Iterator;
import kotlin.jvm.internal.w;

public final class k implements Iterable, a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2831a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2832b;

    public /* synthetic */ k(Object obj, int i6) {
        this.f2831a = i6;
        this.f2832b = obj;
    }

    public final Iterator iterator() {
        switch (this.f2831a) {
            case 0:
                return w.d((Object[]) this.f2832b);
            default:
                return new C0858b((c) this.f2832b);
        }
    }
}
