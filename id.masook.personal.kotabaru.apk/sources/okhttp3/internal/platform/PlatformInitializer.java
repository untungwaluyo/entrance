package okhttp3.internal.platform;

import A8.g;
import A8.h;
import I7.s;
import V0.b;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.k;

public final class PlatformInitializer implements b {
    public final List a() {
        return s.f2836a;
    }

    public final Object b(Context context) {
        g gVar;
        k.f(context, "context");
        h hVar = h.f160a;
        h hVar2 = h.f160a;
        if (hVar2 instanceof g) {
            gVar = (g) hVar2;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            gVar.a(context);
        }
        return h.f160a;
    }
}
