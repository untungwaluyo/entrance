package I4;

import B4.b;
import L8.h;
import android.os.Build;
import android.os.StrictMode;
import b4.l;
import c4.C0448a;
import c4.C0454g;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class m implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2658a;

    public /* synthetic */ m(int i6) {
        this.f2658a = i6;
    }

    public final Object get() {
        switch (this.f2658a) {
            case 0:
                h hVar = FirebaseMessaging.f14325k;
                return null;
            case 1:
                return Collections.emptySet();
            case 2:
                return null;
            case 3:
                l lVar = ExecutorsRegistrar.f14311a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 23) {
                    detectNetwork.detectResourceMismatches();
                    if (i6 >= 26) {
                        detectNetwork.detectUnbufferedIo();
                    }
                }
                return new C0454g(Executors.newFixedThreadPool(4, new C0448a("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f14314d.get());
            case 4:
                l lVar2 = ExecutorsRegistrar.f14311a;
                return new C0454g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new C0448a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f14314d.get());
            case 5:
                l lVar3 = ExecutorsRegistrar.f14311a;
                return new C0454g(Executors.newCachedThreadPool(new C0448a("Firebase Blocking", 11, (StrictMode.ThreadPolicy) null)), (ScheduledExecutorService) ExecutorsRegistrar.f14314d.get());
            default:
                l lVar4 = ExecutorsRegistrar.f14311a;
                return Executors.newSingleThreadScheduledExecutor(new C0448a("Firebase Scheduler", 0, (StrictMode.ThreadPolicy) null));
        }
    }
}
