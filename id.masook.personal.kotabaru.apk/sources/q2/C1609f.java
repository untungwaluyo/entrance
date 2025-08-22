package q2;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import io.sentry.C1219j1;
import java.util.HashMap;

/* renamed from: q2.f  reason: case insensitive filesystem */
public final class C1609f {

    /* renamed from: a  reason: collision with root package name */
    public final C1219j1 f22331a;

    /* renamed from: b  reason: collision with root package name */
    public final C1607d f22332b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f22333c = new HashMap();

    public C1609f(Context context, C1607d dVar) {
        C1219j1 j1Var = new C1219j1(15, (Object) context, false);
        this.f22331a = j1Var;
        this.f22332b = dVar;
    }

    public final synchronized C1611h a(String str) {
        if (this.f22333c.containsKey(str)) {
            return (C1611h) this.f22333c.get(str);
        }
        CctBackendFactory D9 = this.f22331a.D(str);
        if (D9 == null) {
            return null;
        }
        C1607d dVar = this.f22332b;
        C1611h create = D9.create(new C1605b(dVar.f22326a, dVar.f22327b, dVar.f22328c, str));
        this.f22333c.put(str, create);
        return create;
    }
}
