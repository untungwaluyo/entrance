package I4;

import I2.C0075g;
import V.C0194d;
import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public final /* synthetic */ class C implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f2582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledThreadPoolExecutor f2583b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f2584c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0194d f2585d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0075g f2586e;

    public /* synthetic */ C(Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, FirebaseMessaging firebaseMessaging, C0194d dVar, C0075g gVar) {
        this.f2582a = context;
        this.f2583b = scheduledThreadPoolExecutor;
        this.f2584c = firebaseMessaging;
        this.f2585d = dVar;
        this.f2586e = gVar;
    }

    public final Object call() {
        B b9;
        Context context = this.f2582a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f2583b;
        FirebaseMessaging firebaseMessaging = this.f2584c;
        C0194d dVar = this.f2585d;
        C0075g gVar = this.f2586e;
        synchronized (B.class) {
            try {
                WeakReference weakReference = B.f2578d;
                if (weakReference != null) {
                    b9 = (B) weakReference.get();
                } else {
                    b9 = null;
                }
                if (b9 == null) {
                    B b10 = new B(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                    b10.b();
                    B.f2578d = new WeakReference(b10);
                    b9 = b10;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return new D(firebaseMessaging, dVar, b9, gVar, context, scheduledThreadPoolExecutor);
    }
}
