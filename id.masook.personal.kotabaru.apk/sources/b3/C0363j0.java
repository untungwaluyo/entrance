package b3;

import C.c;
import H0.w0;
import I0.K;
import I2.D;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.k;

/* renamed from: b3.j0  reason: case insensitive filesystem */
public final class C0363j0 extends w0 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0369l0 f8614h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0363j0(C0369l0 l0Var) {
        super(20);
        Objects.requireNonNull(l0Var);
        this.f8614h = l0Var;
    }

    public final Object c(Object obj) {
        LinkedHashMap linkedHashMap;
        String str = (String) obj;
        D.d(str);
        C0369l0 l0Var = this.f8614h;
        l0Var.n();
        D.d(str);
        C0377o oVar = l0Var.f8030c.f8238c;
        K1.S(oVar);
        c u02 = oVar.u0(str);
        if (u02 == null) {
            return null;
        }
        Y y8 = ((C0389s0) l0Var.f2148b).f8737f;
        C0389s0.l(y8);
        y8.f8428o.b(str, "Populate EES config from database on cache miss. appId");
        l0Var.u(str, l0Var.v(str, (byte[]) u02.f463b));
        C0363j0 j0Var = l0Var.f8640k;
        synchronized (((C0334A) j0Var.f1846g)) {
            Set entrySet = ((K) j0Var.f1845f).f2198a.entrySet();
            k.e(entrySet, "map.entries");
            linkedHashMap = new LinkedHashMap(entrySet.size());
            Set<Map.Entry> entrySet2 = ((K) j0Var.f1845f).f2198a.entrySet();
            k.e(entrySet2, "map.entries");
            for (Map.Entry entry : entrySet2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (com.google.android.gms.internal.measurement.D) linkedHashMap.get(str);
    }
}
