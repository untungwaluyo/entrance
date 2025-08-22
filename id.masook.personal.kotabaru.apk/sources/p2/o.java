package p2;

import D8.a;
import java.util.Set;
import m2.C1408c;
import m2.C1410e;
import m2.f;

public final class o implements f {

    /* renamed from: a  reason: collision with root package name */
    public final Set f22173a;

    /* renamed from: b  reason: collision with root package name */
    public final i f22174b;

    /* renamed from: c  reason: collision with root package name */
    public final p f22175c;

    public o(Set set, i iVar, p pVar) {
        this.f22173a = set;
        this.f22174b = iVar;
        this.f22175c = pVar;
    }

    public final a a(String str, C1408c cVar, C1410e eVar) {
        Set set = this.f22173a;
        if (set.contains(cVar)) {
            return new a(this.f22174b, str, cVar, eVar, this.f22175c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{cVar, set}));
    }
}
