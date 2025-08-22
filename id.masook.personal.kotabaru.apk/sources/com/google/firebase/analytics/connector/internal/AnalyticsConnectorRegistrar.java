package com.google.firebase.analytics.connector.internal;

import I2.D;
import V2.d;
import V3.g;
import X3.a;
import X3.b;
import android.content.Context;
import android.os.Bundle;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.c;
import b4.h;
import b4.j;
import com.google.android.gms.internal.measurement.C0573l0;
import com.google.firebase.components.ComponentRegistrar;
import d4.C0846b;
import io.sentry.hints.i;
import java.util.Arrays;
import java.util.List;
import y4.C1884c;

public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* access modifiers changed from: private */
    public static a lambda$getComponents$0(c cVar) {
        g gVar = (g) cVar.a(g.class);
        Context context = (Context) cVar.a(Context.class);
        C1884c cVar2 = (C1884c) cVar.a(C1884c.class);
        D.g(gVar);
        D.g(context);
        D.g(cVar2);
        D.g(context.getApplicationContext());
        if (b.f6371c == null) {
            synchronized (b.class) {
                try {
                    if (b.f6371c == null) {
                        Bundle bundle = new Bundle(1);
                        gVar.a();
                        if ("[DEFAULT]".equals(gVar.f5978b)) {
                            ((j) cVar2).a(d.f5906c, C0846b.f15689c);
                            bundle.putBoolean("dataCollectionDefaultEnabled", gVar.h());
                        }
                        b.f6371c = new b(C0573l0.c(context, bundle).f13576b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b.f6371c;
    }

    public List<C0406b> getComponents() {
        C0405a b9 = C0406b.b(a.class);
        b9.a(h.b(g.class));
        b9.a(h.b(Context.class));
        b9.a(h.b(C1884c.class));
        b9.f8847f = i.f18971c;
        b9.c(2);
        return Arrays.asList(new C0406b[]{b9.b(), i0.b("fire-analytics", "22.5.0")});
    }
}
