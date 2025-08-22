package h6;

import G7.a;
import android.support.v4.media.session.h;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import w0.c;

/* renamed from: h6.a  reason: case insensitive filesystem */
public final class C1046a implements Z {

    /* renamed from: a  reason: collision with root package name */
    public final Map f17032a;

    public C1046a(Map map) {
        k.f(map, "viewModels");
        this.f17032a = map;
    }

    public final X a(Class cls) {
        Object obj;
        Map map = this.f17032a;
        a aVar = (a) map.get(cls);
        if (aVar == null) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (cls.isAssignableFrom((Class) ((Map.Entry) obj).getKey())) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry != null) {
                aVar = (a) entry.getValue();
            } else {
                aVar = null;
            }
            if (aVar == null) {
                throw new IllegalArgumentException("unknown model class " + cls);
            }
        }
        try {
            Object obj2 = aVar.get();
            k.d(obj2, "null cannot be cast to non-null type T of id.masook.masookpersonal.di.AppViewModelFactory.create");
            return (X) obj2;
        } catch (Exception e9) {
            throw new RuntimeException(e9);
        }
    }

    public final /* synthetic */ X b(d dVar, c cVar) {
        return h.a(this, dVar, cVar);
    }

    public final X c(Class cls, c cVar) {
        return a(cls);
    }
}
