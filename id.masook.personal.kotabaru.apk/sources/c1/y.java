package c1;

import I0.W;
import id.masook.masookpersonal.ui.upload.UploadToServerWorkManager;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import l1.C1393f;
import l1.q;

public final class y extends W {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f9064d = 0;

    public /* synthetic */ y(Class cls) {
        super(cls);
    }

    public final L c() {
        switch (this.f9064d) {
            case 0:
                return new L((UUID) this.f2245a, (q) this.f2246b, (LinkedHashSet) this.f2247c);
            default:
                q qVar = (q) this.f2246b;
                if (!qVar.f20399q) {
                    return new L((UUID) this.f2245a, qVar, (LinkedHashSet) this.f2247c);
                }
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(TimeUnit timeUnit, TimeUnit timeUnit2) {
        super(UploadToServerWorkManager.class);
        k.f(timeUnit, "repeatIntervalTimeUnit");
        k.f(timeUnit2, "flexIntervalTimeUnit");
        q qVar = (q) this.f2246b;
        long millis = timeUnit.toMillis(15);
        long millis2 = timeUnit2.toMillis(300000);
        int i6 = (millis > 900000 ? 1 : (millis == 900000 ? 0 : -1));
        if (i6 < 0) {
            qVar.getClass();
            G.b().getClass();
        }
        qVar.f20391h = i6 < 0 ? 900000 : millis;
        if (millis2 < 300000) {
            G.b().getClass();
        }
        if (millis2 > qVar.f20391h) {
            G.b().getClass();
        }
        qVar.f20392i = C1393f.f(millis2, 300000, qVar.f20391h);
    }
}
