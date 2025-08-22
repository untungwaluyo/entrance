package d;

import H7.r;
import I7.j;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class s extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f15511h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ y f15512i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(y yVar, int i6) {
        super(1);
        this.f15511h = i6;
        this.f15512i = yVar;
    }

    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f15511h) {
            case 0:
                k.f((C0826a) obj, "backEvent");
                y yVar = this.f15512i;
                j jVar = yVar.f15528b;
                ListIterator listIterator = jVar.listIterator(jVar.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((m6.k) obj2).f20604a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                m6.k kVar = (m6.k) obj2;
                if (yVar.f15529c != null) {
                    yVar.b();
                }
                yVar.f15529c = kVar;
                return r.f2055a;
            default:
                k.f((C0826a) obj, "backEvent");
                y yVar2 = this.f15512i;
                if (yVar2.f15529c == null) {
                    j jVar2 = yVar2.f15528b;
                    ListIterator listIterator2 = jVar2.listIterator(jVar2.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((m6.k) obj3).f20604a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    m6.k kVar2 = (m6.k) obj3;
                }
                return r.f2055a;
        }
    }
}
