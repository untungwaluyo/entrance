package I4;

import C0.a;
import E0.d;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.EnhancedIntentService;
import f3.C0933j;
import y1.C1868e;

public final class H extends Binder {

    /* renamed from: g  reason: collision with root package name */
    public final C1868e f2608g;

    public H(C1868e eVar) {
        this.f2608g = eVar;
    }

    public final void a(I i6) {
        if (Binder.getCallingUid() == Process.myUid()) {
            Log.isLoggable("FirebaseMessaging", 3);
            Intent intent = i6.f2609a;
            C1868e eVar = this.f2608g;
            eVar.getClass();
            int i9 = EnhancedIntentService.f14319f;
            EnhancedIntentService enhancedIntentService = (EnhancedIntentService) eVar.f24377b;
            C0933j jVar = new C0933j();
            enhancedIntentService.f14320a.execute(new C0094h(enhancedIntentService, intent, jVar, 0));
            jVar.f16151a.b(new d(0), new a(i6, 3));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
