package M6;

import L7.d;
import R6.h;
import R6.i;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import io.sentry.android.replay.capture.f;
import java.io.Serializable;
import java.util.TimerTask;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import n6.C1454g;

public final class g extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4144a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4145b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Serializable f4146c;

    public /* synthetic */ g(Object obj, Serializable serializable, int i6) {
        this.f4144a = i6;
        this.f4145b = obj;
        this.f4146c = serializable;
    }

    public final void run() {
        Serializable serializable = this.f4146c;
        Object obj = this.f4145b;
        switch (this.f4144a) {
            case 0:
                int i6 = PresensiRebuildActivity.f17826Z;
                i iVar = (i) ((PresensiRebuildActivity) obj).f17830E.getValue();
                iVar.getClass();
                String str = (String) serializable;
                k.f(str, "search");
                C0966w.q(Q.g(iVar), (L7.i) null, (C0965v) null, new h(iVar, str, (d) null), 3);
                return;
            default:
                C1454g gVar = (C1454g) obj;
                gVar.z0.post(new f((t) serializable, gVar, 16));
                return;
        }
    }
}
