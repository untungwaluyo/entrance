package I7;

import O3.b;
import android.support.v4.media.session.h;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.k;

public final class e extends f implements RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2821a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f2822b;

    /* renamed from: c  reason: collision with root package name */
    public int f2823c;

    /* renamed from: d  reason: collision with root package name */
    public final List f2824d;

    public e(f fVar, int i6, int i9) {
        k.f(fVar, "list");
        this.f2824d = fVar;
        this.f2822b = i6;
        b.g(i6, i9, fVar.a());
        this.f2823c = i9 - i6;
    }

    public final int a() {
        switch (this.f2821a) {
            case 0:
                return this.f2823c;
            default:
                return this.f2823c;
        }
    }

    public final Object get(int i6) {
        switch (this.f2821a) {
            case 0:
                int i9 = this.f2823c;
                if (i6 < 0 || i6 >= i9) {
                    throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
                }
                return ((f) this.f2824d).get(this.f2822b + i6);
            default:
                int i10 = this.f2823c;
                if (i6 < 0 || i6 >= i10) {
                    throw new IndexOutOfBoundsException(h.m(i6, i10, "index: ", ", size: "));
                }
                return this.f2824d.get(this.f2822b + i6);
        }
    }

    public List subList(int i6, int i9) {
        switch (this.f2821a) {
            case 0:
                b.g(i6, i9, this.f2823c);
                int i10 = this.f2822b;
                return new e((f) this.f2824d, i6 + i10, i10 + i9);
            default:
                return super.subList(i6, i9);
        }
    }

    public e(List list) {
        this.f2824d = list;
    }
}
