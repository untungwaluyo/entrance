package androidx.lifecycle;

import C.c;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.jvm.internal.k;

public class LifecycleService extends Service implements C0322v {

    /* renamed from: a  reason: collision with root package name */
    public final c f7571a = new c(this);

    public final C0324x h() {
        return (C0324x) this.f7571a.f463b;
    }

    public final IBinder onBind(Intent intent) {
        k.f(intent, "intent");
        c cVar = this.f7571a;
        cVar.getClass();
        cVar.z(C0315n.ON_START);
        return null;
    }

    public void onCreate() {
        c cVar = this.f7571a;
        cVar.getClass();
        cVar.z(C0315n.ON_CREATE);
        super.onCreate();
    }

    public void onDestroy() {
        c cVar = this.f7571a;
        cVar.getClass();
        cVar.z(C0315n.ON_STOP);
        cVar.z(C0315n.ON_DESTROY);
        super.onDestroy();
    }

    public final void onStart(Intent intent, int i6) {
        c cVar = this.f7571a;
        cVar.getClass();
        cVar.z(C0315n.ON_START);
        super.onStart(intent, i6);
    }
}
