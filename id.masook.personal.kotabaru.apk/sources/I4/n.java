package I4;

import E0.d;
import E2.b;
import E2.o;
import E2.q;
import O2.a;
import a.C0252a;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import androidx.datastore.preferences.protobuf.i0;
import com.google.firebase.messaging.FirebaseMessaging;
import f3.C0939p;
import java.io.IOException;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2659a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f2660b;

    public /* synthetic */ n(FirebaseMessaging firebaseMessaging, int i6) {
        this.f2659a = i6;
        this.f2660b = firebaseMessaging;
    }

    private final void a() {
        FirebaseMessaging firebaseMessaging = this.f2660b;
        if (firebaseMessaging.f14332e.j() && firebaseMessaging.i(firebaseMessaging.d())) {
            synchronized (firebaseMessaging) {
                if (!firebaseMessaging.f14336i) {
                    firebaseMessaging.h(0);
                }
            }
        }
    }

    public final void run() {
        C0939p pVar;
        int i6;
        switch (this.f2659a) {
            case 0:
                a();
                return;
            default:
                FirebaseMessaging firebaseMessaging = this.f2660b;
                Context context = firebaseMessaging.f14329b;
                i0.o(context);
                boolean g5 = firebaseMessaging.g();
                if (Build.VERSION.SDK_INT >= 29) {
                    SharedPreferences f9 = a.f(context);
                    if (!f9.contains("proxy_retention") || f9.getBoolean("proxy_retention", false) != g5) {
                        b bVar = (b) firebaseMessaging.f14330c.f2501c;
                        if (bVar.f942c.b() >= 241100000) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("proxy_retention", g5);
                            q d9 = q.d(bVar.f941b);
                            synchronized (d9) {
                                i6 = d9.f985a;
                                d9.f985a = i6 + 1;
                            }
                            pVar = d9.e(new o(i6, 4, bundle, 0));
                        } else {
                            pVar = C0252a.p(new IOException("SERVICE_NOT_AVAILABLE"));
                        }
                        pVar.d(new d(0), new u(context, g5));
                    }
                }
                if (firebaseMessaging.g()) {
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
