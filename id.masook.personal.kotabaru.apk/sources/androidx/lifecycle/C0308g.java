package androidx.lifecycle;

import K5.h;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: androidx.lifecycle.g  reason: case insensitive filesystem */
public final class C0308g implements C0320t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7622a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f7623b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f7624c;

    public C0308g(DefaultLifecycleObserver defaultLifecycleObserver, C0320t tVar) {
        k.f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f7623b = defaultLifecycleObserver;
        this.f7624c = tVar;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        switch (this.f7622a) {
            case 0:
                int i6 = C0307f.f7621a[nVar.ordinal()];
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f7623b;
                switch (i6) {
                    case 1:
                        defaultLifecycleObserver.onCreate(vVar);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(vVar);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(vVar);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(vVar);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(vVar);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(vVar);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    default:
                        throw new RuntimeException();
                }
                C0320t tVar = (C0320t) this.f7624c;
                if (tVar != null) {
                    tVar.a(vVar, nVar);
                    return;
                }
                return;
            case 1:
                if (nVar == C0315n.ON_START) {
                    ((C0324x) this.f7623b).f(this);
                    ((h) this.f7624c).I();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0303b) this.f7624c).f7614a;
                C0321u uVar = (C0321u) this.f7623b;
                C0303b.a((List) hashMap.get(nVar), vVar, nVar, uVar);
                C0303b.a((List) hashMap.get(C0315n.ON_ANY), vVar, nVar, uVar);
                return;
        }
    }

    public C0308g(C0321u uVar) {
        this.f7623b = uVar;
        C0305d dVar = C0305d.f7618c;
        Class<?> cls = uVar.getClass();
        C0303b bVar = (C0303b) dVar.f7619a.get(cls);
        this.f7624c = bVar == null ? dVar.a(cls, (Method[]) null) : bVar;
    }

    public C0308g(h hVar, C0324x xVar) {
        this.f7623b = xVar;
        this.f7624c = hVar;
    }
}
