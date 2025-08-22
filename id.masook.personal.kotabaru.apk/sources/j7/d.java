package J7;

import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public final class d extends f implements Iterator, a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3196e;

    public d(g gVar, int i6) {
        this.f3196e = i6;
        k.f(gVar, "map");
        this.f3203d = gVar;
        this.f3201b = -1;
        this.f3202c = gVar.f3212h;
        e();
    }

    public final Object next() {
        switch (this.f3196e) {
            case 0:
                b();
                int i6 = this.f3200a;
                g gVar = (g) this.f3203d;
                if (i6 < gVar.f3210f) {
                    this.f3200a = i6 + 1;
                    this.f3201b = i6;
                    e eVar = new e(gVar, i6);
                    e();
                    return eVar;
                }
                throw new NoSuchElementException();
            case 1:
                b();
                int i9 = this.f3200a;
                g gVar2 = (g) this.f3203d;
                if (i9 < gVar2.f3210f) {
                    this.f3200a = i9 + 1;
                    this.f3201b = i9;
                    Object obj = gVar2.f3205a[i9];
                    e();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                b();
                int i10 = this.f3200a;
                g gVar3 = (g) this.f3203d;
                if (i10 < gVar3.f3210f) {
                    this.f3200a = i10 + 1;
                    this.f3201b = i10;
                    Object[] objArr = gVar3.f3206b;
                    k.c(objArr);
                    Object obj2 = objArr[this.f3201b];
                    e();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }
}
