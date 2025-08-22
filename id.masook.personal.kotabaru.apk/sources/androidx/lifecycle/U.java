package androidx.lifecycle;

import K5.h;
import P0.e;
import android.app.Application;
import android.os.Bundle;
import android.support.v4.media.session.i;
import com.google.android.gms.internal.measurement.A1;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import w0.c;

public final class U implements Z {

    /* renamed from: a  reason: collision with root package name */
    public final Application f7599a;

    /* renamed from: b  reason: collision with root package name */
    public final Y f7600b;

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f7601c;

    /* renamed from: d  reason: collision with root package name */
    public final C0324x f7602d;

    /* renamed from: e  reason: collision with root package name */
    public final h f7603e;

    public U(Application application, e eVar, Bundle bundle) {
        Y y8;
        this.f7603e = eVar.a();
        this.f7602d = eVar.h();
        this.f7601c = bundle;
        this.f7599a = application;
        if (application != null) {
            if (Y.f7610d == null) {
                Y.f7610d = new Y(application);
            }
            y8 = Y.f7610d;
            k.c(y8);
        } else {
            y8 = new Y((Application) null);
        }
        this.f7600b = y8;
    }

    public final X a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final X b(d dVar, c cVar) {
        return c(A1.k(dVar), cVar);
    }

    public final X c(Class cls, c cVar) {
        Constructor constructor;
        z4.d dVar = Q.f7593e;
        LinkedHashMap linkedHashMap = cVar.f23803a;
        String str = (String) linkedHashMap.get(dVar);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (linkedHashMap.get(Q.f7589a) != null && linkedHashMap.get(Q.f7590b) != null) {
            Application application = (Application) linkedHashMap.get(Y.f7611e);
            boolean isAssignableFrom = C0302a.class.isAssignableFrom(cls);
            if (!isAssignableFrom || application == null) {
                constructor = V.a(V.f7605b, cls);
            } else {
                constructor = V.a(V.f7604a, cls);
            }
            if (constructor == null) {
                return this.f7600b.c(cls, cVar);
            }
            if (!isAssignableFrom || application == null) {
                return V.b(cls, constructor, Q.c(cVar));
            }
            return V.b(cls, constructor, application, Q.c(cVar));
        } else if (this.f7602d != null) {
            return d(cls, str);
        } else {
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
    }

    public final X d(Class cls, String str) {
        Constructor constructor;
        X x;
        C0324x xVar = this.f7602d;
        if (xVar != null) {
            boolean isAssignableFrom = C0302a.class.isAssignableFrom(cls);
            Application application = this.f7599a;
            if (!isAssignableFrom || application == null) {
                constructor = V.a(V.f7605b, cls);
            } else {
                constructor = V.a(V.f7604a, cls);
            }
            if (constructor != null) {
                h hVar = this.f7603e;
                k.c(hVar);
                N b9 = Q.b(hVar.p(str), this.f7601c);
                O o5 = new O(str, b9);
                o5.b(hVar, xVar);
                C0316o oVar = xVar.f7642d;
                if (oVar == C0316o.f7627b || oVar.compareTo(C0316o.f7629d) >= 0) {
                    hVar.I();
                } else {
                    xVar.a(new C0308g(hVar, xVar));
                }
                if (!isAssignableFrom || application == null) {
                    x = V.b(cls, constructor, b9);
                } else {
                    x = V.b(cls, constructor, application, b9);
                }
                x.a("androidx.lifecycle.savedstate.vm.tag", o5);
                return x;
            } else if (application != null) {
                return this.f7600b.a(cls);
            } else {
                if (P.f7578b == null) {
                    P.f7578b = new P(1);
                }
                k.c(P.f7578b);
                return i.n(cls);
            }
        } else {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }
}
