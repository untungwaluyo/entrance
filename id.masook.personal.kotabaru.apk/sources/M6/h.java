package M6;

import A3.u;
import L8.d;
import P6.b;
import P6.o;
import U6.g;
import V6.c;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.masookpersonal.util.connection.ConnectionService;
import io.sentry.C1255t1;
import io.sentry.android.core.M;
import io.sentry.android.core.Z;
import io.sentry.transport.n;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;

public final class h extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4147a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4148b;

    public /* synthetic */ h(Object obj, int i6) {
        this.f4147a = i6;
        this.f4148b = obj;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [Y6.a, java.lang.Object] */
    public final void run() {
        switch (this.f4147a) {
            case 0:
                PresensiRebuildActivity presensiRebuildActivity = (PresensiRebuildActivity) this.f4148b;
                presensiRebuildActivity.f17846V.post(new u((Object) presensiRebuildActivity, 9));
                return;
            case 1:
                b bVar = (b) this.f4148b;
                bVar.f4600D0.post(new u((Object) bVar, 11));
                return;
            case 2:
                o oVar = (o) this.f4148b;
                oVar.f4640G0.post(new u((Object) oVar, 12));
                return;
            case 3:
                g gVar = (g) this.f4148b;
                gVar.f5733A0.post(new u((Object) gVar, 13));
                return;
            case 4:
                WebviewActivity webviewActivity = (WebviewActivity) this.f4148b;
                webviewActivity.f17944F.post(new c(webviewActivity, 1));
                return;
            case 5:
                try {
                    d b9 = d.b();
                    boolean a3 = ConnectionService.a((ConnectionService) this.f4148b);
                    ? obj = new Object();
                    obj.f6559a = a3;
                    b9.e(obj);
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 6:
                M m4 = (M) this.f4148b;
                C1255t1 t1Var = m4.f18303f;
                if (m4.f18304g) {
                    t1Var.d();
                }
                t1Var.h().getReplayController().stop();
                t1Var.h().getContinuousProfiler().f(false);
                return;
            case 7:
                io.sentry.transport.o oVar2 = (io.sentry.transport.o) this.f4148b;
                Iterator it = ((CopyOnWriteArrayList) oVar2.f19448e).iterator();
                while (it.hasNext()) {
                    ((n) it.next()).d(oVar2);
                }
                return;
            case 8:
                LoginActivity loginActivity = (LoginActivity) this.f4148b;
                loginActivity.f17668H.post(new Z(loginActivity, 11));
                return;
            default:
                VerifikasiOtpActivity verifikasiOtpActivity = (VerifikasiOtpActivity) this.f4148b;
                verifikasiOtpActivity.f17690G.post(new Z(verifikasiOtpActivity, 12));
                return;
        }
    }
}
