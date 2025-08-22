package s1;

import C1.a;
import java.util.List;

/* renamed from: s1.c  reason: case insensitive filesystem */
public final class C1712c implements C1711b {

    /* renamed from: a  reason: collision with root package name */
    public final List f23133a;

    /* renamed from: b  reason: collision with root package name */
    public a f23134b;

    /* renamed from: c  reason: collision with root package name */
    public a f23135c = null;

    /* renamed from: d  reason: collision with root package name */
    public float f23136d = -1.0f;

    public C1712c(List list) {
        this.f23133a = list;
        this.f23134b = a(0.0f);
    }

    public final a a(float f9) {
        List list = this.f23133a;
        a aVar = (a) list.get(list.size() - 1);
        if (f9 >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            a aVar2 = (a) list.get(size);
            if (this.f23134b != aVar2 && f9 >= aVar2.b() && f9 < aVar2.a()) {
                return aVar2;
            }
        }
        return (a) list.get(0);
    }

    public final float b() {
        List list = this.f23133a;
        return ((a) list.get(list.size() - 1)).a();
    }

    public final boolean c(float f9) {
        a aVar = this.f23135c;
        a aVar2 = this.f23134b;
        if (aVar == aVar2 && this.f23136d == f9) {
            return true;
        }
        this.f23135c = aVar2;
        this.f23136d = f9;
        return false;
    }

    public final float d() {
        return ((a) this.f23133a.get(0)).b();
    }

    public final a e() {
        return this.f23134b;
    }

    public final boolean g(float f9) {
        boolean z9;
        a aVar = this.f23134b;
        if (f9 < aVar.b() || f9 >= aVar.a()) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            return !this.f23134b.c();
        }
        this.f23134b = a(f9);
        return true;
    }

    public final boolean isEmpty() {
        return false;
    }
}
