package M4;

import L7.d;
import L7.i;
import Q4.j;
import V3.g;
import android.app.Application;
import android.content.Context;
import f8.C0965v;
import f8.C0966w;
import kotlin.jvm.internal.k;

/* renamed from: M4.p  reason: case insensitive filesystem */
public final class C0134p {

    /* renamed from: a  reason: collision with root package name */
    public final g f4103a;

    /* renamed from: b  reason: collision with root package name */
    public final j f4104b;

    public C0134p(g gVar, j jVar, i iVar, f0 f0Var) {
        k.f(gVar, "firebaseApp");
        k.f(jVar, "settings");
        k.f(iVar, "backgroundDispatcher");
        k.f(f0Var, "lifecycleServiceBinder");
        this.f4103a = gVar;
        this.f4104b = jVar;
        gVar.a();
        Context applicationContext = gVar.f5977a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(g0.f4060a);
            C0966w.q(C0966w.b(iVar), (i) null, (C0965v) null, new C0133o(this, iVar, f0Var, (d) null), 3);
            return;
        }
        applicationContext.getClass().toString();
    }
}
