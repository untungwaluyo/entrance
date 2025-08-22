package O3;

import P3.j;
import P3.o;
import a.C0252a;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import f3.C0933j;
import f3.C0939p;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final i f4488a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4489b;

    public e(i iVar, Context context) {
        new Handler(Looper.getMainLooper());
        this.f4488a = iVar;
        this.f4489b = context;
    }

    public static void b(a aVar, Activity activity) {
        PendingIntent pendingIntent;
        k.a();
        if (aVar != null) {
            PendingIntent pendingIntent2 = null;
            PendingIntent pendingIntent3 = aVar.f4483b;
            if (pendingIntent3 != null) {
                pendingIntent = pendingIntent3;
            } else {
                pendingIntent = null;
            }
            if (pendingIntent != null && !aVar.f4484c) {
                aVar.f4484c = true;
                if (pendingIntent3 != null) {
                    pendingIntent2 = pendingIntent3;
                }
                activity.startIntentSenderForResult(pendingIntent2.getIntentSender(), 1234, (Intent) null, 0, 0, 0, (Bundle) null);
            }
        }
    }

    public final C0939p a() {
        String packageName = this.f4489b.getPackageName();
        j jVar = i.f4498e;
        i iVar = this.f4488a;
        o oVar = iVar.f4500a;
        if (oVar == null) {
            Object[] objArr = {-9};
            jVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                j.b(jVar.f4551a, "onError(%d)", objArr);
            }
            return C0252a.p(new G2.j(-9));
        }
        jVar.a("requestUpdateInfo(%s)", packageName);
        C0933j jVar2 = new C0933j();
        oVar.a().post(new g(oVar, jVar2, jVar2, new g(iVar, jVar2, packageName, jVar2)));
        return jVar2.f16151a;
    }
}
